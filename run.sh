#!/bin/bash
# Script para ejecutar el Sistema de Soporte Técnico API

# Colores para output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo -e "${BLUE}================================${NC}"
echo -e "${BLUE}Sistema de Soporte Técnico API${NC}"
echo -e "${BLUE}================================${NC}"
echo ""

# Verificar versión de Java
echo -e "${YELLOW}Verificando versión de Java...${NC}"
java -version 2>&1 | head -n 1
echo ""

# Verificar que sea Java 21
JAVA_VERSION=$(java -version 2>&1 | grep "version" | awk -F '"' '{print $2}' | cut -d'.' -f1)
if [ "$JAVA_VERSION" != "21" ]; then
    echo -e "${RED}Error: Se requiere Java 21. Versión actual: $JAVA_VERSION${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Java 21 detectado correctamente${NC}"
echo ""

# Opciones del menú
echo -e "${BLUE}Seleccione una opción:${NC}"
echo "1. Compilar el proyecto"
echo "2. Ejecutar tests"
echo "3. Empaquetar (crear JAR)"
echo "4. Ejecutar la aplicación"
echo "5. Compilar y ejecutar"
echo "6. Limpiar el proyecto"
echo "7. Verificación completa"
echo "0. Salir"
echo ""
read -p "Opción: " option

case $option in
    1)
        echo -e "${YELLOW}Compilando el proyecto...${NC}"
        mvn clean compile
        ;;
    2)
        echo -e "${YELLOW}Ejecutando tests...${NC}"
        mvn test
        ;;
    3)
        echo -e "${YELLOW}Empaquetando la aplicación...${NC}"
        mvn clean package
        ;;
    4)
        echo -e "${YELLOW}Ejecutando la aplicación...${NC}"
        if [ -f "target/soporte-tecnico-api-1.0.0.jar" ]; then
            java -jar target/soporte-tecnico-api-1.0.0.jar
        else
            echo -e "${RED}Error: JAR no encontrado. Ejecute primero la opción 3 (Empaquetar)${NC}"
            exit 1
        fi
        ;;
    5)
        echo -e "${YELLOW}Compilando y ejecutando...${NC}"
        mvn clean package && java -jar target/soporte-tecnico-api-1.0.0.jar
        ;;
    6)
        echo -e "${YELLOW}Limpiando el proyecto...${NC}"
        mvn clean
        echo -e "${GREEN}✓ Proyecto limpiado${NC}"
        ;;
    7)
        echo -e "${YELLOW}Ejecutando verificación completa...${NC}"
        mvn clean verify
        ;;
    0)
        echo -e "${GREEN}Saliendo...${NC}"
        exit 0
        ;;
    *)
        echo -e "${RED}Opción no válida${NC}"
        exit 1
        ;;
esac

echo ""
echo -e "${GREEN}✓ Operación completada${NC}"
