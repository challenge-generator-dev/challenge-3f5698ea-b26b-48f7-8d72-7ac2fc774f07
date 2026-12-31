package com.pragma.loans.domain.analysis;

import com.pragma.loans.domain.model.AlgorithmSample;
import com.pragma.loans.domain.model.ComplexityReport;
import com.pragma.loans.domain.model.WorkloadProfile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Unidad pura de analisis: no usa Spring, reloj, aleatoriedad ni entrada/salida.
 *
 * Las muestras son evidencia descriptiva; la recomendacion se deriva de un modelo
 * determinista de operaciones y memoria para que el mismo perfil produzca siempre
 * el mismo informe aunque nanoTime cambie entre ejecuciones.
 */
public final class ComplexityAnalyzer {

    private static final long ARRAY_APPEND_COST = 1L;
    private static final long HASH_INSERT_COST = 3L;
    private static final long LINEAR_SCAN_COST = 1L;
    private static final long HASH_LOOKUP_COST = 2L;

    private static final long CLIENT_BASE_BYTES = 96L;
    private static final long LOAN_BASE_BYTES = 112L;
    private static final long INDEX_ENTRY_BYTES = 40L;

    private static final Comparator<AlgorithmSample> SAMPLE_ORDER = Comparator
            .comparing(AlgorithmSample::implementation)
            .thenComparing(AlgorithmSample::operation)
            .thenComparingInt(AlgorithmSample::volume)
            .thenComparingLong(AlgorithmSample::elapsedNanos)
            .thenComparingLong(AlgorithmSample::memoryBytes);

    /**
     * Valida la carga y las muestras, proyecta construccion y consultas, y
     * construye un informe inmutable con orden estable.
     */
    public ComplexityReport analyze(
            WorkloadProfile workload,
            Collection<AlgorithmSample> samples) {
        validate(workload, samples);

        List<AlgorithmSample> orderedSamples = sortSamples(samples);
        Projection projection = project(workload);

        return new ComplexityReport(
                complexityModel(),
                projectedCosts(workload, projection),
                evidence(orderedSamples),
                recommendation(workload, projection),
                tradeOffs(workload, projection));
    }

    public ComplexityReport analyze(WorkloadProfile workload) {
        return analyze(workload, List.of());
    }

    /**
     * Expone las proyecciones sin muestras para que la ejecucion pueda auditar
     * el costo de construir indices y de resolver la carga de consultas.
     */
    public Map<String, Long> projectOperations(WorkloadProfile workload) {
        validateWorkload(workload);
        return projectedCosts(workload, project(workload));
    }

    private static void validate(
            WorkloadProfile workload,
            Collection<AlgorithmSample> samples) {
        validateWorkload(workload);
        Objects.requireNonNull(samples, "samples must not be null");

        Map<String, Boolean> seen = new TreeMap<>();
        for (AlgorithmSample sample : samples) {
            Objects.requireNonNull(sample, "samples must not contain null entries");
            String key = sample.implementation()
                    + "|"
                    + sample.operation()
                    + "|"
                    + sample.volume();
            if (seen.putIfAbsent(key, Boolean.TRUE) != null) {
                throw new IllegalArgumentException(
                        "duplicate sample for implementation, operation and volume: " + key);
            }
        }
    }

    private static void validateWorkload(WorkloadProfile workload) {
        Objects.requireNonNull(workload, "workload must not be null");
        if (workload.clientCount() == 0 && workload.loanCount() == 0) {
            throw new IllegalArgumentException(
                    "workload must contain at least one client or loan");
        }
    }

    private static List<AlgorithmSample> sortSamples(
            Collection<AlgorithmSample> samples) {
        List<AlgorithmSample> ordered = new ArrayList<>(samples);
        ordered.sort(SAMPLE_ORDER);
        return ordered;
    }

    private static Projection project(WorkloadProfile workload) {
        long clients = workload.clientCount();
        long loans = workload.loanCount();
        long queries = workload.queryCount();

        long dataVolume = addExact(clients, loans, "data volume");
        long baselineBuild = multiplyExact(
                dataVolume, ARRAY_APPEND_COST, "baseline construction");
        long indexedBuild = multiplyExact(
                dataVolume, HASH_INSERT_COST, "indexed construction");

        // Cada consulta baseline recorre clientes y prestamos; el indice resuelve
        // el cliente y su cubeta con un numero constante de accesos hash.
        long scannedEntries = multiplyExact(
                queries, dataVolume, "baseline query scan");
        long baselineQueries = multiplyExact(
                scannedEntries, LINEAR_SCAN_COST, "baseline query operations");
        long indexedQueries = multiplyExact(
                queries, HASH_LOOKUP_COST, "indexed query operations");

        long baselineTotal = addExact(
                baselineBuild, baselineQueries, "baseline total operations");
        long indexedTotal = addExact(
                indexedBuild, indexedQueries, "indexed total operations");

        long baselineMemory = addExact(
                multiplyExact(clients, CLIENT_BASE_BYTES, "client storage"),
                multiplyExact(loans, LOAN_BASE_BYTES, "loan storage"),
                "baseline memory");
        long indexMemory = addExact(
                multiplyExact(clients, INDEX_ENTRY_BYTES, "client index"),
                multiplyExact(loans, INDEX_ENTRY_BYTES, "loan index"),
                "index memory");
        long indexedMemory = addExact(
                baselineMemory, indexMemory, "indexed memory");

        return new Projection(
                dataVolume,
                baselineBuild,
                indexedBuild,
                baselineQueries,
                indexedQueries,
                baselineTotal,
                indexedTotal,
                baselineMemory,
                indexedMemory);
    }

