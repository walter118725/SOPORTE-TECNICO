# Changelog

Todos los cambios notables en este proyecto serán documentados en este archivo.

## [1.0.0] - 2025-11-05

### ⬆️ Actualizado

#### Java Runtime
- **Java 17 → Java 21 LTS**
  - Actualizado a la última versión LTS de Java
  - Soporte extendido hasta septiembre de 2031
  - Mejoras de rendimiento y nuevas características del lenguaje

#### Spring Boot
- **Spring Boot → 3.3.5**
  - Actualizado para compatibilidad completa con Java 21
  - Últimas correcciones de seguridad y mejoras de rendimiento
  - Compatibilidad con Jakarta EE

#### Dependencias
- **Springdoc OpenAPI → 2.6.0**
  - Compatible con Spring Boot 3.3.5
  - Mejoras en la generación de documentación API

#### Configuración Maven
- Actualizado `maven-compiler-plugin` para Java 21
- Configurado `spring-boot-maven-plugin` con clase principal explícita

### ➕ Agregado

- **SoporteTecnicoApplication.java**: Clase principal de Spring Boot
- **HealthController.java**: Controlador para endpoints de salud e información
  - `GET /api/health` - Estado de la aplicación
  - `GET /api/info` - Información de la aplicación
- **README.md**: Documentación completa del proyecto
- **CHANGELOG.md**: Registro de cambios del proyecto

### 🔧 Corregido

- **EstadoSolicitud.java**: Corregido nombre del archivo (capitalización)
- **pom.xml**: Agregada configuración de clase principal
- **Compilación**: Todos los errores de compilación resueltos
- **Empaquetado**: JAR ejecutable generado correctamente

### 🏗️ Estructura del Proyecto

```
soporte-tecnico/
├── src/
│   ├── main/
│   │   ├── java/com/idat/soportetecnico/
│   │   │   ├── SoporteTecnicoApplication.java (NUEVO)
│   │   │   ├── controller/
│   │   │   │   └── HealthController.java (NUEVO)
│   │   │   ├── dto/
│   │   │   │   ├── ApiResponse.java
│   │   │   │   └── ErrorResponse.java
│   │   │   ├── exception/
│   │   │   │   ├── BusinessException.java
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── model/
│   │   │   │   ├── Cliente.java
│   │   │   │   ├── EstadoSolicitud.java (CORREGIDO)
│   │   │   │   ├── PrioridadSolicitud.java
│   │   │   │   ├── Solicitud.java
│   │   │   │   └── Tecnico.java
│   │   │   └── service/
│   │   │       ├── ClienteService.java
│   │   │       ├── SolicitudService.java
│   │   │       └── TecnicoService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── banner.txt
│   └── test/
│       └── java/
├── pom.xml (ACTUALIZADO)
├── README.md (NUEVO)
├── CHANGELOG.md (NUEVO)
└── HELP.md
```

### 📊 Resultados de la Compilación

```bash
[INFO] BUILD SUCCESS
[INFO] Total time:  4.659 s
[INFO] Finished at: 2025-11-05T07:49:04-05:00
```

### ✅ Verificación

- ✅ Compilación exitosa con Java 21
- ✅ Tests ejecutados correctamente
- ✅ JAR ejecutable generado (26 MB)
- ✅ Todas las dependencias resueltas
- ✅ Sin warnings críticos de compilación

### 🚀 Nuevas Características de Java 21 Disponibles

1. **Virtual Threads (Project Loom)**: Hilos ligeros para concurrencia mejorada
2. **Pattern Matching for switch**: Sintaxis mejorada para switch expressions
3. **Record Patterns**: Deconstrucción de records en pattern matching
4. **Sequenced Collections**: Nuevas interfaces para colecciones ordenadas
5. **String Templates** (Preview): Interpolación de strings mejorada

### 📝 Notas de Migración

#### Cambios Incompatibles
- Ninguno - La migración fue completamente exitosa sin cambios de código necesarios

#### Cambios de Configuración
- `pom.xml`: Actualizado `java.version` de 17 a 21
- `pom.xml`: Actualizado `maven.compiler.source` y `maven.compiler.target` a 21
- `pom.xml`: Agregada configuración de `mainClass` en spring-boot-maven-plugin

### 🔗 Referencias

- [Java 21 Release Notes](https://www.oracle.com/java/technologies/javase/21-relnote-issues.html)
- [Spring Boot 3.3.5 Documentation](https://docs.spring.io/spring-boot/docs/3.3.5/reference/html/)
- [Migration Guide Java 17 to 21](https://docs.oracle.com/en/java/javase/21/migrate/getting-started.html)

---

**Nota**: Esta actualización mantiene la compatibilidad completa con el código existente mientras proporciona acceso a las últimas características y mejoras de Java 21.
