package com.pragma.loans.domain.exception;

import java.util.Objects;

/**
 * Excepción de dominio que señala que no puede registrarse un préstamo porque
 * el cliente indicado no existe en el catálogo. Conserva el identificador para
 * que las capas externas puedan construir una respuesta sin inspeccionar el
 * mensaje ni depender de detalles de persistencia.
 */
public class ClientNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public static final String ERROR_CODE = "CLIENT_NOT_FOUND";

    private final String clientId;

    /**
     * Crea la excepción a partir del identificador del cliente ausente.
     *
     * @param clientId identificador que no pudo resolverse en el catálogo
     */
    public ClientNotFoundException(String clientId) {
        super(defaultMessage(clientId));
        this.clientId = normalizeIdentifier(clientId);
    }

    /**
     * Permite añadir contexto de la operación sin perder el identificador del
     * cliente que originó el fallo.
     *
     * @param message descripción de la operación que no pudo completarse
     * @param clientId identificador del cliente ausente
     */
    public ClientNotFoundException(String message, String clientId) {
        super(validatedMessage(message));
        this.clientId = normalizeIdentifier(clientId);
    }

    /**
     * Variante para adaptadores que necesitan encadenar una causa técnica sin
     * convertirla en un error genérico de infraestructura.
     *
     * @param message descripción del fallo
     * @param cause causa original, si existe
     */
    public ClientNotFoundException(String message, Throwable cause) {
        super(validatedMessage(message), cause);
        this.clientId = null;
    }

    public String clientId() {
        return clientId;
    }

    public String errorCode() {
        return ERROR_CODE;
    }

    public boolean hasClientId() {
        return clientId != null;
    }

    private static String defaultMessage(String clientId) {
        String normalizedId = normalizeIdentifier(clientId);
        return "Cannot register loan: client '" + normalizedId + "' was not found";
    }

    private static String normalizeIdentifier(String clientId) {
        Objects.requireNonNull(clientId, "clientId must not be null");
        String normalized = clientId.trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("clientId must not be blank");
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