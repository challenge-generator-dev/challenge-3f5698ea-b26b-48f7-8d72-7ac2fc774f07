package com.pragma.loans.domain.model;

import java.util.Objects;

/**
 * Acuse inmutable de una exportación confirmada. El destino identifica la salida
 * que recibió el documento y {@code charactersWritten} registra la cantidad de
 * caracteres efectivamente entregados.
 *
 * <p>La existencia de esta instancia representa una confirmación: los adaptadores
 * no deben crearla cuando la publicación falla o queda incompleta.</p>
 */
public record ExportReceipt(String destination, int charactersWritten) {

    public ExportReceipt {
        destination = requireDestination(destination);
        if (charactersWritten < 0) {
            throw new IllegalArgumentException("charactersWritten must not be negative");
        }
    }

    /**
     * Devuelve el destino confirmado de la exportación.
     *
     * @return destino no vacío asociado al acuse
     */
    public String target() {
        return destination;
    }

    /**
     * Expresa la cantidad escrita con un nombre alternativo de solo lectura.
     *
     * @return cantidad no negativa de caracteres confirmados
     */
    public int characterCount() {
        return charactersWritten;
    }

    private static String requireDestination(String destination) {
        Objects.requireNonNull(destination, "destination must not be null");
        String normalized = destination.trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("destination must not be blank");
        }
        return normalized;
    }
}