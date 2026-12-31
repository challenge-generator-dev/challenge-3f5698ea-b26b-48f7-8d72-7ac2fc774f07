# Optimización de algoritmos en Java

En el contexto de una plataforma de gestión de préstamos bancarios, debes construir algoritmos eficientes que manejen la información de los clientes y sus préstamos. Utiliza estructuras de datos eficientes como Set y Map para mejorar el rendimiento y reducir el costo computacional. Los algoritmos deben ser capaces de manejar volúmenes de datos altos y responder en tiempo aceptable.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Algoritmos eficientes |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot
- **Version:** Java 21 / Spring Boot 3.5

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de verificación antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación de algoritmos básicos

**Objetivo:** Crear algoritmos para gestionar la información de clientes y préstamos utilizando estructuras de datos básicas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa un algoritmo que registre clientes y sus préstamos utilizando listas.
- Asegúrate de que el algoritmo pueda manejar al menos 1000 clientes y 5000 préstamos sin degradación significativa en el rendimiento.

**Entregable:** Algoritmos básicos implementados y probados.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de ArrayList para almacenar la información.
- Evalúa el rendimiento del algoritmo con diferentes volúmenes de datos.

</details>

### Fase 2: Optimización con estructuras de datos eficientes

**Objetivo:** Reemplazar las estructuras de datos básicas con Set y Map para mejorar la eficiencia del algoritmo.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Materializa la optimización en ClientIndex y LoanIndex; no basta con describir el cambio ni con presentar únicamente un comparativo de estructuras.
- Conserva los resultados y errores observables de f1, pero implementa búsqueda por identificador, unicidad de correo y agrupación de préstamos mediante Map y Set.
- Comprueba altas, consultas, duplicados, bajas, clientes sin préstamos y entradas inválidas, verificando que un fallo no deje los índices parcialmente actualizados.
- Documenta en los criterios de las piezas el costo promedio esperado y el costo adicional de memoria, sin usar mediciones de tiempo de reloj como prueba de complejidad.

**Entregable:** Índices ejecutables de clientes y préstamos basados en Map y Set, con pruebas de aceptación que demuestren corrección, atomicidad ante errores y eliminación de búsquedas lineales en las operaciones indexadas.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza HashSet para almacenar clientes y HashMap para mapear clientes con sus préstamos.
- Realiza pruebas de estrés para evaluar el rendimiento del algoritmo optimizado.

</details>

### Fase 3: Análisis de complejidad y toma de decisiones

**Objetivo:** Analizar la complejidad de los algoritmos y tomar decisiones informadas sobre su uso en diferentes escenarios.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Materializa el análisis en ComplexityAnalyzer y la generación del entregable documental en ComplexityReportExporter; el informe no se redacta como un documento aislado.
- Contrasta los algoritmos de f1 y f2, incluyendo búsqueda, construcción del índice y memoria adicional, sin deducir complejidad a partir de una única medición de tiempo.
- Genera recomendaciones diferentes para una carga intensiva en consultas y para un escenario pequeño o restringido en memoria, explicando la compensación.
- Prueba entradas inválidas, ausencia de muestras, informe vacío y fallo del cliente de salida.

**Entregable:** Analizador de complejidad y exportador del informe de recomendaciones, acompañados de pruebas que validen los cálculos, las decisiones y el manejo de fallos de salida.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza el cálculo Big O para analizar la complejidad de los algoritmos.
- Considera escenarios con diferentes volúmenes de datos y requisitos de rendimiento al tomar decisiones.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son Set y Map y cómo se utilizan en Java?
- **comoSeUsa**: ¿Cómo se implementan y utilizan Set y Map en los algoritmos de gestión de clientes y préstamos?
- **erroresComunes**: ¿Cuáles son los errores comunes al utilizar Set y Map en algoritmos y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica el uso de Set y Map en algoritmos y cómo se justifican?

## Criterios de Evaluacion

- Implementación de algoritmos básicos utilizando listas.
- Optimización de algoritmos utilizando Set y Map.
- Análisis de complejidad de los algoritmos implementados.
- Documentación de decisiones y recomendaciones para diferentes escenarios.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de algoritmos básicos | recorrido lineal, validación y encapsulamiento con colecciones básicas | — | ClientCatalog registra, consulta y lista clientes conservando el orden de inserción y rechazando datos inválidos o identificadores duplicados sin alterar su estado.; LoanLedger solo registra préstamos válidos asociados a clientes existentes, detecta identificadores duplicados y recupera los préstamos de un cliente en orden de inserción.; Las consultas de clientes o préstamos inexistentes tienen un comportamiento explícito y no producen excepciones accidentales ni modificaciones parciales. | — | — |
| f2 — Optimización con estructuras de datos eficientes | indexación con Map y control de unicidad con Set (ClientIndex y LoanIndex) | `src/main/java/com/pragma/loans/domain/indexed/ClientIndex.java:ClientIndex`; `src/main/java/com/pragma/loans/domain/indexed/LoanIndex.java:LoanIndex` | ClientIndex resuelve consultas por id con un Map y controla correos únicos normalizados con un Set, manteniendo ambos índices sincronizados.; LoanIndex localiza préstamos por id y recupera los préstamos de un cliente sin recorrer la colección completa, usando un Set para la agrupación.; Las operaciones rechazadas por duplicidad, referencias inexistentes o datos inválidos no modifican ningún índice.; Las pruebas de aceptación contrastan el comportamiento optimizado con los casos funcionales de f1 y explicitan el costo promedio O(1) y la memoria adicional O(n). | — | — |
| f3 — Análisis de complejidad y toma de decisiones | análisis de crecimiento y recomendación según carga y memoria | — | El análisis distingue el crecimiento lineal de las búsquedas básicas del costo promedio constante de las operaciones indexadas e incluye el costo O(n) de construir y almacenar los índices.; La recomendación cambia de forma determinista según el volumen, la cantidad de consultas y la prioridad de memoria, e incluye una justificación verificable.; Las muestras o perfiles inválidos se rechazan antes de producir un informe parcial. | — | — |
| f3 — Análisis de complejidad y toma de decisiones | adaptación de salida, serialización determinista y mapeo de fallos | `src/main/java/com/pragma/loans/adapter/out/report/ComplexityReportExporter.java:ComplexityReportExporter` | ComplexityReportExporter genera una representación determinista del informe y traduce los fallos del cliente de salida sin reportar una exportación exitosa. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| CRISTIAN, debe mejorar su algoritmia en java, aprendiendo a usar estructuras de datos mas eficientes como set y map. | `src/main/java/com/pragma/loans/domain/indexed/ClientIndex.java` (Map por id y Set de correos únicos); `src/main/java/com/pragma/loans/domain/indexed/LoanIndex.java` (Map de préstamos por id y agrupación por cliente con Set) | Verificada |

## Herramientas

- **Análisis de algoritmos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **pruebas de estrés**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Verificacion

Ejecuta este comando; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*