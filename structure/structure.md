## 📂 Estructura del Proyecto

Este proyecto es un microservicio desarrollado con **Quarkus** siguiendo los principios de **Arquitectura Hexagonal (
Puertos y Adaptadores)** y **Clean Architecture**. La estructura está dividida en módulos para asegurar el
desacoplamiento de la lógica de negocio frente a las tecnologías externas.

### 🏛️ Módulos Principales

| Módulo                  | Descripción                                                                                                                                                                         |
|:------------------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **`qrk-transfer-core`** | **Capa de Negocio:** Contiene las reglas de negocio, entidades de dominio y casos de uso. Es independiente de cualquier framework o base de datos. Define los *Ports* (interfaces). |
| **`qrk-transfer-in`**   | **Capa de Entrada:** Implementa la capa de transporte (Web/REST). Aquí residen los controladores, mappers de entrada y manejadores de excepciones.                                  |
| **`qrk-transfer-out`**  | **Capa de Salida:** Implementa la persistencia (DB con Panache) y clientes para servicios externos (APIs de terceros).                                                              |
| **`qrk-transfer-app`**  | **Orquestador y Configuración:** Punto de entrada de Quarkus donde se centralizan los archivos `application.yml` y la configuración de los entornos.                                |
| **`qrk-shared`**        | **Recursos Compartidos:** Contiene utilitarios y excepciones genéricas que son transversales a todo el proyecto.                                                                    |

---

### 🔍 Detalle de la Estructura de Carpetas

#### `/docker`

Contiene los archivos de configuración para contenedores:

* `Dockerfile.jvm`: Ejecución sobre OpenJDK.
* `Dockerfile.native`: Compilación optimizada para binarios nativos (GraalVM).
* `Dockerfile.native-micro`: Versión ultra-reducida para entornos de alta eficiencia.

#### `/qrk-transfer-core` (Dominio)

* `domain`: Entidades de negocio.
* `in/../business/usecase`: Implementación de la lógica (ej. `ExecuteTransferUseCase`).
* `in/../port`: Contratos (interfaces) que definen cómo se comunica el core con la capa de entrada.
* `out/../port`: Contratos (interfaces) que definen cómo se comunica el core con la capa de salida.

#### `/qrk-transfer-in` (Capa de entrada)

* `web/controller`: Endpoints de la API REST.
* `handler`: Mapeo de excepciones de negocio a códigos de respuesta HTTP (`ExceptionMappers`).
* `mapper`: Conversión de objetos de petición (Request DTO) a objetos de dominio.

#### `/qrk-transfer-out` (Capa de salida)

* `data`: Interacción con la base de datos mediante entidades y repositorios.
* `external`: Clientes REST para integración con servicios externos.

---

```text
qrk-transfer-service
|-- docker
|   |-- Dockerfile.jvm
|   |-- Dockerfile.legacy-jar
|   |-- Dockerfile.native
|   `-- Dockerfile.native-micro
|-- qrk-shared
|   |-- pom.xml
|   `-- src/main/java/pe/qrk/shared
|       |-- exceptions
|       |   `-- BusinessException.java
|       `-- utils
|           `-- DateUtil.java
|-- qrk-transfer-app
|   |-- pom.xml
|   `-- src/main
|       `-- resources
|           |-- application.yml
|           `-- application-local.yml
|-- qrk-transfer-core
|   |-- pom.xml
|   `-- src/main/java/pe/qrk/transfer/core
|       |-- domain
|       |   |-- annotation
|       |   |   `-- UseCase.java
|       |   |-- constant
|       |   |-- dto
|       |   |   |-- request
|       |   |   `-- response
|       |   |-- enums
|       |   |   |-- CurrencyType.java
|       |   |   `-- TransferType.java
|       |   `-- model
|       |       |-- Account.java
|       |       `-- Transfer.java
|       |-- in
|       |   |-- cce
|       |   `-- own
|       |       |-- business
|       |       |   |-- dto
|       |       |   |   |-- request
|       |       |   |   |   `-- TransferRequestDto.java
|       |       |   |   `-- response
|       |       |   |       |-- TransferItemResponseDto.java
|       |       |   |       `-- TransferResponseDto.java
|       |       |   `-- usecase
|       |       |       |-- ExecuteQueryMovementsUseCase.java
|       |       |       `-- ExecuteTransferUseCase.java
|       |       `-- port
|       |           |-- ExecuteQueryMovementsInPort.java
|       |           `-- ExecuteTransferInPort.java
|       `-- out
|           |-- data
|           |   |-- AccountRepositoryOutPort.java
|           |   `-- TransferRepositoryOutPort.java
|           `-- external
|               |-- exchangerate
|               |   |-- ExchangeRateOutPort.java
|               |   `-- dto
|               |       `-- ExchangeRateResponseDto.java
|               `-- other
|-- qrk-transfer-in
|   |-- pom.xml
|   `-- src/main/java/pe/qrk/transfer/in
|       |-- handler
|       |   |-- BusinessExceptionMapper.java
|       |   |-- DataValidationExceptionMapper.java
|       |   `-- dto
|       |       `-- ErrorDto.java
|       `-- web
|           |-- cce
|           `-- own
|               |-- controller
|               |   `-- TransferOwnController.java
|               |-- dto
|               |   `-- TransferOwnRequestDto.java
|               `-- mapper
|                   `-- TransferOwnWebMapper.java
|`-- qrk-transfer-out
|    |-- pom.xml
|    `-- src/main/java/pe/qrk/transfer/out
|        |-- data
|        |   |-- entity
|        |   |   |-- AccountEntity.java
|        |   |   |-- TransferEntity.java
|        |   |   `-- audit
|        |   |       `-- AuditEntity.java
|        |   |-- mapper
|        |   |   |-- AccountOutMapper.java
|        |   |   `-- TransferOutMapper.java
|        |   |-- panache
|        |   |   |-- AccountRepository.java
|        |   |   |-- TransferRepository.java
|        |   |   `-- dto
|        |   |       `-- TransferItemViewDto.java
|        |   `-- repository
|        |       |-- AccountDataRepository.java
|        |       `-- TransferDataRepository.java
|        `-- external
|            |-- exchangerate
|            |   |-- ExchangeRateExternalClient.java
|            |   `-- ExchangeRateRestClient.java
|            `-- other
|-- README.md
`-- pom.xml
```
