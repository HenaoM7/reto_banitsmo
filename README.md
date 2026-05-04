# Reto Banistmo — Automatización Web E2E

Proyecto de automatización de pruebas end-to-end sobre el portal web de Banistmo, implementado con el patrón **Screenplay** sobre **Serenity BDD + Cucumber + Selenium**.

El escenario automatizado navega por el flujo:  
**Inicio → Acerca de Nosotros → Información Corporativa**  
y valida que la pantalla desplegada sea la correcta.

---

## Tecnologías

| Herramienta        | Versión   |
|--------------------|-----------|
| Java JDK           | 11        |
| Gradle             | 8.5       |
| Serenity BDD       | 4.1.11    |
| Selenium WebDriver | 4.17.0    |
| Cucumber           | 7.15.0    |
| JUnit              | 5.10.0    |
| Navegador          | Chrome (driver descargado automáticamente) |

---

## Prerrequisitos

- JDK 11 o superior instalado y en el `PATH`
- Acceso a internet (Gradle descarga las dependencias en la primera ejecución)
- No es necesario instalar Gradle ni ChromeDriver manualmente

---

## Configuración

El archivo `src/test/resources/env.properties` contiene la URL base del portal:

```properties
ENV_URL=https://www.banistmo.com/wps/portal/banistmo/personas/
```

Para apuntar a otro entorno, edita únicamente ese valor.

---

## Estructura del proyecto

```
src/test/
├── java/com/banitsmo/
│   ├── interactions/       # Acciones de bajo nivel (abrir navegador)
│   ├── questions/          # Validaciones sobre el estado de la UI
│   ├── runners/            # Runner JUnit que lanza los escenarios
│   ├── stepdefinitions/    # Glue entre Gherkin y Screenplay
│   ├── tasks/              # Flujos de negocio reutilizables
│   └── userinterface/      # Page Objects con localizadores XPath
└── resources/
    ├── features/           # Escenarios Cucumber en español (Gherkin)
    ├── env.properties      # URL base del entorno
    ├── serenity.conf       # Configuración de Serenity y WebDriver
    └── junit-platform.properties  # Configuración de paralelismo
```

---

## Ejecución de pruebas

### Ejecutar todos los escenarios

```bash
# Linux / Mac
./gradlew clean test aggregate

# Windows
gradlew.bat clean test aggregate
```

### Ejecutar por etiqueta específica

```bash
gradlew.bat clean test aggregate -Dcucumber.filter.tags="@DescargaDocumentosProveedores"
```

### Ejecutar el runner directamente

```bash
gradlew.bat clean test --tests com.banitsmo.runners.BanitsmoTest aggregate
```

El reporte HTML de Serenity queda disponible en:

```
target/site/serenity/index.html
```

---

## Nota sobre la ejecución actual

Durante el desarrollo se identificó que el portal de Banistmo fue actualizado y el botón
**"Proveedores"** dentro de la sección *Información Corporativa* ya no existe en la página.
Por esta razón, la automatización llega correctamente hasta **Información Corporativa**
y los pasos siguientes están documentados en el feature file pero no pueden ejecutarse
hasta que el elemento sea restablecido en el portal.

---

## Repositorio

[https://github.com/HenaoM7/reto_banitsmo](https://github.com/HenaoM7/reto_banitsmo)
