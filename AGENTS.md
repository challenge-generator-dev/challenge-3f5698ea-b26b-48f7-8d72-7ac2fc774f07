# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Optimización de algoritmos en Java**.

| | |
|---|---|
| Tema | Algoritmos eficientes |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot |
| Patron arquitectonico | hexagonal ligera con dominio algorítmico puro, puertos de salida y adaptadores; implementaciones baseline con ArrayList separadas de las implementaciones indexadas con HashMap y HashSet |
| Tiempo estimado | 10 horas |

## Herramientas

- **Análisis de algoritmos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **pruebas de estrés**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- org.springframework.boot:spring-boot-starter

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Implementación de algoritmos básicos**: Algoritmos básicos implementados y probados.
- **Fase 2 — Optimización con estructuras de datos eficientes**: Índices ejecutables de clientes y préstamos basados en Map y Set, con pruebas de aceptación que demuestren corrección, atomicidad ante errores y eliminación de búsquedas lineales en las operaciones indexadas.
- **Fase 3 — Análisis de complejidad y toma de decisiones**: Analizador de complejidad y exportador del informe de recomendaciones, acompañados de pruebas que validen los cálculos, las decisiones y el manejo de fallos de salida.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/com/pragma/loans/application/AlgorithmBenchmarkRunner.java` — La fase f1 se implementa aqui: este archivo es el ejercicio.
- [ ] `src/main/java/com/pragma/loans/adapter/out/report/ComplexityReportExporter.java` — La pieza p6 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de algoritmos básicos | recorrido lineal, validación y encapsulamiento con colecciones básicas | — | ClientCatalog registra, consulta y lista clientes conservando el orden de inserción y rechazando datos inválidos o identificadores duplicados sin alterar su estado.; LoanLedger solo registra préstamos válidos asociados a clientes existentes, detecta identificadores duplicados y recupera los préstamos de un cliente en orden de inserción.; Las consultas de clientes o préstamos inexistentes tienen un comportamiento explícito y no producen excepciones accidentales ni modificaciones parciales. | — | — |
| f1 — Implementación de algoritmos básicos | validación de referencias y filtrado lineal de préstamos | — | ClientCatalog registra, consulta y lista clientes conservando el orden de inserción y rechazando datos inválidos o identificadores duplicados sin alterar su estado.; LoanLedger solo registra préstamos válidos asociados a clientes existentes, detecta identificadores duplicados y recupera los préstamos de un cliente en orden de inserción.; Las consultas de clientes o préstamos inexistentes tienen un comportamiento explícito y no producen excepciones accidentales ni modificaciones parciales. | — | — |
| f2 — Optimización con estructuras de datos eficientes | indexación con Map y control de unicidad con Set | — | ClientIndex resuelve consultas por id con un Map y controla correos únicos normalizados con un Set, manteniendo ambos índices sincronizados.; LoanIndex localiza préstamos por id y recupera los préstamos de un cliente sin recorrer la colección completa, usando un Set para la agrupación.; Las operaciones rechazadas por duplicidad, referencias inexistentes o datos inválidos no modifican ningún índice.; Las pruebas de aceptación contrastan el comportamiento optimizado con los casos funcionales de f1 y explicitan el costo promedio O(1) y la memoria adicional O(n). | — | — |
| f2 — Optimización con estructuras de datos eficientes | indexación compuesta y agrupación sin duplicados con Map y Set | — | ClientIndex resuelve consultas por id con un Map y controla correos únicos normalizados con un Set, manteniendo ambos índices sincronizados.; LoanIndex localiza préstamos por id y recupera los préstamos de un cliente sin recorrer la colección completa, usando un Set para la agrupación.; Las operaciones rechazadas por duplicidad, referencias inexistentes o datos inválidos no modifican ningún índice.; Las pruebas de aceptación contrastan el comportamiento optimizado con los casos funcionales de f1 y explicitan el costo promedio O(1) y la memoria adicional O(n). | — | — |
| f3 — Análisis de complejidad y toma de decisiones | análisis de crecimiento y recomendación según carga y memoria | — | El análisis distingue el crecimiento lineal de las búsquedas básicas del costo promedio constante de las operaciones indexadas e incluye el costo O(n) de construir y almacenar los índices.; La recomendación cambia de forma determinista según el volumen, la cantidad de consultas y la prioridad de memoria, e incluye una justificación verificable.; Las muestras o perfiles inválidos se rechazan antes de producir un informe parcial.; ComplexityReportExporter genera una representación determinista del informe y traduce los fallos del cliente de salida sin reportar una exportación exitosa. | — | — |
| f3 — Análisis de complejidad y toma de decisiones | adaptación de salida, serialización determinista y mapeo de fallos | `src/main/java/com/pragma/loans/adapter/out/report/ComplexityReportExporter.java:ComplexityReportExporter` | El análisis distingue el crecimiento lineal de las búsquedas básicas del costo promedio constante de las operaciones indexadas e incluye el costo O(n) de construir y almacenar los índices.; La recomendación cambia de forma determinista según el volumen, la cantidad de consultas y la prioridad de memoria, e incluye una justificación verificable.; Las muestras o perfiles inválidos se rechazan antes de producir un informe parcial.; ComplexityReportExporter genera una representación determinista del informe y traduce los fallos del cliente de salida sin reportar una exportación exitosa. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| CRISTIAN, debe mejorar su algoritmia en java, aprendiendo a usar estructuras de datos mas eficientes como set y map. | sin ubicar | Verificada |

## Lo que falta y tenes que completar

### 1. Referencias colgando (1)

Salieron de un analisis estatico del codigo que SI esta en el repo. Cada una rompe la compilacion:

- [ ] `src/main/java/com/pragma/loans/domain/indexed/LoanIndex.java` — `Client.isPresent`
      Se invoca `isPresent` sobre `Client`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.

### Presentes (22)

- `pom.xml`
- `src/main/java/com/pragma/loans/application/AlgorithmBenchmarkRunner.java`
- `src/main/java/com/pragma/loans/domain/model/Client.java`
- `src/main/java/com/pragma/loans/domain/model/Loan.java`
- `src/main/java/com/pragma/loans/domain/model/AlgorithmSample.java`
- `src/main/java/com/pragma/loans/domain/model/WorkloadProfile.java`
- `src/main/java/com/pragma/loans/domain/model/ComplexityReport.java`
- `src/main/java/com/pragma/loans/adapter/out/report/ComplexityReportExporter.java`
- `src/main/java/com/pragma/loans/domain/model/ExportReceipt.java`
- `src/main/java/com/pragma/loans/domain/port/ReportOutputClient.java`
- `src/main/java/com/pragma/loans/domain/exception/ReportExportException.java`
- `src/main/java/com/pragma/loans/domain/port/ClientDirectory.java`
- `src/main/java/com/pragma/loans/domain/baseline/ClientCatalog.java`
- `src/main/java/com/pragma/loans/domain/baseline/LoanLedger.java`
- `src/main/java/com/pragma/loans/domain/indexed/ClientIndex.java`
- `src/main/java/com/pragma/loans/domain/indexed/LoanIndex.java`
- `src/main/java/com/pragma/loans/domain/exception/DuplicateClientException.java`
- `src/main/java/com/pragma/loans/domain/exception/ClientNotFoundException.java`
- `src/main/java/com/pragma/loans/domain/exception/DuplicateLoanException.java`
- `src/main/java/com/pragma/loans/domain/analysis/ComplexityAnalyzer.java`
- `src/main/resources/application.yml`
- `src/main/java/com/pragma/loans/Application.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/pragma/loans` (presente)
- `src/main/java/com/pragma/loans/application` (presente)
- `src/main/java/com/pragma/loans/domain/model` (presente)
- `src/main/java/com/pragma/loans/domain/port` (presente)
- `src/main/java/com/pragma/loans/domain/baseline` (presente)
- `src/main/java/com/pragma/loans/domain/indexed` (presente)
- `src/main/java/com/pragma/loans/domain/analysis` (presente)
- `src/main/java/com/pragma/loans/domain/exception` (presente)
- `src/main/java/com/pragma/loans/adapter/out/report` (presente)
- `src/main/resources` (presente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal ligera con dominio algorítmico puro, puertos de salida y adaptadores; implementaciones baseline con ArrayList separadas de las implementaciones indexadas con HashMap y HashSet**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: CONSTRUYE algoritmos eficientes, reconociendo los límites y costo computacional del código que construye.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
