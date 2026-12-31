package com.pragma.loans.domain.model;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Cliente valido del dominio. El correo queda normalizado desde su creacion para
 * que las comprobaciones de unicidad no dependan de mayusculas ni espacios.
 */
public record Client(String id, String name, String email) {

    private static final Pattern BASIC_EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+$");

    public Client {
        id = requireText(id, "id");
        name = requireText(name, "name");
        email = normalizeEmail(email);
    }

    public static String normalizeEmail(String rawEmail) {
        String normalized = requireText(rawEmail, "email").toLowerCase(Locale.ENGLISH);
        if (!BASIC_EMAIL_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException("email must have a valid basic format");
        }
        return normalized;
    }

    public String normalizedEmail() {
        return email;
    }

    public boolean hasEmail(String candidateEmail) {
        return email.equals(normalizeEmail(candidateEmail));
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