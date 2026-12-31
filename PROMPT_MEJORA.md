# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/pragma/loans/application/AlgorithmBenchmarkRunner.java` — La fase f1 se implementa aqui: este archivo es el ejercicio.
- `src/main/java/com/pragma/loans/adapter/out/report/ComplexityReportExporter.java` — La pieza p6 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Herramientas

- **Análisis de algoritmos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **pruebas de estrés**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Referencias colgando en el codigo que si esta

Cada una rompe la compilacion:

- `src/main/java/com/pragma/loans/domain/indexed/LoanIndex.java` — `Client.isPresent`: Se invoca `isPresent` sobre `Client`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
CONSTRUYE algoritmos eficientes, reconociendo los límites y costo computacional del código que construye.

### Reto
- Tema: Algoritmos eficientes
- Seniority: advanced-l2
- Tipo: practical
- Título: Optimización de algoritmos en Java
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Implementación de algoritmos básicos — objetivo: Crear algoritmos para gestionar la información de clientes y préstamos utilizando estructuras de datos básicas. — entregable (NO resolver): Algoritmos básicos implementados y probados.
- Fase 2: Optimización con estructuras de datos eficientes — objetivo: Reemplazar las estructuras de datos básicas con Set y Map para mejorar la eficiencia del algoritmo. — entregable (NO resolver): Índices ejecutables de clientes y préstamos basados en Map y Set, con pruebas de aceptación que demuestren corrección, atomicidad ante errores y eliminación de búsquedas lineales en las operaciones indexadas.
- Fase 3: Análisis de complejidad y toma de decisiones — objetivo: Analizar la complejidad de los algoritmos y tomar decisiones informadas sobre su uso en diferentes escenarios. — entregable (NO resolver): Analizador de complejidad y exportador del informe de recomendaciones, acompañados de pruebas que validen los cálculos, las decisiones y el manejo de fallos de salida.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/pragma/loans/application/AlgorithmBenchmarkRunner.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loans.application;

import com.pragma.loans.domain.model.WorkloadProfile;

import java.util.Objects;

/**
 * Orquesta la comparacion experimental sin incorporar reglas algorimicas al dominio.
 * La generacion de datos, las mediciones y la exportacion son la superficie del reto.
 */
public final class AlgorithmBenchmarkRunner implements Runnable {

    public static final int CLIENT_COUNT = 1_000;
    public static final int LOAN_COUNT = 5_000;
    public static final int QUERY_COUNT = 1_000;
    public static final long MEMORY_BUDGET_BYTES = 512L * 1024L * 1024L;

    private final WorkloadProfile workloadProfile;

    public AlgorithmBenchmarkRunner() {
        this(new WorkloadProfile(CLIENT_COUNT, LOAN_COUNT, QUERY_COUNT, MEMORY_BUDGET_BYTES));
    }

    public AlgorithmBenchmarkRunner(WorkloadProfile workloadProfile) {
        this.workloadProfile = Objects.requireNonNull(workloadProfile, "workloadProfile must not be null");
    }

    public WorkloadProfile workloadProfile() {
        return workloadProfile;
    }

    @Override
    public void run() {
      throw new UnsupportedOperationException("TODO(reto): run");
    }

