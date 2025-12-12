# Sistema de Gestión de Clientes

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Kafka](https://img.shields.io/badge/Kafka-Event--Driven-black)
![Azure](https://img.shields.io/badge/Azure-Ready-0078D4)
![License](https://img.shields.io/badge/License-Apache%202.0-blue. svg)

Microservicio backend para gestión de clientes con cálculo de métricas estadísticas, proyecciones demográficas y arquitectura event-driven con Kafka.

## 📋 Tabla de Contenidos

- [Características](#características)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación y Configuración](#instalación-y-configuración)
- [Ejecución Local](#ejecución-local)
- [🚀 Despliegue Rápido en Azure (Demo)](#-despliegue-rápido-en-azure-demo)
- [Documentación de la API](#documentación-de-la-api)
- [Event-Driven con Kafka](#event-driven-con-kafka)
- [Testing](#testing)
- [Arquitectura](#arquitectura)

## ✨ Características

- ✅ **CRUD de Clientes**:  Registro y consulta de clientes con validaciones
- ✅ **Métricas Estadísticas**:  Cálculo de promedio de edad y desviación estándar
- ✅ **Proyecciones**:  Cálculo de esperanza de vida y fechas estimadas
- ✅ **Event-Driven Architecture**: Kafka para procesos asincrónicos
- ✅ **Autenticación JWT**:  Seguridad basada en tokens
- ✅ **Documentación Swagger**: API completamente documentada
- ✅ **Monitoreo**: Actuator + Prometheus para métricas
- ✅ **Testing**:  Cobertura de tests unitarios e integración
- ✅ **Migraciones**: Flyway para versionado de base de datos
- ✅ **Dockerizado**: Listo para despliegue en la nube

## 🛠 Tecnologías

- **Backend**: Java 17, Spring Boot 3.2.0
- **Seguridad**: Spring Security + JWT
- **Base de Datos**: MySQL 8.0
- **Mensajería**: Apache Kafka + Zookeeper
- **ORM**: Spring Data JPA + Hibernate
- **Migraciones**: Flyway
- **Documentación**: Springdoc OpenAPI (Swagger)
- **Testing**: JUnit 5, Mockito, Spring Test
- **Monitoreo**:  Spring Actuator, Micrometer, Prometheus
- **Build**:  Maven 3.9
- **Containerización**: Docker, Docker Compose
- **Cloud**: Azure Ready (VM, AKS, Container Instances)

## 📦 Requisitos Previos

- **JDK 17** o superior
- **Maven 3.6+**
- **Docker** y **Docker Compose**
- **Git**

Para despliegue en Azure:
- **Azure CLI** instalado y configurado
- **Cuenta de Azure** (Free Tier disponible)

---

## 🚀 Despliegue Rápido en Azure (Demo)

### 💡 Opción Ideal para Demos y Pruebas Técnicas

Esta opción te permite desplegar toda la aplicación en Azure en **menos de 5 minutos** con un costo de **~$1-3 USD** para 2-3 días de prueba.

#### ✨ Características

- ⚡ **Deploy en 5 minutos**
- 💰 **~$1/día** (~$3 USD para demo completa)
- 🌐 **URL pública** accesible desde internet
- 🐳 **Docker Compose** completo (MySQL + Kafka + App)
- 🎨 **Kafka UI** incluido para visualización
- 🗑️ **Fácil de eliminar** sin costo adicional

#### 📊 Arquitectura de Demo

```
Internet → Azure VM (Standard_B2s)
              ├── Docker:  Spring Boot App (puerto 8080)
              ├── Docker: MySQL 8.0 (puerto 3306)
              ├── Docker: Kafka + Zookeeper (puerto 9092)
              └── Docker:  Kafka UI (puerto 8090)
```

---

### 🎯 Paso 1: Preparar Scripts de Deploy

#### 1. 1 Crear archivo `deploy-azure-demo.sh`

```bash name=deploy-azure-demo.sh
#!/bin/bash

# ============================================
# Script de Deploy Rápido en Azure para Demo
# ============================================

# Colores para output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
RED='\033[0;31m'
NC='\033[0m'

echo -e "${BLUE}"
echo "╔════════════════════════════════════════════════════╗"
echo "║   🚀 Deploy Azure - Sistema Gestión Clientes      ║"
echo "║   📦 Demo Técnica - Setup Automático              ║"
echo "╚════════════════════════════════════════════════════╝"
echo -e "${NC}"

# Variables de configuración
RESOURCE_GROUP="cliente-management-demo-rg"
VM_NAME="cliente-demo-vm"
LOCATION="eastus"
VM_SIZE="Standard_B2s"
ADMIN_USER="azureuser"

# Verificar que Azure CLI está instalado
if ! command -v az &> /dev/null; then
    echo -e "${RED}❌ Azure CLI no está instalado${NC}"
    echo -e "${YELLOW}Instalar desde:  https://docs.microsoft.com/cli/azure/install-azure-cli${NC}"
    exit 1
fi

# Verificar login en Azure
echo -e "${YELLOW}🔐 Verificando login en Azure...${NC}"
az account show &> /dev/null
if [ $? -ne 0 ]; then
    echo -e "${YELLOW}⚠️  No estás logueado en Azure.  Ejecutando 'az login'...${NC}"
    az login
fi

SUBSCRIPTION_ID=$(az account show --query id --output tsv)
echo -e "${GREEN}✅ Conectado a Azure${NC}"
echo -e "${BLUE}   Subscription ID: ${SUBSCRIPTION_ID}${NC}"

# 1. Crear Resource Group
echo -e "\n${YELLOW}📦 Paso 1/6: Creando Resource Group... ${NC}"
az group create \
  --name $RESOURCE_GROUP \
  --location $LOCATION \
  --output table

# 2. Crear VM con Ubuntu
echo -e "\n${YELLOW}🖥️  Paso 2/6: Creando Virtual Machine (esto toma 2-3 min)...${NC}"
az vm create \
  --resource-group $RESOURCE_GROUP \
  --name $VM_NAME \
  --image Ubuntu2204 \
  --size $VM_SIZE \
  --admin-username $ADMIN_USER \
  --generate-ssh-keys \
  --public-ip-sku Standard \
  --output table

# 3. Abrir puertos necesarios
echo -e "\n${YELLOW}🔓 Paso 3/6: Configurando puertos de red...${NC}"
echo -e "   - Puerto 8080 (API Spring Boot)"
az vm open-port --resource-group $RESOURCE_GROUP --name $VM_NAME --port 8080 --priority 1001 --output none
echo -e "   - Puerto 8090 (Kafka UI)"
az vm open-port --resource-group $RESOURCE_GROUP --name $VM_NAME --port 8090 --priority 1002 --output none

# 4. Obtener IP pública
echo -e "\n${YELLOW}🌐 Paso 4/6: Obteniendo IP pública...${NC}"
PUBLIC_IP=$(az vm show \
  --resource-group $RESOURCE_GROUP \
  --name $VM_NAME \
  --show-details \
  --query publicIps \
  --output tsv)

echo -e "${GREEN}✅ IP Pública asignada: ${PUBLIC_IP}${NC}"

# 5. Instalar Docker y desplegar aplicación
echo -e "\n${YELLOW}🐳 Paso 5/6: Instalando Docker y desplegando aplicación...${NC}"

# Crear script de instalación remoto
cat > /tmp/setup-vm.sh << 'EOFSCRIPT'
#!/bin/bash
set -e

echo "📦 Actualizando sistema..."
sudo apt-get update -qq

echo "🐳 Instalando Docker..."
sudo apt-get install -y docker.io docker-compose git curl jq > /dev/null 2>&1

echo "🔧 Configurando Docker..."
sudo systemctl start docker
sudo systemctl enable docker
sudo usermod -aG docker $USER

echo "📥 Clonando repositorio..."
cd /home/azureuser
git clone https://github.com/jmarcosm/cliente-management-system.git 2>/dev/null || echo "Repo ya existe"
cd cliente-management-system

echo "🚀 Iniciando servicios con Docker Compose..."
sudo docker-compose up -d

echo "⏳ Esperando que los servicios inicien (60 segundos)..."
sleep 60

echo "✅ Verificando estado de contenedores..."
sudo docker-compose ps

echo "🏥 Verificando salud de la aplicación..."
curl -f http://localhost:8080/actuator/health || echo "Aplicación aún iniciando..."

echo "✅ Setup completado!"
EOFSCRIPT

# Copiar y ejecutar script en VM
az vm run-command invoke \
  --resource-group $RESOURCE_GROUP \
  --name $VM_NAME \
  --command-id RunShellScript \
  --scripts @/tmp/setup-vm.sh \
  --output none

rm /tmp/setup-vm.sh

# 6. Verificar deployment
echo -e "\n${YELLOW}🏥 Paso 6/6: Verificando deployment...${NC}"
echo -e "${BLUE}   Esperando 30 segundos para que los servicios estén listos...${NC}"
sleep 30

# Intentar verificar salud
HEALTH_CHECK=$(curl -s -o /dev/null -w "%{http_code}" http://$PUBLIC_IP:8080/actuator/health)
if [ "$HEALTH_CHECK" == "200" ]; then
    echo -e "${GREEN}✅ Aplicación respondiendo correctamente! ${NC}"
else
    echo -e "${YELLOW}⚠️  Aplicación aún iniciando (código:  $HEALTH_CHECK)${NC}"
    echo -e "${YELLOW}   Espera 1-2 minutos más y verifica manualmente${NC}"
fi

# Resumen final
echo -e "\n${GREEN}"
echo "╔════════════════════════════════════════════════════════════════╗"
echo "║                  ✅ DEPLOY COMPLETADO                          ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo -e "${NC}"

echo -e "${BLUE}📍 Información de Acceso:${NC}"
echo -e "${GREEN}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
echo -e "${YELLOW}🌐 IP Pública: ${NC}          $PUBLIC_IP"
echo -e ""
echo -e "${YELLOW}🔗 URLs de Acceso:${NC}"
echo -e "   📖 Swagger UI:        ${BLUE}http://$PUBLIC_IP:8080/swagger-ui. html${NC}"
echo -e "   🏥 Health Check:     ${BLUE}http://$PUBLIC_IP:8080/actuator/health${NC}"
echo -e "   📊 Métricas:         ${BLUE}http://$PUBLIC_IP:8080/actuator/metrics${NC}"
echo -e "   🎛️  Kafka UI:         ${BLUE}http://$PUBLIC_IP:8090${NC}"
echo -e ""
echo -e "${YELLOW}🔐 Credenciales de API:${NC}"
echo -e "   Usuario:              ${GREEN}admin${NC}"
echo -e "   Contraseña:          ${GREEN}admin123${NC}"
echo -e "   Endpoint Login:      ${BLUE}POST http://$PUBLIC_IP:8080/api/v1/auth/login${NC}"
echo -e "${GREEN}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"

echo -e "\n${BLUE}📝 Próximos Pasos:${NC}"
echo -e "   1. Abre Swagger UI en tu navegador"
echo -e "   2. Usa el endpoint ${GREEN}/api/v1/auth/login${NC} para obtener token JWT"
echo -e "   3. Copia el token y haz clic en ${GREEN}'Authorize'${NC} en Swagger"
echo -e "   4. Prueba crear clientes y ver eventos en Kafka UI"

echo -e "\n${BLUE}🔧 Comandos Útiles:${NC}"
echo -e "   Ver logs:             ${GREEN}az vm run-command invoke -g $RESOURCE_GROUP -n $VM_NAME --command-id RunShellScript --scripts 'cd cliente-management-system && sudo docker-compose logs'${NC}"
echo -e "   SSH a la VM:         ${GREEN}ssh $ADMIN_USER@$PUBLIC_IP${NC}"
echo -e "   Eliminar todo:       ${GREEN}az group delete -n $RESOURCE_GROUP --yes --no-wait${NC}"

echo -e "\n${YELLOW}💰 Costo Estimado:${NC} ~$1 USD/día (~$3 para 3 días de demo)"
echo -e "${YELLOW}🗑️  Recuerda eliminar: ${NC} Ejecuta el script ${GREEN}cleanup-azure-demo.sh${NC} después de tu demo"

echo -e "\n${GREEN}🎉 ¡Todo listo para tu entrevista técnica!${NC}\n"

# Guardar información en archivo
cat > azure-demo-info.txt << EOF
===========================================
INFORMACIÓN DE DESPLIEGUE AZURE - DEMO
===========================================

Resource Group:     $RESOURCE_GROUP
VM Name:          $VM_NAME
IP Pública:       $PUBLIC_IP
Región:           $LOCATION
Tamaño VM:        $VM_SIZE

URLs de Acceso:
- Swagger UI:      http://$PUBLIC_IP:8080/swagger-ui.html
- API Health:     http://$PUBLIC_IP:8080/actuator/health
- Kafka UI:       http://$PUBLIC_IP:8090

Credenciales: 
- Usuario:        admin
- Contraseña:      admin123

Fecha Deploy:      $(date)
Subscription:     $SUBSCRIPTION_ID

Para eliminar: 
az group delete --name $RESOURCE_GROUP --yes --no-wait
===========================================
EOF

echo -e "${GREEN}📄 Información guardada en: ${BLUE}azure-demo-info. txt${NC}\n"
```

#### 1.2 Crear archivo `cleanup-azure-demo.sh`

```bash name=cleanup-azure-demo.sh
#!/bin/bash

# ============================================
# Script para Eliminar Recursos de Azure Demo
# ============================================

# Colores
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

RESOURCE_GROUP="cliente-management-demo-rg"

echo -e "${YELLOW}"
echo "╔════════════════════════════════════════════════════╗"
echo "║   🗑️  Limpieza de Recursos Azure Demo             ║"
echo "╚════════════════════════════════════════════════════╝"
echo -e "${NC}"

# Verificar si existe el resource group
echo -e "${YELLOW}🔍 Verificando recursos... ${NC}"
RG_EXISTS=$(az group exists --name $RESOURCE_GROUP)

if [ "$RG_EXISTS" == "false" ]; then
    echo -e "${GREEN}✅ No hay recursos que eliminar${NC}"
    exit 0
fi

# Mostrar recursos a eliminar
echo -e "\n${YELLOW}📋 Recursos que se eliminarán:${NC}"
az resource list --resource-group $RESOURCE_GROUP --output table

# Confirmar eliminación
echo -e "\n${RED}⚠️  ADVERTENCIA: Esta acción eliminará TODOS los recursos${NC}"
read -p "$(echo -e ${YELLOW}¿Continuar? [y/N]: ${NC})" -n 1 -r
echo

if [[ !  $REPLY =~ ^[Yy]$ ]]; then
    echo -e "${BLUE}❌ Operación cancelada${NC}"
    exit 0
fi

# Eliminar resource group
echo -e "\n${YELLOW}🗑️  Eliminando recursos de Azure...${NC}"
az group delete \
  --name $RESOURCE_GROUP \
  --yes \
  --no-wait

echo -e "\n${GREEN}✅ Eliminación iniciada en segundo plano${NC}"
echo -e "${BLUE}📝 La eliminación puede tomar 2-5 minutos${NC}"
echo -e "${BLUE}💰 Ya no se generarán más cargos${NC}"

# Verificar eliminación
echo -e "\n${YELLOW}🔍 Para verificar el estado de eliminación:${NC}"
echo -e "${GREEN}   az group show --name $RESOURCE_GROUP${NC}"
echo -e "${YELLOW}   (Debe mostrar error 'ResourceGroupNotFound' cuando esté eliminado)${NC}\n"

# Limpiar archivo de información
if [ -f "azure-demo-info.txt" ]; then
    rm azure-demo-info.txt
    echo -e "${GREEN}✅ Archivo de información eliminado${NC}\n"
fi

echo -e "${GREEN}🎉 Limpieza completada!${NC}\n"
```

---

### 🎯 Paso 2: Ejecutar Deploy

#### 2.1 Instalar Azure CLI (si no lo tienes)

**Linux/WSL:**
```bash
curl -sL https://aka.ms/InstallAzureCLIDeb | sudo bash
```

**macOS:**
```bash
brew install azure-cli
```

**Windows:**
```powershell
# Descargar desde:  https://aka.ms/installazurecliwindows
# O usar Chocolatey:
choco install azure-cli
```

#### 2.2 Login en Azure

```bash
az login
```

#### 2.3 Dar permisos y ejecutar script

```bash
# Dar permisos de ejecución
chmod +x deploy-azure-demo.sh
chmod +x cleanup-azure-demo. sh

# Ejecutar deploy
./deploy-azure-demo. sh
```

#### 2.4 Esperar 5-7 minutos

El script automáticamente:
1. ✅ Crea Resource Group
2. ✅ Crea VM Ubuntu
3. ✅ Configura puertos
4. ✅ Instala Docker
5. ✅ Clona tu repositorio
6. ✅ Ejecuta `docker-compose up -d`
7. ✅ Verifica que todo esté funcionando

---

### 🌐 Paso 3: Acceder a la Aplicación

Una vez completado el deploy, verás algo como esto:

```
╔════════════════════════════════════════════════════════════════╗
║                  ✅ DEPLOY COMPLETADO                          ║
╚════════════════════════════════════════════════════════════════╝

📍 IP Pública:          20.120.45.123

🔗 URLs de Acceso:
   📖 Swagger UI:       http://20.120.45.123:8080/swagger-ui.html
   🏥 Health Check:     http://20.120.45.123:8080/actuator/health
   📊 Métricas:         http://20.120.45.123:8080/actuator/metrics
   🎛️  Kafka UI:         http://20.120.45.123:8090

🔐 Credenciales de API:
   Usuario:             admin
   Contraseña:          admin123
```

#### 3.1 Probar la API

**1. Obtener Token JWT:**

```bash
curl -X POST http://<TU-IP>:8080/api/v1/auth/login \
  -H "Content-Type:  application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

**2. Crear un Cliente:**

```bash
curl -X POST http://<TU-IP>:8080/api/v1/clientes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TU-TOKEN>" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "fechaNacimiento": "1990-05-15"
  }'
```

**3. Ver Eventos en Kafka UI:**

Abre en tu navegador:  `http://<TU-IP>:8090`

- Ve a "Topics"
- Selecciona `cliente. creado`
- Verás el evento JSON publicado

---

### 🔧 Comandos Útiles para Administración

#### Ver logs de la aplicación

```bash
# Opción 1: Desde Azure CLI
az vm run-command invoke \
  --resource-group cliente-management-demo-rg \
  --name cliente-demo-vm \
  --command-id RunShellScript \
  --scripts "cd /home/azureuser/cliente-management-system && sudo docker-compose logs --tail=100"

# Opción 2: SSH a la VM
ssh azureuser@<TU-IP>
cd cliente-management-system
sudo docker-compose logs -f app
```

#### Ver estado de contenedores

```bash
ssh azureuser@<TU-IP>
sudo docker-compose ps
```

#### Reiniciar aplicación

```bash
ssh azureuser@<TU-IP>
cd cliente-management-system
sudo docker-compose restart app
```

#### Ver uso de recursos

```bash
ssh azureuser@<TU-IP>
sudo docker stats
```

---

### 🗑️ Paso 4: Eliminar Recursos

**⚠️ IMPORTANTE:** Para evitar cargos adicionales, elimina los recursos cuando termines:

```bash
# Opción 1: Usando el script
./cleanup-azure-demo.sh

# Opción 2: Comando directo
az group delete --name cliente-management-demo-rg --yes --no-wait
```

#### Verificar que se eliminó

```bash
az group list --query "[?name=='cliente-management-demo-rg']"
# Debe retornar: []
```

---

### 🐛 Troubleshooting

#### Problema:  La aplicación no responde

```bash
# 1. Verificar estado de contenedores
ssh azureuser@<IP>
sudo docker-compose ps

# 2. Ver logs
sudo docker-compose logs app

# 3. Reiniciar servicios
sudo docker-compose restart

# 4. Si persiste, recrear contenedores
sudo docker-compose down
sudo docker-compose up -d
```

#### Problema: No puedo acceder desde internet

```bash
# Verificar que los puertos estén abiertos
az vm open-port --resource-group cliente-management-demo-rg \
  --name cliente-demo-vm --port 8080 --priority 1001

# Verificar NSG (Network Security Group)
az network nsg rule list \
  --resource-group cliente-management-demo-rg \
  --nsg-name cliente-demo-vmNSG \
  --output table
```

#### Problema: Kafka no muestra eventos

```bash
# Verificar que Kafka esté corriendo
ssh azureuser@<IP>
sudo docker-compose ps kafka

# Ver logs de Kafka
sudo docker-compose logs kafka

# Verificar topics
sudo docker exec -it cliente-management-system-kafka-1 \
  kafka-topics --list --bootstrap-server localhost:9092
```

#### Problema: MySQL no conecta

```bash
# Verificar que MySQL esté corriendo
ssh azureuser@<IP>
sudo docker-compose logs mysql

# Verificar conexión
sudo docker exec -it cliente-management-system-mysql-1 \
  mysql -uroot -proot -e "SHOW DATABASES;"
```

---

## 📚 Documentación de la API

### Swagger UI (Interfaz Interactiva)

La aplicación incluye documentación completa e interactiva de la API usando **Swagger/OpenAPI 3.0**.

**Acceso Local:**
```
http://localhost:8080/swagger-ui. html
```

**Acceso en Azure:**
```
http://<TU-IP-PUBLICA>:8080/swagger-ui.html
```

**OpenAPI JSON:**
```
http://localhost:8080/v3/api-docs
```

---

### Códigos de Estado HTTP

| Código | Estado | Descripción | Cuándo ocurre |
|--------|--------|-------------|---------------|
| **200** | OK | Solicitud exitosa | GET exitoso |
| **201** | Created | Recurso creado exitosamente | POST exitoso |
| **400** | Bad Request | Datos de entrada inválidos | Validación de @Valid falla |
| **401** | Unauthorized | No autorizado | Token ausente, inválido o expirado |
| **404** | Not Found | Recurso no encontrado | Endpoint no existe |
| **422** | Unprocessable Entity | Error de lógica de negocio | BusinessException |
| **500** | Internal Server Error | Error interno del servidor | Exception no controlada |

---

### Estructura de Respuestas de Error

Todas las respuestas de error siguen la estructura estándar `ErrorResponse`:

```json
{
  "timestamp": "2024-01-15 10:30:45",
  "status": 422,
  "error": "Unprocessable Entity",
  "message": "Descripción específica del error",
  "path": "/api/v1/clientes",
  "validationErrors": []
}
```

**Campos:**
- `timestamp`: Fecha y hora del error (formato:  yyyy-MM-dd HH:mm:ss)
- `status`: Código de estado HTTP
- `error`: Nombre del error HTTP
- `message`: Mensaje descriptivo del error
- `path`: Ruta del endpoint que generó el error
- `validationErrors`: Lista de errores de validación (solo para 400 Bad Request)

---

### Colección de Postman

Se incluye una colección completa de Postman con todos los endpoints:

**Importar colección:**
```
postman/Cliente-Management-API.postman_collection.json
```

**Variables de entorno:**
```
postman/Cliente-Management-Environment.postman_environment.json
```

**Características de la colección:**
- ✅ Todos los endpoints documentados
- ✅ Variables de entorno preconfiguradas
- ✅ Script automático para guardar token JWT
- ✅ Casos de éxito (200, 201)
- ✅ Casos de error (400, 401, 422, 500)
- ✅ Tests automáticos

---

## 🔄 Event-Driven con Kafka

### Arquitectura de Eventos

El sistema implementa una **arquitectura event-driven** usando Apache Kafka para manejar procesos asincrónicos relacionados con los clientes.

```
┌─────────────┐         ┌─────────────┐         ┌──────────────────┐
│   Cliente   │────────▶│   Service   │────────▶│  Kafka Producer  │
│ Controller  │         │             │         │ (EventPublisher) │
└─────────────┘         └─────────────┘         └────────┬─────────┘
                                                          │
                                                          ▼
                                                  ┌───────────────┐
                                                  │ Kafka Broker  │
                                                  │   Topics:      │
                                                  │ - cliente.     │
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
                        ┌─────────────────────────────────┼──────────────┐
                        ▼                                 ▼              ▼
                ┌──────────────┐              ┌──────────────┐  ┌──────────┐
                │ Email Service│              │ Audit Service│  │   CRM    │
                │  (Async)     │              │   (Async)    │  │ Sync     │
                └──────────────┘              └──────────────┘  └──────────┘
```

---

### Tópicos de Kafka

| Tópico | Descripción | Particiones | Retención | Uso |
|--------|-------------|-------------|-----------|-----|
| **cliente.creado** | Eventos de clientes creados | 3 | 7 días | Notificaciones, bienvenida, auditoría |
| **cliente. actualizado** | Eventos de clientes actualizados | 3 | 7 días | Sincronización, notificaciones |
| **cliente. dlq** | Dead Letter Queue | 1 | 30 días | Errores y mensajes fallidos |

**Configuración de tópicos:**
```yaml
kafka:
  topic: 
    cliente-creado: cliente.creado
    cliente-actualizado: cliente. actualizado
    cliente-dlq: cliente.dlq
```

---

### Eventos Implementados

#### 1. ClienteCreadoEvent

**Descripción:** Publicado cuando se crea un nuevo cliente en el sistema.

**Estructura:**
```json
{
  "eventId": "550e8400-e29b-41d4-a716-446655440000",
  "timestamp": "2024-01-15 10:30:45",
  "clienteId": 1,
  "nombre": "Juan",
  "apellido": "Pérez",
  "edad": 34,
  "fechaNacimiento": "1990-05-15",
  "eventType": "CLIENTE_CREADO"
}
```

**Campos:**
- `eventId`: UUID único del evento
- `timestamp`: Fecha y hora de creación del evento
- `clienteId`: ID del cliente creado
- `nombre`: Nombre del cliente
- `apellido`: Apellido del cliente
- `edad`: Edad calculada del cliente
- `fechaNacimiento`: Fecha de nacimiento
- `eventType`: Tipo de evento (CLIENTE_CREADO)

**Consumidores:**
- Email Service (envía bienvenida)
- Audit Service (registra creación)
- CRM Sync (sincroniza con sistemas externos)
- Notification Service (notificaciones push)

---

#### 2. ClienteActualizadoEvent

**Descripción:** Publicado cuando se actualiza un cliente existente.

**Estructura:**
```json
{
  "eventId": "660f9511-f30c-52e5-b827-557766551111",
  "timestamp": "2024-01-15 11:45:30",
  "clienteId": 1,
  "nombre": "Juan",
  "apellido": "Pérez García",
  "edad": 34,
  "fechaNacimiento": "1990-05-15",
  "eventType": "CLIENTE_ACTUALIZADO",
  "modificadoPor": "admin"
}
```

**Consumidores:**
- Notification Service (alerta de cambios)
- External Systems (actualización en sistemas legacy)
- Audit Service (historial de cambios)

---

### Flujo de Eventos

#### Flujo Completo de Creación de Cliente

```
1. POST /api/v1/clientes
         ↓
2. ClienteController.crearCliente()
         ↓
3. ClienteServiceImpl.crearCliente()
         ↓
4. clienteRepository.save(cliente)  → MySQL
         ↓
5. EventPublisher.publishClienteCreadoEvent()
         ↓
6. kafkaTemplate.send("cliente.creado", event)
         ↓
7. Kafka Broker (Topic: cliente.creado, Partition: 0-2)
         ↓
8. ClienteEventListener.handleClienteCreadoEvent()
         ↓
9. Procesos Asíncronos (en paralelo):
         ├─► enviarEmailBienvenida()
         ├─► registrarAuditoria()
         ├─► sincronizarConCRM()
         └─► notificarCambios()
         ↓
10. HTTP 201 Created (respuesta al cliente)
```

**⚡ Características:**
- El evento se publica **después** de persistir en BD (transaccionalidad)
- La publicación es **asíncrona** (no bloquea la respuesta HTTP)
- Los errores en publicación se **loguean** pero no fallan la transacción
- Los consumidores procesan en **paralelo** (múltiples particiones)

---

### Procesos Asincrónicos Implementados

| Proceso | Descripción | Tiempo Estimado |
|---------|-------------|-----------------|
| **📧 Email de Bienvenida** | Envía email automático al crear cliente | 500ms |
| **📝 Auditoría** | Registra todas las operaciones en tabla de auditoría | 100ms |
| **🔄 Sincronización CRM** | Envía datos a CRM externo (Salesforce, HubSpot) | 800ms |
| **🔔 Notificaciones Push** | Envía notificaciones a dispositivos móviles | 300ms |
| **📊 Actualización Analytics** | Actualiza dashboards y reportes en tiempo real | 200ms |

**Total en sincrónico:** ~2 segundos  
**Total con Kafka (asíncrono):** ~50ms (solo publicación)

---

### Tecnologías de Testing

| Tecnología | Uso | Versión |
|------------|-----|---------|
| **JUnit 5** | Framework de testing | 5.10.x |
| **Mockito** | Mocking de dependencias | 5.x |
| **AssertJ** | Assertions fluidas | 3.24.x |
| **Spring Boot Test** | Testing de integración | 3.2.0 |
| **MockMvc** | Testing de Controllers | 6.1.x |
| **Testcontainers** | Containers para testing | 1.19.x |
| **Embedded Kafka** | Kafka para testing | 3.1.x |
| **H2 Database** | BD en memoria para tests | 2.2.x |
| **Awaitility** | Assertions asíncronas | 4.2.x |

---

### Ejecutar Tests

#### Todos los tests

```bash
mvn test
```

#### Tests específicos

```bash
# Por clase
mvn test -Dtest=ClienteServiceTest

# Por método
mvn test -Dtest=ClienteServiceTest#crearCliente_Success

# Por package
mvn test -Dtest="com.empresa.clientes.service.*"
```