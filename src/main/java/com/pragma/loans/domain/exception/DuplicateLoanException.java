package com.pragma.loans.domain.exception;

import java.util.Objects;

/**
 * Excepción de dominio que impide registrar dos préstamos con el mismo
 * identificador. La regla pertenece al dominio porque la unicidad debe
 * conservarse tanto en el catálogo básico como en cualquier índice optimizado.
 */
public class DuplicateLoanException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public static final String ERROR_CODE = "DUPLICATE_LOAN";

    private final String loanId;

    /**
     * Crea la excepción usando el identificador que ya estaba registrado.
     *
     * @param loanId identificador duplicado del préstamo
     */
    public DuplicateLoanException(String loanId) {
        super(defaultMessage(loanId));
        this.loanId = normalizeIdentifier(loanId);
    }

    /**
     * Permite que un caso de uso precise la operación que detectó el duplicado
     * sin perder el identificador conflictivo.
     *
     * @param message descripción de la operación rechazada
     * @param loanId identificador que ya existe en el registro
     */
    public DuplicateLoanException(String message, String loanId) {
        super(validatedMessage(message));
        this.loanId = normalizeIdentifier(loanId);
    }

    /**
     * Conserva una causa técnica cuando un adaptador traduce un conflicto de
     * unicidad al error de dominio.
     *
     * @param message descripción del conflicto
     * @param cause causa original, si existe
     */
    public DuplicateLoanException(String message, Throwable cause) {
        super(validatedMessage(message), cause);
        this.loanId = null;
    }

    public String loanId() {
        return loanId;
    }

    public String errorCode() {
        return ERROR_CODE;
    }

    public boolean hasLoanId() {
        return loanId != null;
    }

    private static String defaultMessage(String loanId) {
        String normalizedId = normalizeIdentifier(loanId);
        return "Cannot register loan: a loan with id '" + normalizedId + "' already exists";
    }

    private static String normalizeIdentifier(String loanId) {
        Objects.requireNonNull(loanId, "loanId must not be null");
        String normalized = loanId.trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("loanId must not be blank");
        }
        return normalized;
    }

    private static String validatedMessage(String message) {
        Objects.requireNonNull(message, "message must not be null");
        String normalized = message.trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("message must not be blank");
        }
        return normalized;
    }
}