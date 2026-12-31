package com.pragma.loans.domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Informe inmutable con orden estable. Los costos representan operaciones
 * proyectadas; las muestras y sus observaciones solo aportan evidencia descriptiva.
 */
public record ComplexityReport(
        Map<String, ?> complexityValues,
        Map<String, ? extends Number> projectedCostValues,
        Collection<?> sampleEvidence,
        String recommendation,
        Collection<String> tradeOffValues) {

    public ComplexityReport {
        complexityValues = immutableComplexities(complexityValues);
        projectedCostValues = immutableProjectedCosts(projectedCostValues);
        sampleEvidence = immutableEvidence(sampleEvidence);
        recommendation = requireText(recommendation, "recommendation");
        tradeOffValues = immutableTextList(tradeOffValues, "tradeOffs");
    }

    public Map<String, String> complexityByOperation() {
        Map<String, String> copy = new TreeMap<>();
        for (Map.Entry<String, ?> entry : complexityValues.entrySet()) {
            copy.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return Collections.unmodifiableMap(copy);
    }

    public Map<String, String> complexitiesByOperation() {
        return complexityByOperation();
    }

    public Map<String, Long> projectedCosts() {
        Map<String, Long> copy = new TreeMap<>();
        for (Map.Entry<String, ? extends Number> entry : projectedCostValues.entrySet()) {
            copy.put(entry.getKey(), entry.getValue().longValue());
        }
        return Collections.unmodifiableMap(copy);
    }

    public List<AlgorithmSample> samples() {
        return sampleEvidence.stream()
                .filter(AlgorithmSample.class::isInstance)
                .map(AlgorithmSample.class::cast)
                .toList();
    }

    public List<String> sampleObservations() {
        List<String> observations = new ArrayList<>();
        for (Object evidence : sampleEvidence) {
            if (evidence instanceof AlgorithmSample sample) {
                observations.add(sample.observation());
            } else {
                observations.add((String) evidence);
            }
        }
        return List.copyOf(observations);
    }

    public List<String> observations() {
        return sampleObservations();
    }

    public List<String> tradeOffs() {
        return List.copyOf(tradeOffValues);
    }

    public List<String> tradeoffs() {
        return tradeOffs();
    }

    public String toText() {
        StringBuilder text = new StringBuilder(512);
        text.append("Complexity report\n");
        text.append("Complexity by operation:\n");
        appendComplexitySection(text);
        text.append("Projected operation costs:\n");
        appendCostSection(text);
        text.append("Sample observations:\n");
        appendTextSection(text, sampleObservations());
        text.append("Recommendation:\n  ").append(recommendation).append('\n');
        text.append("Trade-offs:\n");
        appendTextSection(text, tradeOffs());
        return text.toString();
    }

    public String render() {
        return toText();
    }

    private void appendComplexitySection(StringBuilder text) {
        Map<String, String> complexities = complexityByOperation();
        if (complexities.isEmpty()) {
            text.append("  (none)\n");
            return;
        }
        for (Map.Entry<String, String> entry : complexities.entrySet()) {
            text.append("  ")
                    .append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append('\n');
        }
    }

    private void appendCostSection(StringBuilder text) {
        Map<String, Long> costs = projectedCosts();
        if (costs.isEmpty()) {
            text.append("  (none)\n");
            return;
        }
        for (Map.Entry<String, Long> entry : costs.entrySet()) {
            text.append("  ")
                    .append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append('\n');
        }
    }

    private static void appendTextSection(StringBuilder text, List<String> values) {
        if (values.isEmpty()) {
            text.append("  (none)\n");
            return;
        }
        for (String value : values) {
            text.append("  - ").append(value).append('\n');
        }
    }

    private static Map<String, String> immutableComplexities(Map<String, ?> source) {
        Objects.requireNonNull(source, "complexityByOperation must not be null");
        Map<String, String> copy = new TreeMap<>();
        for (Map.Entry<String, ?> entry : source.entrySet()) {
            String operation = requireText(entry.getKey(), "operation");
            Object value = Objects.requireNonNull(
                    entry.getValue(),
                    "complexity for " + operation + " must not be null");
            copy.put(operation, requireText(value.toString(), "complexity"));
        }
        return Collections.unmodifiableMap(copy);
    }

    private static Map<String, Long> immutableProjectedCosts(
            Map<String, ? extends Number> source) {
        Objects.requireNonNull(source, "projectedCosts must not be null");
        Map<String, Long> copy = new TreeMap<>();
        for (Map.Entry<String, ? extends Number> entry : source.entrySet()) {
            String operation = requireText(entry.getKey(), "operation");
            Number value = Objects.requireNonNull(
                    entry.getValue(),
                    "projected cost for " + operation + " must not be null");
            copy.put(operation, wholeNonNegativeCost(value, operation));
        }
        return Collections.unmodifiableMap(copy);
    }

    private static long wholeNonNegativeCost(Number value, String operation) {
        final long cost;
        try {
            cost = new BigDecimal(value.toString()).longValueExact();
        } catch (NumberFormatException | ArithmeticException exception) {
            throw new IllegalArgumentException(
                    "projected cost for " + operation + " must be a whole number",
                    exception);
        }
        if (cost < 0) {
            throw new IllegalArgumentException(
                    "projected cost for " + operation + " must not be negative");
        }
        return cost;
    }

    private static List<Object> immutableEvidence(Collection<?> source) {
        Objects.requireNonNull(source, "sampleObservations must not be null");
        List<Object> copy = new ArrayList<>(source.size());
        for (Object item : source) {
            if (item instanceof AlgorithmSample sample) {
                copy.add(sample);
            } else if (item instanceof String observation) {
                copy.add(requireText(observation, "sampleObservation"));
            } else {
                throw new IllegalArgumentException(
                        "sample evidence must contain AlgorithmSample values or text observations");
            }
        }
        return Collections.unmodifiableList(copy);
    }

    private static List<String> immutableTextList(Collection<String> source, String fieldName) {
        Objects.requireNonNull(source, fieldName + " must not be null");
        List<String> copy = new ArrayList<>(source.size());
        for (String value : source) {
            copy.add(requireText(value, fieldName + " entry"));
        }
        return List.copyOf(copy);
    }

    private static String requireText(String value, String fieldName) {
        Objects.requireNonNull(value, fieldName + " must not be null");
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return trimmed;
    }
}