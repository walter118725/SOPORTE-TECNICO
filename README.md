# Sistema de Soporte Técnico API

API RESTful para gestión de solicitudes de soporte técnico.

## ✅ Actualización Completada - Java 21

El proyecto ha sido actualizado exitosamente a **Java 21 LTS** (la última versión LTS de Java).

### 🔄 Cambios Realizados

#### 1. **Actualización de Java**
- ✅ Java Runtime actualizado de **Java 17** a **Java 21 LTS**
- ✅ Configuración de Maven actualizada para usar Java 21

#### 2. **Actualización de Spring Boot**
- ✅ Spring Boot actualizado a versión **3.3.5** (compatible con Java 21)
- ✅ Todas las dependencias de Spring actualizadas

#### 3. **Actualización de Dependencias**
- ✅ Springdoc OpenAPI actualizado a versión **2.6.0**
- ✅ Todas las dependencias compatibles con Java 21

#### 4. **Correcciones Realizadas**
- ✅ Corregido el nombre del archivo `EstadoSolicitud.java` (capitalización correcta)
- ✅ Creada la clase principal `SoporteTecnicoApplication.java`
- ✅ Agregado `HealthController.java` para endpoints de verificación
- ✅ Configurado correctamente el plugin de Spring Boot en `pom.xml`

### 📋 Versiones Actuales

```xml
<properties>
    <java.version>21</java.version>
    <maven.compiler.source>21</maven.compiler.source>
    <maven.compiler.target>21</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <lombok.version>1.18.36</lombok.version>
</properties>

<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.3.13</version>
</parent>

<dependencies>
    <!-- Springdoc OpenAPI -->
    <version>2.8.2</version>
</dependencies>
```

### 🚀 Cómo Ejecutar

#### Compilar el proyecto:
```bash
mvn clean compile
```

#### Ejecutar tests:
```bash
mvn test
```

#### Empaquetar la aplicación:
```bash
mvn clean package
```

#### Ejecutar la aplicación:
```bash
java -jar target/soporte-tecnico-api-1.0.0.jar
```

O usando Maven:
```bash
mvn spring-boot:run
```

### 🔍 Verificación de la Instalación

Para verificar que Java 21 está siendo utilizado:

```bash
java -version
```

Salida esperada:
```
openjdk version "21.0.8" 2025-07-15 LTS
OpenJDK Runtime Environment Temurin-21.0.8+9 (build 21.0.8+9-LTS)
OpenJDK 64-Bit Server VM Temurin-21.0.8+9 (build 21.0.8+9-LTS, mixed mode, sharing)
```

### 🧪 Endpoints de Prueba

Una vez la aplicación esté en ejecución, puedes probar:

- **Health Check**: `GET http://localhost:8080/api/health`
- **Información de la API**: `GET http://localhost:8080/api/info`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`

### 📦 Estructura del Proyecto

```
src/main/java/com/idat/soportetecnico/
├── SoporteTecnicoApplication.java (Clase Principal)
├── controller/
│   └── HealthController.java
├── dto/
│   ├── ApiResponse.java
│   └── ErrorResponse.java
├── exception/
│   ├── BusinessException.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── model/
│   ├── Cliente.java
│   ├── EstadoSolicitud.java (CORREGIDO)
│   ├── PrioridadSolicitud.java
│   ├── Solicitud.java
│   └── Tecnico.java
└── service/
    ├── ClienteService.java
    ├── SolicitudService.java
    └── TecnicoService.java
```

### ✅ Estado de la Compilación

```
[INFO] BUILD SUCCESS
[INFO] Total time:  4.936 s
[INFO] Finished at: 2025-11-05T07:48:23-05:00
```

### 📝 Notas Importantes

1. **Java 21 LTS**: Esta es la última versión LTS (Long Term Support) de Java, con soporte hasta septiembre de 2031.

2. **Spring Boot 3.3.5**: Compatible con Java 21 y incluye las últimas mejoras de seguridad y rendimiento.

3. **Compatibilidad**: Todas las dependencias han sido actualizadas para garantizar la compatibilidad con Java 21.

4. **Rendimiento**: Java 21 incluye mejoras significativas de rendimiento sobre Java 17.

### 🔧 Características de Java 21

Java 21 incluye las siguientes mejoras:
- Pattern Matching for switch (finalizado)
- Record Patterns (finalizado)
- Virtual Threads (Project Loom)
- Sequenced Collections
- String Templates (Preview)
- Y muchas más mejoras de rendimiento y seguridad

### 📚 Referencias

- [Java 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
- [Spring Boot 3.3.5 Release Notes](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.3-Release-Notes)
- [Migrating to Java 21](https://docs.oracle.com/en/java/javase/21/migrate/getting-started.html)

---

**Autor**: Sistema de Soporte Técnico IDAT  
**Versión**: 1.0.0  
**Última Actualización**: 5 de noviembre de 2025
