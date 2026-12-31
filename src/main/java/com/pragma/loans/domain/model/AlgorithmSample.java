package com.pragma.loans.domain.model;

import java.util.Objects;

/**
 * Evidencia descriptiva de una medicion. Una muestra aislada no demuestra una
 * clase de complejidad: debe contrastarse con varios volumenes y conteos de operaciones.
 */
public record AlgorithmSample(
        String implementation,
        String operation,
        int volume,
        long elapsedNanos,
        long memoryBytes) {

    public AlgorithmSample {
        implementation = requireText(implementation, "implementation");
        operation = requireText(operation, "operation");
        if (volume < 0) {
            throw new IllegalArgumentException("volume must not be negative");
        }
        if (elapsedNanos < 0) {
            throw new IllegalArgumentException("elapsedNanos must not be negative");
        }
        if (memoryBytes < 0) {
            throw new IllegalArgumentException("memoryBytes must not be negative");
        }
    }

    public AlgorithmSample(
            String implementation,
            String operation,
            long volume,
            long elapsedNanos,
            long memoryBytes) {
        this(implementation, operation, Math.toIntExact(volume), elapsedNanos, memoryBytes);
    }

    public double elapsedMillis() {
        return elapsedNanos / 1_000_000.0;
    }

    public double memoryMebibytes() {
        return memoryBytes / (1024.0 * 1024.0);
    }

    public String structure() {
        return implementation;
    }

    public int dataSize() {
        return volume;
    }

    public long elapsedTimeNanos() {
        return elapsedNanos;
    }

    public long usedMemoryBytes() {
        return memoryBytes;
    }

    public long observedMemoryBytes() {
        return memoryBytes;
    }

    public String observation() {
        return String.format(
                "%s | %s | volume=%d | elapsedNanos=%d | memoryBytes=%d",
                implementation,
                operation,
                volume,
                elapsedNanos,
                memoryBytes);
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