package com.pragma.loans.domain.exception;

import java.io.Serial;

/**
 * Indica que la publicación de un informe no pudo confirmarse. La causa
 * original se conserva para diagnosticar el fallo sin convertir la operación
 * en una exportación exitosa.
 */
public class ReportExportException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public ReportExportException(String message) {
        super(requireMessage(message));
    }

    public ReportExportException(String message, Throwable cause) {
        super(requireMessage(message), requireCause(cause));
    }

    public ReportExportException(Throwable cause) {
        super(requireCause(cause));
    }

    public static ReportExportException outputFailure(String operation, Throwable cause) {
        String checkedOperation = requireMessage(operation);
        Throwable checkedCause = requireCause(cause);
        String detail = checkedCause.getMessage();
        String suffix = detail == null || detail.isBlank() ? "" : ": " + detail.trim();
        return new ReportExportException(
                "Report output failed while " + checkedOperation + suffix,
                checkedCause);
    }

    private static String requireMessage(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message must not be blank");
        }
        return message.trim();
    }

    private static Throwable requireCause(Throwable cause) {
        if (cause == null) {
            throw new IllegalArgumentException("cause must not be null");
        }
        return cause;
    }
}