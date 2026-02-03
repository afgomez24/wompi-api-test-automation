# 🧪 Wompi API Automation – Serenity BDD

Proyecto de **automatización de pruebas de API** desarrollado en **Java**, utilizando **Serenity BDD**, **JUnit** y **Rest Assured** para validar el flujo de pagos de la plataforma Wompi.

Este proyecto hace parte de mi portafolio como **QA Automation Jr**, aplicando buenas prácticas de automatización, organización del código y pruebas basadas en comportamiento (BDD).

---

## 📌 Objetivo

Automatizar pruebas funcionales de integración vía API para el endpoint de creación de transacciones de Wompi, utilizando buenas prácticas de diseño, arquitectura desacoplada y escenarios orientados al negocio.

---

## 🧩 Tecnologías utilizadas

- **Java 17 (LTS)**
- **Maven**
- **Serenity BDD**
- **Junit**
- **Rest Assured**
- **Git**

---
## 🏗️ Patrón de diseño

### 🎭 Screenplay Pattern

El proyecto está basado en el patrón **Screenplay**, el cual permite:

- Desacoplar la lógica de negocio de la infraestructura
- Crear pruebas legibles para perfiles técnicos y no técnicos
- Facilitar la escalabilidad y el mantenimiento

**Elementos principales:**

- **Actor**: Representa al comercio que interactúa con la API
- **Ability**: Capacidad del actor para consumir APIs REST (`CallAnApi`)
- **Tasks**: Acciones que realiza el actor (ej. crear una transacción)
- **Models**: Representan los payloads de la API
- **Step Definitions**: Orquestan los escenarios BDD

---
## 📂 Arquitectura del proyecto

wompi-api-automation
│
├── src

│ └── test

│ ├── java

│ │ └── co.com.wompi.qa

│ │ ├── models

│ │ │ └── TransactionRequest.java

│ │ │
│ │ ├── runners

│ │ │ └── WompiTestRunner.java

│ │ │
│ │ ├── stepdefinitions

│ │ │ └── PaymentStepDefinitions.java

│ │ │
│ │ ├── tasks

│ │ │ └── CreateTransaction.java

│ │ │
│ │ └── utils

│ │ ├── Endpoints.java

│ │ └── TestData.java

│ │
│ └── resources

│ └── features

│ └── wompi_payment.feature

│
├── target # Archivos generados por la ejecución (no versionados)

├── .gitignore

└── pom.xml


---

## 🧱 Descripción de Carpetas y Archivos

### 📁 `models`
Contiene los modelos de datos utilizados en las peticiones HTTP.

- **TransactionRequest.java**  
  Representa el cuerpo (body) de la solicitud para crear una transacción en la API de Wompi.

---

### 📁 `runners`
Contiene la clase encargada de ejecutar las pruebas automatizadas.

- **WompiTestRunner.java**  
  Configura el runner de Serenity y JUnit para la ejecución de los escenarios definidos en Gherkin.

---

### 📁 `stepdefinitions`
Contiene la definición de los pasos de los escenarios BDD.

- **PaymentStepDefinitions.java**  
  Implementa los pasos `Given`, `When`, `Then` definidos en el archivo `.feature`, conectando el lenguaje natural con la lógica de automatización.

---

### 📁 `tasks`
Contiene las tareas que representan acciones que ejecuta el sistema bajo prueba.

- **CreateTransaction.java**  
  Encapsula la lógica para crear una transacción mediante una petición POST a la API.

---

### 📁 `utils`
Contiene clases de apoyo y configuración.

- **Endpoints.java**  
  Centraliza las URLs de los endpoints de la API.
  
- **TestData.java**  
  Maneja los datos de prueba utilizados durante la ejecución.

---

### 📁 `resources/features`
Contiene los escenarios escritos en lenguaje Gherkin.

- **wompi_payment.feature**  
  Define los escenarios de prueba para el flujo de pagos en Wompi utilizando BDD.

---

## ▶️ Ejecución de Pruebas

Para ejecutar todas las pruebas automatizadas desde la raíz del proyecto, utiliza:

```bash
mvn clean verify

```
---

## 📊 Reportes de Serenity

Al finalizar la ejecución, Serenity genera reportes automáticos con el detalle de cada escenario.

📍 Ruta del reporte:

- **target/site/serenity/index.html**

El reporte incluye:
- Escenarios ejecutados
- Evidencia paso a paso
- Resultado de cada prueba
- Tiempos de ejecución
---

## 🔐 Consideraciones

- No se versionan credenciales ni datos sensibles.
- Las configuraciones y endpoints se centralizan en clases utilitarias.
- El proyecto utiliza `.gitignore` para mantener el repositorio limpio.



