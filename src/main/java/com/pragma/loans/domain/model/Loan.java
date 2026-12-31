package com.pragma.loans.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Prestamo asociado a un cliente mediante su identificador. BigDecimal conserva
 * la precision monetaria y evita los errores de redondeo de double y float.
 */
public record Loan(String id, String clientId, BigDecimal amount) {

    public Loan {
        id = requireText(id, "id");
        clientId = requireText(clientId, "clientId");
        amount = Objects.requireNonNull(amount, "amount must not be null");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be greater than zero");
        }
    }

    public Loan(String id, Client client, BigDecimal amount) {
        this(id, Objects.requireNonNull(client, "client must not be null").id(), amount);
    }

    public boolean belongsTo(String expectedClientId) {
        return clientId.equals(requireText(expectedClientId, "clientId"));
    }

    public boolean hasSameClient(Client client) {
        Objects.requireNonNull(client, "client must not be null");
        return clientId.equals(client.id());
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