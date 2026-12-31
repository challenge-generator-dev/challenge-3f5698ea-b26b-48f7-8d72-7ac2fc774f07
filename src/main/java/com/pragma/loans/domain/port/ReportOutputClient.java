package com.pragma.loans.domain.port;

import com.pragma.loans.domain.model.ExportReceipt;

/**
 * Puerto de salida para publicar el documento que representa un informe de
 * complejidad. La implementación concreta puede escribir en consola, en un
 * archivo o en otro destino sin que el dominio conozca esos detalles.
 *
 * <p>Una publicación se considera confirmada únicamente cuando el adaptador
 * devuelve un {@link ExportReceipt}. Si el destino rechaza la escritura o se
 * produce un fallo de infraestructura, la implementación debe propagar el error
 * en lugar de fabricar un acuse exitoso.</p>
 */
@FunctionalInterface
public interface ReportOutputClient {

    /**
     * Publica el contenido completo y confirma el resultado de la operación.
     *
     * @param renderedContent representación textual ya construida del informe
     * @return acuse emitido por el destino después de confirmar la escritura
     * @throws RuntimeException si el contenido no puede entregarse al destino
     */
    ExportReceipt publish(String renderedContent);
}