    private static Map<String, String> complexityModel() {
        Map<String, String> model = new TreeMap<>();
        model.put("baseline.build", "O(n)");
        model.put("baseline.findClientByEmail", "O(c)");
        model.put("baseline.registerLoan", "O(c + p)");
        model.put("baseline.findLoansByClient", "O(p)");
        model.put("baseline.memory", "O(c + p)");
        model.put("indexed.build", "O(c + p)");
        model.put("indexed.findClientByEmail", "O(1) average");
        model.put("indexed.registerLoan", "O(1) average");
        model.put("indexed.findLoansByClient", "O(1 + k)");
        model.put("indexed.memory", "O(c + p)");
        return model;
    }

    private static Map<String, Long> projectedCosts(
            WorkloadProfile workload,
            Projection projection) {
        Map<String, Long> costs = new TreeMap<>();
        costs.put("model.dataVolume", projection.dataVolume());
        costs.put("model.queryCount", (long) workload.queryCount());
        costs.put("baseline.buildOperations", projection.baselineBuild());
        costs.put("baseline.queryOperations", projection.baselineQueries());
        costs.put("baseline.totalOperations", projection.baselineTotal());
        costs.put("indexed.buildOperations", projection.indexedBuild());
        costs.put("indexed.queryOperations", projection.indexedQueries());
        costs.put("indexed.totalOperations", projection.indexedTotal());
        costs.put(
                "baseline.estimatedMemoryBytes",
                projection.baselineMemoryBytes());
        costs.put(
                "indexed.estimatedMemoryBytes",
                projection.indexedMemoryBytes());
        return costs;
    }

    private static List<Object> evidence(List<AlgorithmSample> samples) {
        if (samples.isEmpty()) {
            return List.of(
                    "SIN_DATOS_SUFICIENTES: no samples were provided; "
                            + "the recommendation uses the operation and memory model only.");
        }
        return new ArrayList<>(samples);
    }

    private static String recommendation(
            WorkloadProfile workload,
            Projection projection) {
        long budget = workload.memoryBudgetBytes();

        if (workload.hasMemoryBudget()
                && projection.baselineMemoryBytes() > budget) {
            return String.format(
                    Locale.ROOT,
                    "NO_VIABLE: neither ArrayList (%d bytes) nor the indexes "
                            + "(%d bytes) fit the %d-byte budget; reduce the workload "
                            + "or increase the budget.",
                    projection.baselineMemoryBytes(),
                    projection.indexedMemoryBytes(),
                    budget);
        }

        if (workload.hasMemoryBudget()
                && projection.indexedMemoryBytes() > budget) {
            return String.format(
                    Locale.ROOT,
                    "BASELINE_ARRAYLIST: the index needs %d bytes and exceeds the "
                            + "%d-byte budget; ArrayList keeps a projected total of "
                            + "%d operations.",
                    projection.indexedMemoryBytes(),
                    budget,
                    projection.baselineTotal());
        }

        if (projection.indexedTotal() < projection.baselineTotal()) {
            return String.format(
                    Locale.ROOT,
                    "INDEXED_MAP_SET: %d queries amortize index construction; "
                            + "projected total %d operations versus %d for ArrayList, "
                            + "with %d estimated memory bytes.",
                    workload.queryCount(),
                    projection.indexedTotal(),
                    projection.baselineTotal(),
                    projection.indexedMemoryBytes());
        }

        return String.format(
                Locale.ROOT,
                "BASELINE_ARRAYLIST: %d queries do not amortize the index; "
                        + "projected total %d operations versus %d for HashMap/HashSet, "
                        + "with lower estimated memory of %d bytes.",
                workload.queryCount(),
                projection.baselineTotal(),
                projection.indexedTotal(),
                projection.baselineMemoryBytes());
    }

    private static List<String> tradeOffs(
            WorkloadProfile workload,
            Projection projection) {
        List<String> tradeOffs = new ArrayList<>();
        tradeOffs.add(
                "ArrayList builds in O(n) with low constants and minimal memory, "
                        + "but every lookup scans the collection in O(n).");
        tradeOffs.add(
                "HashMap and HashSet provide average O(1) lookups, but index "
                        + "construction costs O(n) with higher constants and additional O(n) memory.");
        tradeOffs.add(
                "Projected operation counts define the recommendation; nanoTime "
                        + "measurements are descriptive evidence only and never prove a complexity class.");

        if (workload.hasMemoryBudget()) {
            tradeOffs.add(String.format(
                    Locale.ROOT,
                    "Memory budget: %d bytes; baseline estimate %d bytes; indexed estimate %d bytes.",
                    workload.memoryBudgetBytes(),
                    projection.baselineMemoryBytes(),
                    projection.indexedMemoryBytes()));
        } else {
            tradeOffs.add(
                    "No memory budget was configured, so the decision compares "
                            + "projected operation counts only.");
        }

        if (projection.indexedTotal() >= projection.baselineTotal()
                && workload.queryCount() > 0) {
            tradeOffs.add(
                    "The configured query volume does not amortize the index "
                            + "build cost in this scenario.");
        }
        return tradeOffs;
    }

    private static long addExact(long left, long right, String label) {
        try {
            return Math.addExact(left, right);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException(
                    label + " exceeds the supported range", exception);
        }
    }

    private static long multiplyExact(long left, long right, String label) {
        try {
            return Math.multiplyExact(left, right);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException(
                    label + " exceeds the supported range", exception);
        }
    }

    private record Projection(
            long dataVolume,
            long baselineBuild,
            long indexedBuild,
            long baselineQueries,
            long indexedQueries,
            long baselineTotal,
            long indexedTotal,
            long baselineMemoryBytes,
            long indexedMemoryBytes) {
    }
}