package com.pragma.loans;

import com.pragma.loans.application.AlgorithmBenchmarkRunner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Punto de entrada de la comparación algorítmica.
 *
 * <p>El contexto de Spring se levanta sin servidor web porque el escenario se
 * ejecuta completamente en memoria. Una vez inicializado el contexto, se corre
 * una única comparación entre las estructuras baseline y las indexadas.</p>
 *
 * <p>El recurso {@code try-with-resources} cierra el contexto al terminar,
 * tanto en una ejecución exitosa como cuando el benchmark propaga un error.
 * De este modo no quedan hilos ni recursos de aplicación activos.</p>
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        try (ConfigurableApplicationContext applicationContext =
                new SpringApplicationBuilder(Application.class)
                        .web(WebApplicationType.NONE)
                        .run(args)) {
            executeComparison();
        }
    }

    private static void executeComparison() {
        AlgorithmBenchmarkRunner benchmarkRunner = new AlgorithmBenchmarkRunner();
        benchmarkRunner.run();
    }
}