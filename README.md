# Sistema de Gestión de Clientes

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![License](https://img.shields.io/badge/License-Apache%202.0-blue. svg)

Microservicio backend para gestión de clientes con cálculo de métricas estadísticas y proyecciones demográficas.

## 📋 Tabla de Contenidos

- [Características](#características)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Configuración](#instalación-y-configuración)
- [Ejecución](#ejecución)
- [Documentación de la API](#documentación-de-la-api)
- [Testing](#testing)
- [Despliegue](#despliegue)
- [Arquitectura](#arquitectura)
- [Seguridad](#seguridad)
- [Monitoreo](#monitoreo)

## ✨ Características

- ✅ **CRUD de Clientes**: Registro y consulta de clientes con validaciones
- ✅ **Métricas Estadísticas**:  Cálculo de promedio de edad y desviación estándar
- ✅ **Proyecciones**:  Cálculo de esperanza de vida y fechas estimadas
- ✅ **Autenticación JWT**: Seguridad basada en tokens
- ✅ **Documentación Swagger**: API completamente documentada
- ✅ **Monitoreo**:  Actuator + Prometheus para métricas
- ✅ **Testing**: Cobertura de tests unitarios e integración
- ✅ **Migraciones**: Flyway para versionado de base de datos
- ✅ **Dockerizado**: Listo para despliegue en la nube

## 🛠 Tecnologías

- **Backend**: Java 17, Spring Boot 3.2.0
- **Seguridad**: Spring Security + JWT
- **Base de Datos**: MySQL 8.0
- **ORM**: Spring Data JPA + Hibernate
- **Migraciones**: Flyway
- **Documentación**: Springdoc OpenAPI (Swagger)
- **Testing**: JUnit 5, Mockito, Spring Test
- **Monitoreo**:  Spring Actuator, Micrometer, Prometheus
- **Build**: Maven 3.9
- **Containerización**: Docker, Docker Compose

## 📦 Requisitos Previos

- **JDK 17** o superior
- **Maven 3.6+**
- **MySQL 8.0** (o usar Docker Compose)
- **Docker** (opcional, para containerización)
- **Git**

## 🚀 Instalación y Configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/cliente-management-system.git
cd cliente-management-system
```

### 2. Configurar Base de Datos

#### Opción A: MySQL Local

Crear base de datos: 

```sql
CREATE DATABASE clientes_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Editar `src/main/resources/application-dev.yml`:

```yaml
spring:
  datasource:
    url:  jdbc:mysql://localhost:3306/clientes_db? createDatabaseIfNotExist=true
    username: root
    password:  tu_password
```

#### Opción B:  Usar Docker Compose

```bash
docker-compose up -d mysql
```

### 3. Compilar el Proyecto

```bash
mvn clean install
```

## ▶️ Ejecución

### Ejecución Local

```bash
mvn spring-boot:run -Dspring-boot.run. profiles=dev
```

La aplicación estará disponible en:  `http://localhost:8080`

### Ejecución con Docker Compose

```bash
# Levantar todos los servicios
docker-compose up -d

# Ver logs
docker-compose logs -f app

# Detener servicios
docker-compose down
```

### Ejecución del JAR

```bash
java -jar target/cliente-management-system-1.0.0.jar --spring.profiles.active=prod
```

## 📚 Documentación de la API

### Swagger UI

Acceder a la documentación interactiva:

```
http://localhost:8080/swagger-ui. html
```

### OpenAPI JSON

```
http://localhost:8080/v3/api-docs
```

### Endpoints Principales

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|---------------|
| POST | `/api/v1/auth/login` | Obtener token JWT | No |
| POST | `/api/v1/clientes` | Crear nuevo cliente | Sí |
| GET | `/api/v1/clientes` | Listar todos los clientes | Sí |
| GET | `/api/v1/clientes/{id}` | Obtener cliente por ID | Sí |
| GET | `/api/v1/clientes/metricas` | Obtener métricas estadísticas | Sí |

### Credenciales de Prueba

```
Usuario: admin
Contraseña:  admin123
```

### Ejemplo de Uso

#### 1. Obtener Token JWT

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

Respuesta:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.. .",
  "type": "Bearer",
  "username": "admin"
}
```

#### 2. Crear Cliente

```bash
curl -X POST http://localhost:8080/api/v1/clientes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <tu-token>" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "fechaNacimiento": "1990-05-15"
  }'
```

Respuesta (201 Created):
```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Pérez",
  "edad":  34,
  "fechaNacimiento": "1990-05-15",
  "fechaEstimadaFallecimiento": "2065-05-15"
}
```

#### 3. Listar Clientes

```bash
curl -X GET http://localhost:8080/api/v1/clientes \
  -H "Authorization:  Bearer <tu-token>"
```

#### 4. Obtener Métricas

```bash
curl -X GET http://localhost:8080/api/v1/clientes/metricas \
  -H "Authorization: Bearer <tu-token>"
```

Respuesta:
```json
{
  "promedioEdad": 38.5,
  "desviacionEstandar":  12.3,
  "totalClientes": 150
}
```

### Códigos de Estado HTTP

| Código | Descripción | Ejemplo |
|--------|-------------|---------|
| 200 | OK | Consulta exitosa |
| 201 | Created | Cliente creado |
| 400 | Bad Request | Datos de entrada inválidos |
| 401 | Unauthorized | Token inválido o ausente |
| 404 | Not Found | Cliente no encontrado |
| 422 | Unprocessable Entity | Error de validación de negocio |
| 500 | Internal Server Error | Error interno del servidor |

## 🧪 Testing

### Ejecutar Todos los Tests

```bash
mvn test
```

### Ejecutar Tests con Cobertura

```bash
mvn clean verify
```

### Tests Incluidos

- ✅ Tests Unitarios de Servicios
- ✅ Tests Unitarios de Controladores
- ✅ Tests de Integración
- ✅ Tests de Validación
- ✅ Tests de Seguridad

### Estructura de Tests

```
src/test/java/
├── controller/
│   └── ClienteControllerTest.java
├── service/
│   └── ClienteServiceTest.java
└── integration/
    └── ClienteIntegrationTest.java
```

## 🌐 Despliegue

### Despliegue en AWS (Elastic Beanstalk)

1. **Crear archivo `.ebextensions/application.config`:**

```yaml
option_settings:
  aws:elasticbeanstalk: application:environment:
    SPRING_PROFILE: prod
    DATABASE_URL: jdbc:mysql://tu-rds-endpoint:3306/clientes_db
    DATABASE_USERNAME: admin
    DATABASE_PASSWORD: tu-password-seguro
    JWT_SECRET: tu-secret-key-super-segura
```

2. **Crear archivo ZIP:**

```bash
mvn clean package
zip -r application.zip target/*. jar . ebextensions/
```

3. **Desplegar:**

```bash
eb init -p java-17 cliente-management-system
eb create cliente-management-env
eb deploy
```

### Despliegue en Google Cloud Platform (Cloud Run)

1. **Build y Push de imagen:**

```bash
gcloud builds submit --tag gcr. io/tu-proyecto/cliente-management-system
```

2. **Deploy:**

```bash
gcloud run deploy cliente-management-system \
  --image gcr. io/tu-proyecto/cliente-management-system \
  --platform managed \
  --region us-central1 \
  --allow-unauthenticated \
  --set-env-vars="SPRING_PROFILE=prod,DATABASE_URL=jdbc:mysql://.. .,JWT_SECRET=..."
```

### Despliegue en Azure (App Service)

1. **Login:**

```bash
az login
```

2. **Crear recursos:**

```bash
az group create --name cliente-rg --location eastus
az appservice plan create --name cliente-plan --resource-group cliente-rg --sku B1 --is-linux
az webapp create --resource-group cliente-rg --plan cliente-plan --name cliente-management-app --runtime "JAVA: 17-java17"
```

3. **Configurar variables:**

```bash
az webapp config appsettings set --resource-group cliente-rg --name cliente-management-app --settings \
  SPRING_PROFILE=prod \
  DATABASE_URL="jdbc:mysql://..." \
  JWT_SECRET="tu-secret"
```

4. **Deploy:**

```bash
mvn clean package
az webapp deploy --resource-group cliente-rg --name cliente-management-app --src-path target/cliente-management-system-1.0.0.jar
```

### Variables de Entorno Requeridas (Producción)

| Variable | Descripción | Ejemplo |
|----------|-------------|---------|
| `SPRING_PROFILE` | Perfil de Spring | `prod` |
| `DATABASE_URL` | URL de conexión a MySQL | `jdbc:mysql://host:3306/db` |
| `DATABASE_USERNAME` | Usuario de BD | `admin` |
| `DATABASE_PASSWORD` | Contraseña de BD | `password` |
| `JWT_SECRET` | Clave secreta para JWT | `base64-encoded-secret` |
| `JWT_EXPIRATION` | Tiempo de expiración JWT (ms) | `86400000` (24h) |

## 🏗 Arquitectura

### Arquitectura en Capas

```
┌─────────────────────────────────────┐
│         Presentation Layer          │
│    (Controllers + DTOs + Swagger)   │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│         Business Layer              │
│    (Services + Business Logic)      │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│         Persistence Layer           │
│    (Repositories + Entities + JPA)  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│            Database                 │
│           (MySQL 8.0)               │
└─────────────────────────────────────┘
```

### Componentes Transversales

- **Security**: JWT Authentication Filter + Spring Security
- **Exception Handling**: Global Exception Handler
- **Validation**: Bean Validation (JSR-380)
- **Monitoring**: Actuator + Prometheus
- **Documentation**: Swagger/OpenAPI

### Patrones de Diseño Implementados

- ✅ **Repository Pattern**: Abstracción de acceso a datos
- ✅ **DTO Pattern**: Separación de modelos de dominio y transferencia
- ✅ **Builder Pattern**: Construcción de objetos complejos
- ✅ **Dependency Injection**: Inversión de control con Spring
- ✅ **Strategy Pattern**: Múltiples proveedores de autenticación
- ✅ **Factory Pattern**: Creación de respuestas de error

## 🔒 Seguridad

### Implementaciones de Seguridad

1. **Autenticación JWT**
   - Tokens con expiración configurada
   - Firma HMAC-SHA256
   - Validación en cada request

2. **Autorización**
   - Endpoints públicos:  `/api/v1/auth/**`, `/swagger-ui/**`, `/actuator/health`
   - Endpoints protegidos:  Requieren token JWT válido

3. **Validación de Entrada**
   - Validación con Bean Validation
   - Sanitización de datos
   - Prevención de SQL Injection (JPA/Hibernate)

4. **Headers de Seguridad**
   - CORS configurado
   - CSRF deshabilitado (API stateless)
   - Content Security Policy

5. **Secrets Management**
   - Secrets en variables de entorno
   - No hardcoded en código
   - Rotación de secrets recomendada

### Mejores Prácticas Implementadas

- ✅ Contraseñas hasheadas con BCrypt
- ✅ Tokens con tiempo de expiración
- ✅ HTTPS en producción (configuración cloud)
- ✅ Principio de mínimo privilegio
- ✅ Logging de intentos de autenticación
- ✅ Rate limiting (recomendado:  configurar en API Gateway)

## 📊 Monitoreo

### Endpoints de Actuator

| Endpoint | Descripción |
|----------|-------------|
| `/actuator/health` | Estado de salud de la aplicación |
| `/actuator/info` | Información de la aplicación |
| `/actuator/metrics` | Métricas de la aplicación |
| `/actuator/prometheus` | Métricas en formato Prometheus |

### Métricas Disponibles

- HTTP requests (count, duration)
- JVM memory usage
- Database connection pool
- Custom business metrics

### Integración con Prometheus + Grafana

```yaml
# prometheus.yml
scrape_configs:
  - job_name: 'cliente-management'
    metrics_path: '/actuator/prometheus'
    static_configs: 
      - targets: ['localhost:8080']
```

### Logging

- **Formato**:  Logback con patrón personalizado
- **Niveles**:
  - DEV: DEBUG
  - PROD: INFO
- **Destinos**: Console + File (configurable)

### Health Checks

```bash
# Verificar salud
curl http://localhost:8080/actuator/health

# Respuesta
{
  "status": "UP",
  "components": {
    "db": {"status": "UP"},
    "diskSpace": {"status": "UP"},
    "ping": {"status": "UP"}
  }
}
```

## 📝 Colección de Postman

Se incluye una colección completa de Postman con: 

- ✅ Todos los endpoints documentados
- ✅ Variables de entorno preconfiguradas
- ✅ Casos exitosos (HTTP 200/201)
- ✅ Casos de error (HTTP 400/401/422/500)
- ✅ Scripts de automatización de token JWT

**Importar colección**:  `postman/Cliente-Management-API.postman_collection.json`

## 🔄 Event-Driven Architecture con Kafka

### Arquitectura de Eventos

El sistema implementa una arquitectura event-driven usando Apache Kafka para manejar procesos asincrónicos:

```
┌─────────────┐         ┌─────────────┐         ┌─────────────────┐
│   Cliente   │────────▶│   Service   │────────▶│  Kafka Producer │
│ Controller  │         │             │         │  (EventPublisher)│
└─────────────┘         └─────────────┘         └────────┬────────┘
                                                          │
                                                          ▼
                                                  ┌───────────────┐
                                                  │  Kafka Broker │
                                                  │   Topics:      │
                                                  │ - cliente.    │
                                                  │   creado      │
                                                  │ - cliente.    │
                                                  │   actualizado │
                                                  │ - cliente.dlq │
                                                  └───────┬───────┘
                                                          │
                                                          ▼
                                                  ┌───────────────┐
                                                  │ Kafka Consumer│
                                                  │  (Listeners)  │
                                                  └───────┬───────┘
                                                          │
                        ┌─────────────────────────────────┼─────────────┐
                        ▼                                 ▼             ▼
                ┌──────────────┐              ┌──────────────┐  ┌──────────┐
                │ Email Service│              │ Audit Service│  │   CRM    │
                │  (Async)     │              │   (Async)    │  │ Sync     │
                └──────────────┘              └──────────────┘  └──────────┘
```

### Tópicos de Kafka

| Tópico | Descripción | Particiones | Retención |
|--------|-------------|-------------|-----------|
| `cliente.creado` | Eventos de clientes creados | 3 | 7 días |
| `cliente.actualizado` | Eventos de clientes actualizados | 3 | 7 días |
| `cliente.dlq` | Dead Letter Queue para errores | 1 | 30 días |

### Procesos Asincrónicos Implementados

1. **Email de Bienvenida**:  Envío automático al crear cliente
2. **Auditoría**: Registro de todas las operaciones
3. **Sincronización CRM**: Integración con sistemas externos
4. **Notificaciones**: Alertas de cambios importantes

### Configuración de Kafka

#### Variables de Entorno

| Variable | Descripción | Valor por Defecto |
|----------|-------------|-------------------|
| `KAFKA_BOOTSTRAP_SERVERS` | Servidores de Kafka | `localhost:9092` |
| `KAFKA_CONSUMER_GROUP` | Grupo de consumidores | `cliente-management-group` |

#### Ejecución Local con Docker

```bash
# Levantar todos los servicios incluyendo Kafka
docker-compose up -d

# Ver logs de Kafka
docker-compose logs -f kafka

# Ver logs del consumidor
docker-compose logs -f app | grep "Consumiendo evento"
```

#### Kafka UI

Acceder a la interfaz web de Kafka en:  `http://localhost:8090`

Aquí puedes:
- Ver tópicos y sus mensajes
- Monitorear consumidores
- Verificar offsets
- Analizar mensajes en DLQ

### Monitoreo de Eventos

#### Ver eventos publicados

```bash
# Conectar al contenedor de Kafka
docker exec -it clientes-kafka bash

# Consumir eventos del tópico cliente.creado
kafka-console-consumer --bootstrap-server localhost:9092 \
  --topic cliente.creado \
  --from-beginning

# Consumir eventos del tópico cliente.actualizado
kafka-console-consumer --bootstrap-server localhost: 9092 \
  --topic cliente.actualizado \
  --from-beginning
```

#### Ver Dead Letter Queue

```bash
kafka-console-consumer --bootstrap-server localhost:9092 \
  --topic cliente.dlq \
  --from-beginning
```

### Ejemplo de Evento

Cuando se crea un cliente, se publica este evento:

```json
{
  "eventId": "550e8400-e29b-41d4-a716-446655440000",
  "timestamp": "2024-01-15 10:30:45",
  "clienteId":  1,
  "nombre":  "Juan",
  "apellido": "Pérez",
  "edad": 34,
  "fechaNacimiento": "1990-05-15",
  "eventType": "CLIENTE_CREADO"
}
```

### Manejo de Errores

- **Reintentos**: 3 intentos automáticos
- **Idempotencia**: Habilitada para evitar duplicados
- **Dead Letter Queue**: Mensajes fallidos van a `cliente.dlq`
- **Ack Mode**: Manual para control preciso

### Testing

```bash
# Ejecutar tests de integración con Kafka embebido
mvn test -Dtest=KafkaIntegrationTest
```

### Producción

#### AWS MSK (Managed Streaming for Kafka)

```bash
# Configurar bootstrap servers de MSK
export KAFKA_BOOTSTRAP_SERVERS=b-1.msk-cluster.kafka.us-east-1.amazonaws.com:9092
```

#### Confluent Cloud

```bash
export KAFKA_BOOTSTRAP_SERVERS=pkc-xxxxx.us-east-1.aws.confluent.cloud:9092
export KAFKA_SASL_JAAS_CONFIG='org.apache.kafka.common. security.plain.PlainLoginModule required username="API_KEY" password="API_SECRET";'
```

### Métricas de Kafka

Disponibles en Actuator:

- `/actuator/metrics/kafka. consumer.fetch. manager. records. consumed. total`
- `/actuator/metrics/kafka.producer.record.send.total`
- `/actuator/metrics/kafka.consumer.coordinator.commit.latency.avg`

### Troubleshooting

#### Kafka no conecta

```bash
# Verificar estado de Kafka
docker-compose ps kafka

# Ver logs
docker-compose logs kafka

# Reiniciar Kafka
docker-compose restart kafka
```

#### Eventos no se consumen

```bash
# Verificar consumer group
kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group cliente-management-group

# Reset offsets (CUIDADO en producción)
kafka-consumer-groups --bootstrap-server localhost:9092 --group cliente-management-group --reset-offsets --to-earliest --execute --topic cliente.creado
```

#### DLQ llena de mensajes

```bash
# Ver mensajes en DLQ
docker exec -it clientes-kafka kafka-console-consumer \
  --bootstrap-server localhost: 9092 \
  --topic cliente.dlq \
  --from-beginning
```

---

## 📊 Características Adicionales

- ✅ **Event Sourcing Ready**: Preparado para implementar event sourcing completo
- ✅ **SAGA Pattern**: Base para orquestación de transacciones distribuidas
- ✅ **CQRS Compatible**: Separación de comandos y consultas vía eventos
- ✅ **Escalabilidad Horizontal**: Múltiples consumidores en paralelo
- ✅ **Resiliencia**: Reintentos automáticos y DLQ para recuperación

## 🤝 Contribuciones

1. Fork el proyecto
2. Crear feature branch (`git checkout -b feature/NuevaCaracteristica`)
3. Commit cambios (`git commit -m 'Agregar nueva característica'`)
4. Push al branch (`git push origin feature/NuevaCaracteristica`)
5. Abrir Pull Request

## 👥 Autor

**Sistema de Gestión de Clientes**
Desarrollado para prueba técnica - Backend Java Developer

---

⭐ Si este proyecto te fue útil, considera darle una estrella en GitHub! 