package com.pragma.loans.domain.exception;

import com.pragma.loans.domain.model.Client;

import java.util.Locale;
import java.util.Objects;

/**
 * Error de dominio para altas de clientes con identificador o correo ya registrado.
 * Conserva el dato en conflicto cuando el llamador lo proporciona para que la capa
 * de aplicacion pueda construir una respuesta precisa sin inspeccionar el mensaje.
 */
public class DuplicateClientException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String clientId;
    private final String email;
    private final String field;
    private final String value;

    public DuplicateClientException(String message) {
        super(message);
        this.clientId = null;
        this.email = null;
        this.field = null;
        this.value = null;
    }

    public DuplicateClientException(String message, Throwable cause) {
        super(message, cause);
        this.clientId = null;
        this.email = null;
        this.field = null;
        this.value = null;
    }

    public DuplicateClientException(String clientId, String email) {
        super(buildMessage(clientId, email));
        this.clientId = clientId;
        this.email = email;
        if (clientId != null && !clientId.isBlank()) {
            this.field = "id";
            this.value = clientId;
        } else {
            this.field = "email";
            this.value = email;
        }
    }

    public DuplicateClientException(Client client) {
        this(
                Objects.requireNonNull(client, "client must not be null").id(),
                client.email());
    }

    public DuplicateClientException(Client client, String field) {
        super(buildClientMessage(client, field));
        Objects.requireNonNull(client, "client must not be null");
        this.clientId = client.id();
        this.email = client.email();
        this.field = normalizeField(field);
        this.value = "email".equals(this.field) ? client.email() : client.id();
    }

    public DuplicateClientException() {
        this("El cliente ya se encuentra registrado");
    }

    private DuplicateClientException(String field, String value, boolean structured) {
        super(buildStructuredMessage(field, value));
        this.clientId = "id".equals(field) ? value : null;
        this.email = "email".equals(field) ? value : null;
        this.field = field;
        this.value = value;
    }

    public static DuplicateClientException byId(String clientId) {
        return new DuplicateClientException("id", clientId, true);
    }

    public static DuplicateClientException byEmail(String email) {
        return new DuplicateClientException("email", email, true);
    }

    public static DuplicateClientException forId(String clientId) {
        return byId(clientId);
    }

    public static DuplicateClientException forEmail(String email) {
        return byEmail(email);
    }

    public static DuplicateClientException duplicateId(String clientId) {
        return byId(clientId);
    }

    public static DuplicateClientException duplicateEmail(String email) {
        return byEmail(email);
    }

    public String getClientId() {
        return clientId;
    }

    public String clientId() {
        return clientId;
    }

    public String getEmail() {
        return email;
    }

    public String email() {
        return email;
    }

    public String getField() {
        return field;
    }

    public String field() {
        return field;
    }

    public String getValue() {
        return value;
    }

    public String value() {
        return value;
    }

    public boolean hasClientId() {
        return clientId != null && !clientId.isBlank();
    }

    public boolean hasEmail() {
        return email != null && !email.isBlank();
    }

    private static String buildMessage(String clientId, String email) {
        if (clientId != null && !clientId.isBlank()) {
            return "Ya existe un cliente con identificador '" + clientId + "'";
        }
        if (email != null && !email.isBlank()) {
            return "Ya existe un cliente con correo '" + email + "'";
        }
        return "El cliente ya se encuentra registrado";
    }

    private static String buildClientMessage(Client client, String field) {
        Objects.requireNonNull(client, "client must not be null");
        String normalizedField = normalizeField(field);
        if ("email".equals(normalizedField)) {
            return "Ya existe un cliente con correo '" + client.email() + "'";
        }
        return "Ya existe un cliente con identificador '" + client.id() + "'";
    }

    private static String buildStructuredMessage(String field, String value) {
        if ("email".equals(field)) {
            return "Ya existe un cliente con correo '" + value + "'";
        }
        return "Ya existe un cliente con identificador '" + value + "'";
    }

    private static String normalizeField(String field) {
        if (field == null || field.isBlank()) {
            return "id";
        }
        String normalized = field.trim().toLowerCase(Locale.ENGLISH);
        if (normalized.contains("mail") || normalized.contains("correo")) {
            return "email";
        }
        if (normalized.contains("id") || normalized.contains("ident")) {
            return "id";
        }
        return normalized;
    }
}