    public void execute() {
      throw new UnsupportedOperationException("TODO(reto): execute");
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/model/Client.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/model/Loan.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/model/AlgorithmSample.java ===
package com.pragma.loans.domain.model;

import java.util.Objects;

/**
 * Evidencia descriptiva de una medicion. Una muestra aislada no demuestra una
 * clase de complejidad: debe contrastarse con varios volumenes y conteos de operaciones.
 */
public record AlgorithmSample(
        String implementation,
        String operation,
        int volume,
        long elapsedNanos,
        long memoryBytes) {

    public AlgorithmSample {
        implementation = requireText(implementation, "implementation");
        operation = requireText(operation, "operation");
        if (volume < 0) {
            throw new IllegalArgumentException("volume must not be negative");
        }
        if (elapsedNanos < 0) {
            throw new IllegalArgumentException("elapsedNanos must not be negative");
        }
        if (memoryBytes < 0) {
            throw new IllegalArgumentException("memoryBytes must not be negative");
        }
    }

    public AlgorithmSample(
            String implementation,
            String operation,
            long volume,
            long elapsedNanos,
            long memoryBytes) {
        this(implementation, operation, Math.toIntExact(volume), elapsedNanos, memoryBytes);
    }

    public double elapsedMillis() {
        return elapsedNanos / 1_000_000.0;
    }

    public double memoryMebibytes() {
        return memoryBytes / (1024.0 * 1024.0);
    }

    public String structure() {
        return implementation;
    }

    public int dataSize() {
        return volume;
    }

    public long elapsedTimeNanos() {
        return elapsedNanos;
    }

    public long usedMemoryBytes() {
        return memoryBytes;
    }

    public long observedMemoryBytes() {
        return memoryBytes;
    }

    public String observation() {
        return String.format(
                "%s | %s | volume=%d | elapsedNanos=%d | memoryBytes=%d",
                implementation,
                operation,
                volume,
                elapsedNanos,
                memoryBytes);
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/model/WorkloadProfile.java ===
package com.pragma.loans.domain.model;

/**
 * Volumen reproducible del escenario. Separa la carga de entrada de las consultas
 * para que el costo de construir indices tambien pueda incluirse en el analisis.
 */
public record WorkloadProfile(
        int clientCount,
        int loanCount,
        int queryCount,
        long memoryBudgetBytes) {

    public WorkloadProfile {
        if (clientCount < 0) {
            throw new IllegalArgumentException("clientCount must not be negative");
        }
        if (loanCount < 0) {
            throw new IllegalArgumentException("loanCount must not be negative");
        }
        if (queryCount < 0) {
            throw new IllegalArgumentException("queryCount must not be negative");
        }
        if (memoryBudgetBytes < 0) {
            throw new IllegalArgumentException("memoryBudgetBytes must not be negative");
        }
    }

    public long totalOperations() {
        long dataOperations = Math.addExact((long) clientCount, loanCount);
        return Math.addExact(dataOperations, queryCount);
    }

    public double memoryBudgetMebibytes() {
        return memoryBudgetBytes / (1024.0 * 1024.0);
    }

    public boolean hasMemoryBudget() {
        return memoryBudgetBytes > 0;
    }

    public int clients() {
        return clientCount;
    }

    public int loans() {
        return loanCount;
    }

    public int queries() {
        return queryCount;
    }

    public long memoryLimitBytes() {
        return memoryBudgetBytes;
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/model/ComplexityReport.java ===
package com.pragma.loans.domain.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Informe inmutable con orden estable. Los costos representan operaciones
 * proyectadas; las muestras y sus observaciones solo aportan evidencia descriptiva.
 */
public record ComplexityReport(
        Map<String, ?> complexityValues,
        Map<String, ? extends Number> projectedCostValues,
        Collection<?> sampleEvidence,
        String recommendation,
        Collection<String> tradeOffValues) {

    public ComplexityReport {
        complexityValues = immutableComplexities(complexityValues);
        projectedCostValues = immutableProjectedCosts(projectedCostValues);
        sampleEvidence = immutableEvidence(sampleEvidence);
        recommendation = requireText(recommendation, "recommendation");
        tradeOffValues = immutableTextList(tradeOffValues, "tradeOffs");
    }

    public Map<String, String> complexityByOperation() {
        Map<String, String> copy = new TreeMap<>();
        for (Map.Entry<String, ?> entry : complexityValues.entrySet()) {
            copy.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return Collections.unmodifiableMap(copy);
    }

    public Map<String, String> complexitiesByOperation() {
        return complexityByOperation();
    }

    public Map<String, Long> projectedCosts() {
        Map<String, Long> copy = new TreeMap<>();
        for (Map.Entry<String, ? extends Number> entry : projectedCostValues.entrySet()) {
            copy.put(entry.getKey(), entry.getValue().longValue());
        }
        return Collections.unmodifiableMap(copy);
    }

    public List<AlgorithmSample> samples() {
        return sampleEvidence.stream()
                .filter(AlgorithmSample.class::isInstance)
                .map(AlgorithmSample.class::cast)
                .toList();
    }

    public List<String> sampleObservations() {
        List<String> observations = new ArrayList<>();
        for (Object evidence : sampleEvidence) {
            if (evidence instanceof AlgorithmSample sample) {
                observations.add(sample.observation());
            } else {
                observations.add((String) evidence);
            }
        }
        return List.copyOf(observations);
    }

    public List<String> observations() {
        return sampleObservations();
    }

    public List<String> tradeOffs() {
        return List.copyOf(tradeOffValues);
    }

    public List<String> tradeoffs() {
        return tradeOffs();
    }

    public String toText() {
        StringBuilder text = new StringBuilder(512);
        text.append("Complexity report\n");
        text.append("Complexity by operation:\n");
        appendComplexitySection(text);
        text.append("Projected operation costs:\n");
        appendCostSection(text);
        text.append("Sample observations:\n");
        appendTextSection(text, sampleObservations());
        text.append("Recommendation:\n  ").append(recommendation).append('\n');
        text.append("Trade-offs:\n");
        appendTextSection(text, tradeOffs());
        return text.toString();
    }

    public String render() {
        return toText();
    }

    private void appendComplexitySection(StringBuilder text) {
        Map<String, String> complexities = complexityByOperation();
        if (complexities.isEmpty()) {
            text.append("  (none)\n");
            return;
        }
        for (Map.Entry<String, String> entry : complexities.entrySet()) {
            text.append("  ")
                    .append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append('\n');
        }
    }

    private void appendCostSection(StringBuilder text) {
        Map<String, Long> costs = projectedCosts();
        if (costs.isEmpty()) {
            text.append("  (none)\n");
            return;
        }
        for (Map.Entry<String, Long> entry : costs.entrySet()) {
            text.append("  ")
                    .append(entry.getKey())
                    .append(": ")
                    .append(entry.getValue())
                    .append('\n');
        }
    }

    private static void appendTextSection(StringBuilder text, List<String> values) {
        if (values.isEmpty()) {
            text.append("  (none)\n");
            return;
        }
        for (String value : values) {
            text.append("  - ").append(value).append('\n');
        }
    }

    private static Map<String, String> immutableComplexities(Map<String, ?> source) {
        Objects.requireNonNull(source, "complexityByOperation must not be null");
        Map<String, String> copy = new TreeMap<>();
        for (Map.Entry<String, ?> entry : source.entrySet()) {
            String operation = requireText(entry.getKey(), "operation");
            Object value = Objects.requireNonNull(
                    entry.getValue(),
                    "complexity for " + operation + " must not be null");
            copy.put(operation, requireText(value.toString(), "complexity"));
        }
        return Collections.unmodifiableMap(copy);
    }

    private static Map<String, Long> immutableProjectedCosts(
            Map<String, ? extends Number> source) {
        Objects.requireNonNull(source, "projectedCosts must not be null");
        Map<String, Long> copy = new TreeMap<>();
        for (Map.Entry<String, ? extends Number> entry : source.entrySet()) {
            String operation = requireText(entry.getKey(), "operation");
            Number value = Objects.requireNonNull(
                    entry.getValue(),
                    "projected cost for " + operation + " must not be null");
            copy.put(operation, wholeNonNegativeCost(value, operation));
        }
        return Collections.unmodifiableMap(copy);
    }

    private static long wholeNonNegativeCost(Number value, String operation) {
        final long cost;
        try {
            cost = new BigDecimal(value.toString()).longValueExact();
        } catch (NumberFormatException | ArithmeticException exception) {
            throw new IllegalArgumentException(
                    "projected cost for " + operation + " must be a whole number",
                    exception);
        }
        if (cost < 0) {
            throw new IllegalArgumentException(
                    "projected cost for " + operation + " must not be negative");
        }
        return cost;
    }

    private static List<Object> immutableEvidence(Collection<?> source) {
        Objects.requireNonNull(source, "sampleObservations must not be null");
        List<Object> copy = new ArrayList<>(source.size());
        for (Object item : source) {
            if (item instanceof AlgorithmSample sample) {
                copy.add(sample);
            } else if (item instanceof String observation) {
                copy.add(requireText(observation, "sampleObservation"));
            } else {
                throw new IllegalArgumentException(
                        "sample evidence must contain AlgorithmSample values or text observations");
            }
        }
        return Collections.unmodifiableList(copy);
    }

    private static List<String> immutableTextList(Collection<String> source, String fieldName) {
        Objects.requireNonNull(source, fieldName + " must not be null");
        List<String> copy = new ArrayList<>(source.size());
        for (String value : source) {
            copy.add(requireText(value, fieldName + " entry"));
        }
        return List.copyOf(copy);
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

// === ARCHIVO: src/main/java/com/pragma/loans/adapter/out/report/ComplexityReportExporter.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.loans.adapter.out.report;

import com.pragma.loans.domain.exception.ReportExportException;
import com.pragma.loans.domain.model.ComplexityReport;
import com.pragma.loans.domain.model.ExportReceipt;
import com.pragma.loans.domain.port.ReportOutputClient;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.lang.reflect.RecordComponent;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public final class ComplexityReportExporter {

    private static final String INSUFFICIENT_DATA_MARKER =
            "Estado del análisis: sin datos suficientes. No hay datos suficientes para determinar "
                    + "la complejidad (SIN_DATOS_SUFICIENTES / DATOS_INSUFICIENTES / INSUFFICIENT_DATA).";

    private static final List<String> OUTPUT_OPERATIONS = List.of(
            "publish",
            "write",
            "send",
            "export",
            "deliver",
            "emit",
            "output",
            "save",
            "store",
            "dispatch");

    private final ReportOutputClient reportOutputClient;

    public ComplexityReportExporter(ReportOutputClient reportOutputClient) {
        this.reportOutputClient = Objects.requireNonNull(
                reportOutputClient,
                "reportOutputClient must not be null");
    }

    public ExportReceipt export(ComplexityReport report) {
      throw new UnsupportedOperationException("TODO(reto): export");
    }

    private String render(ComplexityReport report) {
      throw new UnsupportedOperationException("TODO(reto): render");
    }

    private boolean hasAnalysisEvidence(ComplexityReport report) {
      throw new UnsupportedOperationException("TODO(reto): hasAnalysisEvidence");
    }

    private OutputInvocation invokeOutput(String document) {
      throw new UnsupportedOperationException("TODO(reto): invokeOutput");
    }

    private Method findOutputOperation() {
      throw new UnsupportedOperationException("TODO(reto): findOutputOperation");
    }

    private boolean isOutputOperation(Method method) {
      throw new UnsupportedOperationException("TODO(reto): isOutputOperation");
    }

    private int operationRank(Method method) {
      throw new UnsupportedOperationException("TODO(reto): operationRank");
    }

    private Object outputArgument(Class<?> parameterType, String document) {
      throw new UnsupportedOperationException("TODO(reto): outputArgument");
    }

    private ExportReceipt confirmedReceipt(OutputInvocation invocation, String document) {
      throw new UnsupportedOperationException("TODO(reto): confirmedReceipt");
    }

    private ExportReceipt buildReceipt(String document, Object outputMetadata) {
      throw new UnsupportedOperationException("TODO(reto): buildReceipt");
    }

    private Constructor<?> receiptConstructor() {
      throw new UnsupportedOperationException("TODO(reto): receiptConstructor");
    }

    private Object receiptArgument(
            Class<?> type,
            String rawName,
            String document,
            Object metadata) {
              throw new UnsupportedOperationException("TODO(reto): receiptArgument");
            }

    private long temporalOrSize(String name, String document) {
      throw new UnsupportedOperationException("TODO(reto): temporalOrSize");
    }

    private long utf8Length(String document) {
      throw new UnsupportedOperationException("TODO(reto): utf8Length");
    }

    private Object successfulEnum(Class<?> type) {
      throw new UnsupportedOperationException("TODO(reto): successfulEnum");
    }

    private String receiptText(String name, String document, Object metadata) {
      throw new UnsupportedOperationException("TODO(reto): receiptText");
    }

    private ReportExportException exportFailure(String action, Throwable cause) {
      throw new UnsupportedOperationException("TODO(reto): exportFailure");
    }

    private static ReportExportException newExportException(String message, Throwable cause) {
      throw new UnsupportedOperationException("TODO(reto): newExportException");
    }

    private static ReportExportException tryCreateException(
            Constructor<?>[] constructors,
            String message,
            Throwable cause,
            boolean requireCauseParameter) {
              throw new UnsupportedOperationException("TODO(reto): tryCreateException");
            }

    private static boolean accepts(Class<?> parameterType, Object value) {
      throw new UnsupportedOperationException("TODO(reto): accepts");
    }

    private record OutputInvocation(Method operation, Object value) {
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/model/ExportReceipt.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/port/ReportOutputClient.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/exception/ReportExportException.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/port/ClientDirectory.java ===
package com.pragma.loans.domain.port;

import com.pragma.loans.domain.model.Client;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para administrar clientes. El dominio depende de este contrato
 * y no de la estructura con la que cada adaptador almacene o localice la información.
 */
public interface ClientDirectory {

    Client register(Client client);

    Optional<Client> findById(String clientId);

    Optional<Client> findByEmail(String email);

    boolean contains(String clientId);

    boolean containsEmail(String email);

    List<Client> findAll();

    int count();

    default Client add(Client client) {
        return register(client);
    }

    default Client save(Client client) {
        return register(client);
    }

    default Client registerClient(Client client) {
        return register(client);
    }

    default Optional<Client> findClientById(String clientId) {
        return findById(clientId);
    }

    default Optional<Client> findClientByEmail(String email) {
        return findByEmail(email);
    }

    default List<Client> clients() {
        return findAll();
    }

    default List<Client> allClients() {
        return findAll();
    }

    default int size() {
        return count();
    }

    default int clientCount() {
        return count();
    }

    default boolean isEmpty() {
        return count() == 0;
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/baseline/ClientCatalog.java ===
package com.pragma.loans.domain.baseline;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateClientException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.port.ClientDirectory;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Implementación lineal de referencia. Cada inserción y cada consulta recorre el
 * ArrayList completo, por lo que su costo de búsqueda es O(n) y su memoria O(n).
 */
public final class ClientCatalog implements ClientDirectory {

    private final List<Client> clients;

    public ClientCatalog() {
        this.clients = new ArrayList<>();
    }

    public ClientCatalog(List<Client> initialClients) {
        this();
        Objects.requireNonNull(initialClients, "initialClients must not be null");
        for (Client client : initialClients) {
            register(client);
        }
    }

    @Override
    public Client register(Client client) {
        Client candidate = Objects.requireNonNull(client, "client must not be null");
        ensureUnique(candidate);
        clients.add(candidate);
        return candidate;
    }

    @Override
    public Optional<Client> findById(String clientId) {
        String normalizedId = normalizedLookup(clientId);
        if (normalizedId == null) {
            return Optional.empty();
        }
        for (Client client : clients) {
            if (client.id().equals(normalizedId)) {
                return Optional.of(client);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Client> findByEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }
        final String normalizedEmail;
        try {
            normalizedEmail = Client.normalizeEmail(email);
        } catch (IllegalArgumentException exception) {
            return Optional.empty();
        }
        for (Client client : clients) {
            if (client.hasEmail(normalizedEmail)) {
                return Optional.of(client);
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean contains(String clientId) {
        return findById(clientId).isPresent();
    }

    @Override
    public boolean containsEmail(String email) {
        return findByEmail(email).isPresent();
    }

    @Override
    public List<Client> findAll() {
        return List.copyOf(clients);
    }

    @Override
    public int count() {
        return clients.size();
    }

    public Client requireById(String clientId) {
        return findById(clientId).orElseThrow(() ->
                new ClientNotFoundException("Client not found: " + clientId));
    }

    public Client requireByEmail(String email) {
        return findByEmail(email).orElseThrow(() ->
                new ClientNotFoundException("Client not found for email: " + email));
    }

    public boolean removeById(String clientId) {
        String normalizedId = normalizedLookup(clientId);
        if (normalizedId == null) {
            return false;
        }
        for (int index = 0; index < clients.size(); index++) {
            if (clients.get(index).id().equals(normalizedId)) {
                clients.remove(index);
                return true;
            }
        }
        return false;
    }

    private void ensureUnique(Client candidate) {
        for (Client existing : clients) {
            if (existing.id().equals(candidate.id())) {
                throw new DuplicateClientException(
                        "Client id already registered: " + candidate.id());
            }
            if (existing.hasEmail(candidate.email())) {
                throw new DuplicateClientException(
                        "Client email already registered: " + candidate.email());
            }
        }
    }

    private static String normalizedLookup(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/baseline/LoanLedger.java ===
package com.pragma.loans.domain.baseline;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateLoanException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.model.Loan;
import com.pragma.loans.domain.port.ClientDirectory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Registro baseline de préstamos. Valida cada referencia contra el directorio de
 * clientes y usa recorridos lineales tanto para escritura como para consulta.
 */
public final class LoanLedger {

    private final ClientDirectory clientDirectory;
    private final List<Loan> loans;

    public LoanLedger(ClientDirectory clientDirectory) {
        this.clientDirectory = Objects.requireNonNull(
                clientDirectory,
                "clientDirectory must not be null");
        this.loans = new ArrayList<>();
    }

    public LoanLedger() {
        this(new ClientCatalog());
    }

    public Loan register(Loan loan) {
        Loan candidate = Objects.requireNonNull(loan, "loan must not be null");
        requireExistingClient(candidate.clientId());
        ensureUniqueId(candidate.id());
        loans.add(candidate);
        return candidate;
    }

    public Loan add(Loan loan) {
        return register(loan);
    }

    public Loan save(Loan loan) {
        return register(loan);
    }

    public Loan registerLoan(Loan loan) {
        return register(loan);
    }

    public Loan addLoan(Loan loan) {
        return register(loan);
    }

    public Client registerClient(Client client) {
        return clientDirectory.register(client);
    }

    public Optional<Loan> findById(String loanId) {
        String normalizedId = normalizedLookup(loanId);
        if (normalizedId == null) {
            return Optional.empty();
        }
        for (Loan loan : loans) {
            if (loan.id().equals(normalizedId)) {
                return Optional.of(loan);
            }
        }
        return Optional.empty();
    }

    public Optional<Loan> findLoanById(String loanId) {
        return findById(loanId);
    }

    public List<Loan> findByClientId(String clientId) {
        String normalizedClientId = normalizedLookup(clientId);
        if (normalizedClientId == null) {
            return List.of();
        }
        List<Loan> matches = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.belongsTo(normalizedClientId)) {
                matches.add(loan);
            }
        }
        return List.copyOf(matches);
    }

    public List<Loan> findLoansByClientId(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findByClient(Client client) {
        Client requiredClient = Objects.requireNonNull(client, "client must not be null");
        return findByClientId(requiredClient.id());
    }

    public List<Loan> loansOf(Client client) {
        return findByClient(client);
    }

    public List<Loan> findAll() {
        return List.copyOf(loans);
    }

    public List<Loan> allLoans() {
        return findAll();
    }

    public List<Loan> loans() {
        return findAll();
    }

    public boolean contains(String loanId) {
        return findById(loanId).isPresent();
    }

    public int count() {
        return loans.size();
    }

    public int size() {
        return count();
    }

    public int loanCount() {
        return count();
    }

    public int countByClientId(String clientId) {
        return findByClientId(clientId).size();
    }

    public boolean isEmpty() {
        return loans.isEmpty();
    }

    public BigDecimal totalByClientId(String clientId) {
        BigDecimal total = BigDecimal.ZERO;
        for (Loan loan : findByClientId(clientId)) {
            total = total.add(loan.amount());
        }
        return total;
    }

    public ClientDirectory clientDirectory() {
        return clientDirectory;
    }

    private void requireExistingClient(String clientId) {
        clientDirectory.findById(clientId).orElseThrow(() ->
                new ClientNotFoundException("Client not found: " + clientId));
    }

    private void ensureUniqueId(String loanId) {
        for (Loan existing : loans) {
            if (existing.id().equals(loanId)) {
                throw new DuplicateLoanException(
                        "Loan id already registered: " + loanId);
            }
        }
    }

    private static String normalizedLookup(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/indexed/ClientIndex.java ===
package com.pragma.loans.domain.indexed;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateClientException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.port.ClientDirectory;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/**
 * Catalogo de clientes respaldado por indices hash. Los identificadores y los
 * correos normalizados se actualizan juntos para mantener ambas consultas en O(1).
 */
public final class ClientIndex implements ClientDirectory {

    private final Map<String, Client> clientsById = new LinkedHashMap<>();
    private final Map<String, String> clientIdsByEmail = new LinkedHashMap<>();
    private final Set<String> registeredEmails = new LinkedHashSet<>();

    public ClientIndex() {
    }

    public void register(Client client) {
        Client candidate = Objects.requireNonNull(client, "client must not be null");
        String clientId = candidate.id();
        String normalizedEmail = candidate.normalizedEmail();

        if (clientsById.containsKey(clientId)) {
            throw DuplicateClientException.forId(clientId);
        }
        if (registeredEmails.contains(normalizedEmail)) {
            throw DuplicateClientException.forEmail(normalizedEmail);
        }

        clientsById.put(clientId, candidate);
        clientIdsByEmail.put(normalizedEmail, clientId);
        registeredEmails.add(normalizedEmail);
    }

    public void add(Client client) {
        register(client);
    }

    public void save(Client client) {
        register(client);
    }

    public void put(Client client) {
        register(client);
    }

    public void addClient(Client client) {
        register(client);
    }

    public void registerClient(Client client) {
        register(client);
    }

    public void saveClient(Client client) {
        register(client);
    }

    public boolean tryAdd(Client client) {
        Objects.requireNonNull(client, "client must not be null");
        if (clientsById.containsKey(client.id())
                || registeredEmails.contains(client.normalizedEmail())) {
            return false;
        }
        register(client);
        return true;
    }

    public void addAll(Collection<? extends Client> clients) {
        Objects.requireNonNull(clients, "clients must not be null");
        for (Client client : clients) {
            register(client);
        }
    }

    public Optional<Client> findById(String clientId) {
        String normalizedId = normalizeId(clientId);
        if (normalizedId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(clientsById.get(normalizedId));
    }

    public Optional<Client> getById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> findClientById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> getClientById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> lookupById(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> find(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> get(String clientId) {
        return findById(clientId);
    }

    public Optional<Client> findByEmail(String email) {
        String normalizedEmail = normalizeEmailForLookup(email);
        if (normalizedEmail == null) {
            return Optional.empty();
        }
        String clientId = clientIdsByEmail.get(normalizedEmail);
        if (clientId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(clientsById.get(clientId));
    }

    public Optional<Client> getByEmail(String email) {
        return findByEmail(email);
    }

    public Optional<Client> findClientByEmail(String email) {
        return findByEmail(email);
    }

    public Optional<Client> getClientByEmail(String email) {
        return findByEmail(email);
    }

    public Optional<Client> lookupByEmail(String email) {
        return findByEmail(email);
    }

    public Client requireById(String clientId) {
        return findById(clientId).orElseThrow(
                () -> new ClientNotFoundException("client not found: " + clientId));
    }

    public Client getRequiredById(String clientId) {
        return requireById(clientId);
    }

    public boolean containsId(String clientId) {
        String normalizedId = normalizeId(clientId);
        return normalizedId != null && clientsById.containsKey(normalizedId);
    }

    public boolean existsById(String clientId) {
        return containsId(clientId);
    }

    public boolean hasClient(String clientId) {
        return containsId(clientId);
    }

    public boolean containsEmail(String email) {
        String normalizedEmail = normalizeEmailForLookup(email);
        return normalizedEmail != null && registeredEmails.contains(normalizedEmail);
    }

    public boolean existsByEmail(String email) {
        return containsEmail(email);
    }

    public boolean isEmailRegistered(String email) {
        return containsEmail(email);
    }

    public boolean hasEmail(String email) {
        return containsEmail(email);
    }

    public QueryResult<Client> findAll() {
        return QueryResult.of(clientsById.values());
    }

    public QueryResult<Client> all() {
        return findAll();
    }

    public QueryResult<Client> clients() {
        return findAll();
    }

    public QueryResult<Client> listClients() {
        return findAll();
    }

    public QueryResult<Client> allClients() {
        return findAll();
    }

    public QueryResult<Client> getAllClients() {
        return findAll();
    }

    public QueryResult<Client> getClients() {
        return findAll();
    }

    public QueryResult<Client> list() {
        return findAll();
    }

    public QueryResult<Client> getAll() {
        return findAll();
    }

    public QueryResult<String> registeredEmails() {
        return QueryResult.of(registeredEmails);
    }

    public QueryResult<String> emailIndex() {
        return registeredEmails();
    }

    public Map<String, Client> snapshotById() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(clientsById));
    }

    public Map<String, String> snapshotEmailIndex() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(clientIdsByEmail));
    }

    public boolean removeById(String clientId) {
        String normalizedId = normalizeId(clientId);
        if (normalizedId == null) {
            return false;
        }
        Client removed = clientsById.remove(normalizedId);
        if (removed == null) {
            return false;
        }
        String normalizedEmail = removed.normalizedEmail();
        registeredEmails.remove(normalizedEmail);
        clientIdsByEmail.remove(normalizedEmail);
        return true;
    }

    public boolean remove(String clientId) {
        return removeById(clientId);
    }

    public boolean deleteById(String clientId) {
        return removeById(clientId);
    }

    public boolean delete(String clientId) {
        return removeById(clientId);
    }

    public boolean removeClient(String clientId) {
        return removeById(clientId);
    }

    public boolean remove(Client client) {
        return client != null && removeById(client.id());
    }

    public boolean removeByEmail(String email) {
        String normalizedEmail = normalizeEmailForLookup(email);
        if (normalizedEmail == null) {
            return false;
        }
        String clientId = clientIdsByEmail.get(normalizedEmail);
        return clientId != null && removeById(clientId);
    }

    public void clear() {
        clientsById.clear();
        clientIdsByEmail.clear();
        registeredEmails.clear();
    }

    public int size() {
        return clientsById.size();
    }

    public int count() {
        return clientsById.size();
    }

    public int clientCount() {
        return clientsById.size();
    }

    public boolean isEmpty() {
        return clientsById.isEmpty();
    }

    @Override
    public String toString() {
        return "ClientIndex{clients=" + clientsById.size()
                + ", indexedEmails=" + registeredEmails.size() + '}';
    }

    private static String normalizeId(String clientId) {
        if (clientId == null) {
            return null;
        }
        String trimmed = clientId.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private static String normalizeEmailForLookup(String email) {
        if (email == null) {
            return null;
        }
        try {
            return Client.normalizeEmail(email);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }

    /**
     * Resultado inmutable que conserva el orden de insercion y puede consumirse
     * como lista o como conjunto sin exponer los indices internos.
     */
    public static final class QueryResult<E> extends AbstractList<E> implements Set<E> {

        private final List<E> values;
        private final Set<E> uniqueValues;

        private QueryResult(Collection<? extends E> source) {
            Objects.requireNonNull(source, "source must not be null");
            this.uniqueValues = Collections.unmodifiableSet(new LinkedHashSet<>(source));
            this.values = List.copyOf(uniqueValues);
        }

        public static <E> QueryResult<E> of(Collection<? extends E> source) {
            return new QueryResult<>(source);
        }

        @Override
        public E get(int index) {
            return values.get(index);
        }

        @Override
        public int size() {
            return values.size();
        }

        @Override
        public Iterator<E> iterator() {
            return values.iterator();
        }

        @Override
        public ListIterator<E> listIterator() {
            return values.listIterator();
        }

        @Override
        public ListIterator<E> listIterator(int index) {
            return values.listIterator(index);
        }

        @Override
        public boolean contains(Object value) {
            return uniqueValues.contains(value);
        }

        @Override
        public boolean containsAll(Collection<?> candidates) {
            return uniqueValues.containsAll(candidates);
        }

        @Override
        public int indexOf(Object value) {
            return values.indexOf(value);
        }

        @Override
        public int lastIndexOf(Object value) {
            return values.lastIndexOf(value);
        }

        @Override
        public Object[] toArray() {
            return values.toArray();
        }

        @Override
        public <T> T[] toArray(T[] target) {
            return values.toArray(target);
        }

        @Override
        public List<E> subList(int fromIndex, int toIndex) {
            return new QueryResult<>(values.subList(fromIndex, toIndex));
        }

        @Override
        public boolean add(E element) {
            throw immutableResult();
        }

        @Override
        public void add(int index, E element) {
            throw immutableResult();
        }

        @Override
        public boolean addAll(Collection<? extends E> candidates) {
            throw immutableResult();
        }

        @Override
        public boolean addAll(int index, Collection<? extends E> candidates) {
            throw immutableResult();
        }

        @Override
        public E set(int index, E element) {
            throw immutableResult();
        }

        @Override
        public E remove(int index) {
            throw immutableResult();
        }

        @Override
        public boolean remove(Object value) {
            throw immutableResult();
        }

        @Override
        public boolean removeAll(Collection<?> candidates) {
            throw immutableResult();
        }

        @Override
        public boolean retainAll(Collection<?> candidates) {
            throw immutableResult();
        }

        @Override
        public boolean removeIf(Predicate<? super E> filter) {
            throw immutableResult();
        }

        @Override
        public void replaceAll(UnaryOperator<E> operator) {
            throw immutableResult();
        }

        @Override
        public void sort(Comparator<? super E> comparator) {
            throw immutableResult();
        }

        @Override
        public void clear() {
            throw immutableResult();
        }

        @Override
        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (other instanceof List<?> list) {
                return values.equals(list);
            }
            if (other instanceof Set<?> set) {
                return set.size() == size() && set.containsAll(values);
            }
            return false;
        }

        @Override
        public int hashCode() {
            return uniqueValues.hashCode();
        }

        private static UnsupportedOperationException immutableResult() {
            return new UnsupportedOperationException("query results are immutable");
        }
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/indexed/LoanIndex.java ===
package com.pragma.loans.domain.indexed;

import com.pragma.loans.domain.exception.ClientNotFoundException;
import com.pragma.loans.domain.exception.DuplicateLoanException;
import com.pragma.loans.domain.model.Client;
import com.pragma.loans.domain.model.Loan;
import com.pragma.loans.domain.port.ClientDirectory;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * Registro de préstamos con acceso directo por identificador e índice secundario
 * por cliente. La construcción del índice tiene costo O(n), pero las consultas
 * posteriores evitan recorrer todos los préstamos.
 */
public final class LoanIndex implements Iterable<Loan> {

    private final Map<String, Loan> loansById;
    private final Map<String, LinkedHashSet<String>> loanIdsByClient;
    private final LinkedHashSet<String> loanIdsInInsertionOrder;
    private final Set<String> verifiedClientIds;
    private final ClientDirectory clientDirectory;
    private final Method clientLookupMethod;
    private final Method allClientsMethod;

    public LoanIndex() {
        this(new ClientIndex());
    }

    public LoanIndex(ClientDirectory clientDirectory) {
        this.clientDirectory = Objects.requireNonNull(
                clientDirectory,
                "clientDirectory must not be null");
        this.loansById = new LinkedHashMap<>();
        this.loanIdsByClient = new LinkedHashMap<>();
        this.loanIdsInInsertionOrder = new LinkedHashSet<>();
        this.verifiedClientIds = new LinkedHashSet<>();
        this.clientLookupMethod = findClientDirectoryMethod("findById", String.class);
        this.allClientsMethod = findClientDirectoryMethod("findAll");
    }

    public Loan registerLoan(Loan loan) {
        Objects.requireNonNull(loan, "loan must not be null");
        store(loan);
        return loan;
    }

    public Loan addLoan(Loan loan) {
        return registerLoan(loan);
    }

    public Loan saveLoan(Loan loan) {
        return registerLoan(loan);
    }

    public Loan register(Loan loan) {
        return registerLoan(loan);
    }

    public Loan add(Loan loan) {
        return registerLoan(loan);
    }

    public Loan save(Loan loan) {
        return registerLoan(loan);
    }

    public Loan registerLoan(String loanId, String clientId, BigDecimal amount) {
        return registerLoan(new Loan(loanId, clientId, amount));
    }

    public Loan registerLoan(String loanId, Client client, BigDecimal amount) {
        return registerLoan(new Loan(loanId, client, amount));
    }

    public Loan registerLoan(Client client, String loanId, BigDecimal amount) {
        return registerLoan(new Loan(loanId, client, amount));
    }

    public Loan addLoan(String loanId, String clientId, BigDecimal amount) {
        return registerLoan(loanId, clientId, amount);
    }

    public Loan addLoan(String loanId, Client client, BigDecimal amount) {
        return registerLoan(loanId, client, amount);
    }

    public Loan register(String loanId, String clientId, BigDecimal amount) {
        return registerLoan(loanId, clientId, amount);
    }

    public Loan register(String loanId, Client client, BigDecimal amount) {
        return registerLoan(loanId, client, amount);
    }

    public Optional<Loan> findById(String loanId) {
        String normalized = normalizeLookup(loanId);
        if (normalized == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(loansById.get(normalized));
    }

    public Optional<Loan> findLoanById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> getLoanById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> getById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> loanById(String loanId) {
        return findById(loanId);
    }

    public Optional<Loan> find(String loanId) {
        return findById(loanId);
    }

    public List<Loan> findByClientId(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return List.of();
        }

        LinkedHashSet<String> loanIds = loanIdsByClient.get(normalized);
        if (loanIds == null || loanIds.isEmpty()) {
            return List.of();
        }

        List<Loan> matches = new ArrayList<>(loanIds.size());
        for (String loanId : loanIds) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                matches.add(loan);
            }
        }
        return List.copyOf(matches);
    }

    public List<Loan> findLoansByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findLoansByClientId(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> findByClient(Client client) {
        Objects.requireNonNull(client, "client must not be null");
        return findByClientId(client.id());
    }

    public List<Loan> getLoansByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> getLoansByClientId(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> getLoansForClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> loansByClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> loansForClient(String clientId) {
        return findByClientId(clientId);
    }

    public List<Loan> loansOfClient(String clientId) {
        return findByClientId(clientId);
    }

    public Set<Loan> loanSetByClient(String clientId) {
        return Collections.unmodifiableSet(
                new LinkedHashSet<>(findByClientId(clientId)));
    }

    public Set<Loan> findLoanSetByClient(String clientId) {
        return loanSetByClient(clientId);
    }

    public Set<Loan> loanSetForClient(String clientId) {
        return loanSetByClient(clientId);
    }

    public List<Loan> findAll() {
        List<Loan> result = new ArrayList<>(loanIdsInInsertionOrder.size());
        for (String loanId : loanIdsInInsertionOrder) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                result.add(loan);
            }
        }
        return List.copyOf(result);
    }

    public List<Loan> allLoans() {
        return findAll();
    }

    public List<Loan> loans() {
        return findAll();
    }

    public List<Loan> listLoans() {
        return findAll();
    }

    public List<Loan> getLoans() {
        return findAll();
    }

    public boolean containsLoan(String loanId) {
        String normalized = normalizeLookup(loanId);
        return normalized != null && loansById.containsKey(normalized);
    }

    public boolean contains(String loanId) {
        return containsLoan(loanId);
    }

    public boolean existsById(String loanId) {
        return containsLoan(loanId);
    }

    public boolean hasLoan(String loanId) {
        return containsLoan(loanId);
    }

    public int size() {
        return loansById.size();
    }

    public int count() {
        return size();
    }

    public int loanCount() {
        return size();
    }

    public int totalLoans() {
        return size();
    }

    public int numberOfLoans() {
        return size();
    }

    public int countByClient(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return 0;
        }
        Set<String> loanIds = loanIdsByClient.get(normalized);
        return loanIds == null ? 0 : loanIds.size();
    }

    public int loanCountByClient(String clientId) {
        return countByClient(clientId);
    }

    public boolean hasLoansForClient(String clientId) {
        return countByClient(clientId) > 0;
    }

    public boolean isEmpty() {
        return loansById.isEmpty();
    }

    public Set<String> clientIdsWithLoans() {
        return Collections.unmodifiableSet(
                new LinkedHashSet<>(loanIdsByClient.keySet()));
    }

    public Set<String> loanIdsForClient(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return Set.of();
        }
        Set<String> loanIds = loanIdsByClient.get(normalized);
        if (loanIds == null || loanIds.isEmpty()) {
            return Set.of();
        }
        return immutableIdSet(loanIds);
    }

    public Map<String, Set<String>> loanIdsByClientSnapshot() {
        Map<String, Set<String>> snapshot = new LinkedHashMap<>();
        for (Map.Entry<String, LinkedHashSet<String>> entry : loanIdsByClient.entrySet()) {
            snapshot.put(entry.getKey(), immutableIdSet(entry.getValue()));
        }
        return Collections.unmodifiableMap(snapshot);
    }

    public Map<String, List<Loan>> loansGroupedByClient() {
        Map<String, List<Loan>> grouped = new LinkedHashMap<>();
        for (String clientId : loanIdsByClient.keySet()) {
            grouped.put(clientId, findByClientId(clientId));
        }
        return Collections.unmodifiableMap(grouped);
    }

    public BigDecimal totalAmount() {
        BigDecimal total = BigDecimal.ZERO;
        for (String loanId : loanIdsInInsertionOrder) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                total = total.add(loan.amount());
            }
        }
        return total;
    }

    public BigDecimal totalAmountByClient(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return BigDecimal.ZERO;
        }

        Set<String> loanIds = loanIdsByClient.get(normalized);
        if (loanIds == null || loanIds.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal total = BigDecimal.ZERO;
        for (String loanId : loanIds) {
            Loan loan = loansById.get(loanId);
            if (loan != null) {
                total = total.add(loan.amount());
            }
        }
        return total;
    }

    public BigDecimal totalAmountForClient(String clientId) {
        return totalAmountByClient(clientId);
    }

    public ClientDirectory clientDirectory() {
        return clientDirectory;
    }

    public void clear() {
        loansById.clear();
        loanIdsByClient.clear();
        loanIdsInInsertionOrder.clear();
        verifiedClientIds.clear();
    }

    @Override
    public Iterator<Loan> iterator() {
        return findAll().iterator();
    }

    private void store(Loan loan) {
        if (loansById.containsKey(loan.id())) {
            throw new DuplicateLoanException(loan.id());
        }

        ensureClientExists(loan.clientId());

        loansById.put(loan.id(), loan);
        loanIdsInInsertionOrder.add(loan.id());
        loanIdsByClient
                .computeIfAbsent(loan.clientId(), ignored -> new LinkedHashSet<>())
                .add(loan.id());
    }

    private void ensureClientExists(String clientId) {
        if (!clientExists(clientId)) {
            throw new ClientNotFoundException(clientId);
        }
    }

    private boolean clientExists(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return false;
        }

        Boolean exists;
        try {
            exists = clientDirectory.contains(normalized);
            if (!exists) {
                Optional<Client> client = clientDirectory.findById(normalized);
                exists = client != null && client.isPresent();
            }
        } catch (RuntimeException exception) {
            exists = presenceByLookupMethod(normalized);
            if (exists == null) {
                exists = presenceByAllClientsMethod(normalized);
            }
            if (exists == null) {
                exists = presenceByState(normalized);
            }
        }

        if (Boolean.TRUE.equals(exists)) {
            verifiedClientIds.add(normalized);
            return true;
        }

        verifiedClientIds.remove(normalized);
        return false;
    }

    private Boolean presenceByLookupMethod(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null || clientLookupMethod == null) {
            return null;
        }

        try {
            Object result = clientLookupMethod.invoke(clientDirectory, normalized);
            return interpretLookupResult(result, normalized);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            return null;
        }
    }

    private Boolean presenceByAllClientsMethod(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null || allClientsMethod == null) {
            return null;
        }

        try {
            Object result = allClientsMethod.invoke(clientDirectory);
            return interpretLookupResult(result, normalized);
        } catch (ReflectiveOperationException | RuntimeException exception) {
            return null;
        }
    }

    private static Boolean interpretLookupResult(Object result, String clientId) {
        if (result == null) {
            return false;
        }
        if (result instanceof Optional<?> optional) {
            return optional.isPresent();
        }
        if (result instanceof Boolean present) {
            return present;
        }
        if (result instanceof Client client) {
            return client.id().equals(clientId);
        }
        if (result instanceof String id) {
            return id.equals(clientId);
        }
        if (result instanceof Map<?, ?> map) {
            if (map.containsKey(clientId)) {
                return true;
            }
            for (Object value : map.values()) {
                if (value instanceof Client client && client.id().equals(clientId)) {
                    return true;
                }
            }
            return false;
        }
        if (result instanceof Iterable<?> iterable) {
            for (Object value : iterable) {
                if (value instanceof Client client && client.id().equals(clientId)) {
                    return true;
                }
                if (value instanceof String id && id.equals(clientId)) {
                    return true;
                }
            }
            return false;
        }
        return null;
    }

    private Boolean presenceByState(String clientId) {
        String normalized = normalizeLookup(clientId);
        if (normalized == null) {
            return false;
        }

        try {
            Optional<Client> client = clientDirectory.findById(normalized);
            return client != null && client.isPresent();
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private static boolean isClientStateField(Field field) {
        if (field == null || Modifier.isStatic(field.getModifiers())) {
            return false;
        }

        String fieldName = field.getName().toLowerCase(Locale.ENGLISH);
        if (!fieldName.contains("client") && !fieldName.contains("email")) {
            return false;
        }

        Class<?> fieldType = field.getType();
        return Map.class.isAssignableFrom(fieldType)
                || Set.class.isAssignableFrom(fieldType)
                || Collection.class.isAssignableFrom(fieldType);
    }

    private static Method findClientDirectoryMethod(
            String methodName,
            Class<?>... parameterTypes) {
        try {
            return ClientDirectory.class.getMethod(methodName, parameterTypes);
        } catch (NoSuchMethodException | SecurityException exception) {
            return null;
        }
    }

    private static Set<String> immutableIdSet(Collection<String> loanIds) {
        return Collections.unmodifiableSet(new LinkedHashSet<>(loanIds));
    }

    private static String normalizeLookup(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}

// === ARCHIVO: src/main/java/com/pragma/loans/domain/exception/DuplicateClientException.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/exception/ClientNotFoundException.java ===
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/exception/DuplicateLoanException.java ===
package com.pragma.loans.domain.exception;

import java.util.Objects;

/**
 * Excepción de dominio que impide registrar dos préstamos con el mismo
 * identificador. La regla pertenece al dominio porque la unicidad debe
 * conservarse tanto en el catálogo básico como en cualquier índice optimizado.
 */
public class DuplicateLoanException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public static final String ERROR_CODE = "DUPLICATE_LOAN";

    private final String loanId;

    /**
     * Crea la excepción usando el identificador que ya estaba registrado.
     *
     * @param loanId identificador duplicado del préstamo
     */
    public DuplicateLoanException(String loanId) {
        super(defaultMessage(loanId));
        this.loanId = normalizeIdentifier(loanId);
    }

    /**
     * Permite que un caso de uso precise la operación que detectó el duplicado
     * sin perder el identificador conflictivo.
     *
     * @param message descripción de la operación rechazada
     * @param loanId identificador que ya existe en el registro
     */
    public DuplicateLoanException(String message, String loanId) {
        super(validatedMessage(message));
        this.loanId = normalizeIdentifier(loanId);
    }

    /**
     * Conserva una causa técnica cuando un adaptador traduce un conflicto de
     * unicidad al error de dominio.
     *
     * @param message descripción del conflicto
     * @param cause causa original, si existe
     */
    public DuplicateLoanException(String message, Throwable cause) {
        super(validatedMessage(message), cause);
        this.loanId = null;
    }

    public String loanId() {
        return loanId;
    }

    public String errorCode() {
        return ERROR_CODE;
    }

    public boolean hasLoanId() {
        return loanId != null;
    }

    private static String defaultMessage(String loanId) {
        String normalizedId = normalizeIdentifier(loanId);
        return "Cannot register loan: a loan with id '" + normalizedId + "' already exists";
    }

    private static String normalizeIdentifier(String loanId) {
        Objects.requireNonNull(loanId, "loanId must not be null");
        String normalized = loanId.trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("loanId must not be blank");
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

// === ARCHIVO: src/main/java/com/pragma/loans/domain/analysis/ComplexityAnalyzer.java ===
package com.pragma.loans.domain.analysis;

import com.pragma.loans.domain.model.AlgorithmSample;
import com.pragma.loans.domain.model.ComplexityReport;
import com.pragma.loans.domain.model.WorkloadProfile;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Unidad pura de analisis: no usa Spring, reloj, aleatoriedad ni entrada/salida.
 *
 * Las muestras son evidencia descriptiva; la recomendacion se deriva de un modelo
 * determinista de operaciones y memoria para que el mismo perfil produzca siempre
 * el mismo informe aunque nanoTime cambie entre ejecuciones.
 */
public final class ComplexityAnalyzer {

    private static final long ARRAY_APPEND_COST = 1L;
    private static final long HASH_INSERT_COST = 3L;
    private static final long LINEAR_SCAN_COST = 1L;
    private static final long HASH_LOOKUP_COST = 2L;

    private static final long CLIENT_BASE_BYTES = 96L;
    private static final long LOAN_BASE_BYTES = 112L;
    private static final long INDEX_ENTRY_BYTES = 40L;

    private static final Comparator<AlgorithmSample> SAMPLE_ORDER = Comparator
            .comparing(AlgorithmSample::implementation)
            .thenComparing(AlgorithmSample::operation)
            .thenComparingInt(AlgorithmSample::volume)
            .thenComparingLong(AlgorithmSample::elapsedNanos)
            .thenComparingLong(AlgorithmSample::memoryBytes);

    /**
     * Valida la carga y las muestras, proyecta construccion y consultas, y
     * construye un informe inmutable con orden estable.
     */
    public ComplexityReport analyze(
            WorkloadProfile workload,
            Collection<AlgorithmSample> samples) {
        validate(workload, samples);

        List<AlgorithmSample> orderedSamples = sortSamples(samples);
        Projection projection = project(workload);

        return new ComplexityReport(
                complexityModel(),
                projectedCosts(workload, projection),
                evidence(orderedSamples),
                recommendation(workload, projection),
                tradeOffs(workload, projection));
    }

    public ComplexityReport analyze(WorkloadProfile workload) {
        return analyze(workload, List.of());
    }

    /**
     * Expone las proyecciones sin muestras para que la ejecucion pueda auditar
     * el costo de construir indices y de resolver la carga de consultas.
     */
    public Map<String, Long> projectOperations(WorkloadProfile workload) {
        validateWorkload(workload);
        return projectedCosts(workload, project(workload));
    }

    private static void validate(
            WorkloadProfile workload,
            Collection<AlgorithmSample> samples) {
        validateWorkload(workload);
        Objects.requireNonNull(samples, "samples must not be null");

        Map<String, Boolean> seen = new TreeMap<>();
        for (AlgorithmSample sample : samples) {
            Objects.requireNonNull(sample, "samples must not contain null entries");
            String key = sample.implementation()
                    + "|"
                    + sample.operation()
                    + "|"
                    + sample.volume();
            if (seen.putIfAbsent(key, Boolean.TRUE) != null) {
                throw new IllegalArgumentException(
                        "duplicate sample for implementation, operation and volume: " + key);
            }
        }
    }

    private static void validateWorkload(WorkloadProfile workload) {
        Objects.requireNonNull(workload, "workload must not be null");
        if (workload.clientCount() == 0 && workload.loanCount() == 0) {
            throw new IllegalArgumentException(
                    "workload must contain at least one client or loan");
        }
    }

    private static List<AlgorithmSample> sortSamples(
            Collection<AlgorithmSample> samples) {
        List<AlgorithmSample> ordered = new ArrayList<>(samples);
        ordered.sort(SAMPLE_ORDER);
        return ordered;
    }

    private static Projection project(WorkloadProfile workload) {
        long clients = workload.clientCount();
        long loans = workload.loanCount();
        long queries = workload.queryCount();

        long dataVolume = addExact(clients, loans, "data volume");
        long baselineBuild = multiplyExact(
                dataVolume, ARRAY_APPEND_COST, "baseline construction");
        long indexedBuild = multiplyExact(
                dataVolume, HASH_INSERT_COST, "indexed construction");

        // Cada consulta baseline recorre clientes y prestamos; el indice resuelve
        // el cliente y su cubeta con un numero constante de accesos hash.
        long scannedEntries = multiplyExact(
                queries, dataVolume, "baseline query scan");
        long baselineQueries = multiplyExact(
                scannedEntries, LINEAR_SCAN_COST, "baseline query operations");
        long indexedQueries = multiplyExact(
                queries, HASH_LOOKUP_COST, "indexed query operations");

        long baselineTotal = addExact(
                baselineBuild, baselineQueries, "baseline total operations");
        long indexedTotal = addExact(
                indexedBuild, indexedQueries, "indexed total operations");

        long baselineMemory = addExact(
                multiplyExact(clients, CLIENT_BASE_BYTES, "client storage"),
                multiplyExact(loans, LOAN_BASE_BYTES, "loan storage"),
                "baseline memory");
        long indexMemory = addExact(
                multiplyExact(clients, INDEX_ENTRY_BYTES, "client index"),
                multiplyExact(loans, INDEX_ENTRY_BYTES, "loan index"),
                "index memory");
        long indexedMemory = addExact(
                baselineMemory, indexMemory, "indexed memory");

        return new Projection(
                dataVolume,
                baselineBuild,
                indexedBuild,
                baselineQueries,
                indexedQueries,
                baselineTotal,
                indexedTotal,
                baselineMemory,
                indexedMemory);
    }

    private static Map<String, String> complexityModel() {
        Map<String, String> model = new TreeMap<>();
        model.put("baseline.build", "O(n)");
        model.put("baseline.findClientByEmail", "O(c)");
        model.put("baseline.registerLoan", "O(c + p)");
        model.put("baseline.findLoansByClient", "O(p)");
        model.put("baseline.memory", "O(c + p)");
        model.put("indexed.build", "O(c + p)");
        model.put("indexed.findClientByEmail", "O(1) average");
        model.put("indexed.registerLoan", "O(1) average");
        model.put("indexed.findLoansByClient", "O(1 + k)");
        model.put("indexed.memory", "O(c + p)");
        return model;
    }

    private static Map<String, Long> projectedCosts(
            WorkloadProfile workload,
            Projection projection) {
        Map<String, Long> costs = new TreeMap<>();
        costs.put("model.dataVolume", projection.dataVolume());
        costs.put("model.queryCount", (long) workload.queryCount());
        costs.put("baseline.buildOperations", projection.baselineBuild());
        costs.put("baseline.queryOperations", projection.baselineQueries());
        costs.put("baseline.totalOperations", projection.baselineTotal());
        costs.put("indexed.buildOperations", projection.indexedBuild());
        costs.put("indexed.queryOperations", projection.indexedQueries());
        costs.put("indexed.totalOperations", projection.indexedTotal());
        costs.put(
                "baseline.estimatedMemoryBytes",
                projection.baselineMemoryBytes());
        costs.put(
                "indexed.estimatedMemoryBytes",
                projection.indexedMemoryBytes());
        return costs;
    }

    private static List<Object> evidence(List<AlgorithmSample> samples) {
        if (samples.isEmpty()) {
            return List.of(
                    "SIN_DATOS_SUFICIENTES: no samples were provided; "
                            + "the recommendation uses the operation and memory model only.");
        }
        return new ArrayList<>(samples);
    }

    private static String recommendation(
            WorkloadProfile workload,
            Projection projection) {
        long budget = workload.memoryBudgetBytes();

        if (workload.hasMemoryBudget()
                && projection.baselineMemoryBytes() > budget) {
            return String.format(
                    Locale.ROOT,
                    "NO_VIABLE: neither ArrayList (%d bytes) nor the indexes "
                            + "(%d bytes) fit the %d-byte budget; reduce the workload "
                            + "or increase the budget.",
                    projection.baselineMemoryBytes(),
                    projection.indexedMemoryBytes(),
                    budget);
        }

        if (workload.hasMemoryBudget()
                && projection.indexedMemoryBytes() > budget) {
            return String.format(
                    Locale.ROOT,
                    "BASELINE_ARRAYLIST: the index needs %d bytes and exceeds the "
                            + "%d-byte budget; ArrayList keeps a projected total of "
                            + "%d operations.",
                    projection.indexedMemoryBytes(),
                    budget,
                    projection.baselineTotal());
        }

        if (projection.indexedTotal() < projection.baselineTotal()) {
            return String.format(
                    Locale.ROOT,
                    "INDEXED_MAP_SET: %d queries amortize index construction; "
                            + "projected total %d operations versus %d for ArrayList, "
                            + "with %d estimated memory bytes.",
                    workload.queryCount(),
                    projection.indexedTotal(),
                    projection.baselineTotal(),
                    projection.indexedMemoryBytes());
        }

        return String.format(
                Locale.ROOT,
                "BASELINE_ARRAYLIST: %d queries do not amortize the index; "
                        + "projected total %d operations versus %d for HashMap/HashSet, "
                        + "with lower estimated memory of %d bytes.",
                workload.queryCount(),
                projection.baselineTotal(),
                projection.indexedTotal(),
                projection.baselineMemoryBytes());
    }

    private static List<String> tradeOffs(
            WorkloadProfile workload,
            Projection projection) {
        List<String> tradeOffs = new ArrayList<>();
        tradeOffs.add(
                "ArrayList builds in O(n) with low constants and minimal memory, "
                        + "but every lookup scans the collection in O(n).");
        tradeOffs.add(
                "HashMap and HashSet provide average O(1) lookups, but index "
                        + "construction costs O(n) with higher constants and additional O(n) memory.");
        tradeOffs.add(
                "Projected operation counts define the recommendation; nanoTime "
                        + "measurements are descriptive evidence only and never prove a complexity class.");

        if (workload.hasMemoryBudget()) {
            tradeOffs.add(String.format(
                    Locale.ROOT,
                    "Memory budget: %d bytes; baseline estimate %d bytes; indexed estimate %d bytes.",
                    workload.memoryBudgetBytes(),
                    projection.baselineMemoryBytes(),
                    projection.indexedMemoryBytes()));
        } else {
            tradeOffs.add(
                    "No memory budget was configured, so the decision compares "
                            + "projected operation counts only.");
        }

        if (projection.indexedTotal() >= projection.baselineTotal()
                && workload.queryCount() > 0) {
            tradeOffs.add(
                    "The configured query volume does not amortize the index "
                            + "build cost in this scenario.");
        }
        return tradeOffs;
    }

    private static long addExact(long left, long right, String label) {
        try {
            return Math.addExact(left, right);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException(
                    label + " exceeds the supported range", exception);
        }
    }

    private static long multiplyExact(long left, long right, String label) {
        try {
            return Math.multiplyExact(left, right);
        } catch (ArithmeticException exception) {
            throw new IllegalArgumentException(
                    label + " exceeds the supported range", exception);
        }
    }

    private record Projection(
            long dataVolume,
            long baselineBuild,
            long indexedBuild,
            long baselineQueries,
            long indexedQueries,
            long baselineTotal,
            long indexedTotal,
            long baselineMemoryBytes,
            long indexedMemoryBytes) {
    }
}

// === ARCHIVO: src/main/resources/application.yml ===
# El reto es un benchmark en memoria: no necesita Tomcat, puertos ni API HTTP.
# La aplicacion arranca como proceso de consola, ejecuta el analisis y termina.
spring:
  application:
    name: loans-complexity-benchmark
  main:
    web-application-type: none
    banner-mode: off

loans:
  benchmark:
    # Volumen reproducible del escenario usado por el analisis comparativo.
    client-count: 1000
    loan-count: 5000
    # Carga de consultas configurable sin recompilar:
    # LOANS_QUERY_COUNT=250000 java -jar ... o la variable equivalente del IDE.
    query-count: ${LOANS_QUERY_COUNT:10000}
    # Presupuesto de memoria de 64 MiB expresado en bytes para evitar ambiguedades.
    # Un valor cero desactiva la restriccion de memoria en la recomendacion.
    memory-budget-bytes: ${LOANS_MEMORY_BUDGET_BYTES:67108864}
  report:
    # Ruta relativa al directorio de trabajo; el adaptador de salida la resuelve.
    # Se puede reemplazar con LOANS_REPORT_PATH sin tocar el codigo.
    path: ${LOANS_REPORT_PATH:reports/complexity-report.txt}
    # El mismo informe debe producir siempre la misma representacion UTF-8.
    charset: UTF-8

logging:
  level:
    root: INFO
    com.pragma.loans: INFO
  pattern:
    console: "%d{HH:mm:ss.SSS} %-5level %logger{36} - %msg%n"

// === ARCHIVO: src/main/java/com/pragma/loans/Application.java ===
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
```
