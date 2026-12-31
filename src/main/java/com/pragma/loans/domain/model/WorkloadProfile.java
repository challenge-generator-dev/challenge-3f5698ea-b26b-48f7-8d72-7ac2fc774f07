package com.pragma.loans.domain.model;

/**
 * Volumen reproducible del escenario. Separa la carga de entrada de las consultas
 * para que el costo de construir indices tambien pueda incluirse en el analisis.
 */
public record WorkloadProfile(
        int clientCount,
        int loanCount,
        int queryCount,
        long memoryBudgetBytes) {

    public WorkloadProfile {
        if (clientCount < 0) {
            throw new IllegalArgumentException("clientCount must not be negative");
        }
        if (loanCount < 0) {
            throw new IllegalArgumentException("loanCount must not be negative");
        }
        if (queryCount < 0) {
            throw new IllegalArgumentException("queryCount must not be negative");
        }
        if (memoryBudgetBytes < 0) {
            throw new IllegalArgumentException("memoryBudgetBytes must not be negative");
        }
    }

    public long totalOperations() {
        long dataOperations = Math.addExact((long) clientCount, loanCount);
        return Math.addExact(dataOperations, queryCount);
    }

    public double memoryBudgetMebibytes() {
        return memoryBudgetBytes / (1024.0 * 1024.0);
    }

    public boolean hasMemoryBudget() {
        return memoryBudgetBytes > 0;
    }

    public int clients() {
        return clientCount;
    }

    public int loans() {
        return loanCount;
    }

    public int queries() {
        return queryCount;
    }

    public long memoryLimitBytes() {
        return memoryBudgetBytes;
    }
}