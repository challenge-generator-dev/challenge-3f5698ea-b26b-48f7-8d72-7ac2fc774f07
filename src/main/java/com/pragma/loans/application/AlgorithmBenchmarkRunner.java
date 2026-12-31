// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loans.application;

import com.pragma.loans.domain.model.WorkloadProfile;

import java.util.Objects;

/**
 * Orquesta la comparacion experimental sin incorporar reglas algorimicas al dominio.
 * La generacion de datos, las mediciones y la exportacion son la superficie del reto.
 */
public final class AlgorithmBenchmarkRunner implements Runnable {

    public static final int CLIENT_COUNT = 1_000;
    public static final int LOAN_COUNT = 5_000;
    public static final int QUERY_COUNT = 1_000;
    public static final long MEMORY_BUDGET_BYTES = 512L * 1024L * 1024L;

    private final WorkloadProfile workloadProfile;

    public AlgorithmBenchmarkRunner() {
        this(new WorkloadProfile(CLIENT_COUNT, LOAN_COUNT, QUERY_COUNT, MEMORY_BUDGET_BYTES));
    }

    public AlgorithmBenchmarkRunner(WorkloadProfile workloadProfile) {
        this.workloadProfile = Objects.requireNonNull(workloadProfile, "workloadProfile must not be null");
    }

    public WorkloadProfile workloadProfile() {
        return workloadProfile;
    }

    @Override
    public void run() {
      throw new UnsupportedOperationException("TODO(reto): run");
    }

    public void execute() {
      throw new UnsupportedOperationException("TODO(reto): execute");
    }
}