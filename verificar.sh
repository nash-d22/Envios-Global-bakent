#!/bin/bash
# Script de verificación de integración Backend-Frontend
# Guarda como: verificar.sh
# Usa: bash verificar.sh

echo "╔════════════════════════════════════════════════════════════════╗"
echo "║     VERIFICACIÓN DE INTEGRACIÓN BACKEND-FRONTEND              ║"
echo "║                   Envios Global                               ║"
echo "╚════════════════════════════════════════════════════════════════╝"
echo ""

# Colores
VERDE='\033[0;32m'
ROJO='\033[0;31m'
AMARILLO='\033[1;33m'
NC='\033[0m' # Sin color

PASSOU=0
FAILLOU=0

# Función para verificar
verificar() {
    local desc=$1
    local comando=$2
    local esperado=$3
    
    echo -n "Verificando: $desc ... "
    
    if eval "$comando" &> /dev/null; then
        echo -e "${VERDE}✅ OK${NC}"
        ((PASSOU++))
    else
        echo -e "${ROJO}❌ FALLO${NC}"
        ((FAILLOU++))
    fi
}

# Función para verificar archivos
verificar_archivo() {
    local desc=$1
    local ruta=$2
    
    echo -n "Verificando: $desc ... "
    
    if [ -f "$ruta" ]; then
        echo -e "${VERDE}✅ OK${NC}"
        ((PASSOU++))
    else
        echo -e "${ROJO}❌ NO ENCONTRADO: $ruta${NC}"
        ((FAILLOU++))
    fi
}

echo "═══════════════════════════════════════════════════════════════════"
echo "1. VERIFICACIÓN DE BACKEND"
echo "═══════════════════════════════════════════════════════════════════"

verificar_archivo "CorsConfig.java" "proyecto/src/main/java/com/proyecto/proyecto/Config/CorsConfig.java"
verificar_archivo "CUsuario.java actualizado" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/CUsuario.java"
verificar_archivo "COrden.java" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/COrden.java"
verificar_archivo "CPaquete.java" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/CPaquete.java"
verificar_archivo "CEntrega.java" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/CEntrega.java"
verificar_archivo "CRuta.java" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/CRuta.java"
verificar_archivo "CAsignacion.java" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/CAsignacion.java"
verificar_archivo "CCalificacion.java" "proyecto/src/main/java/com/proyecto/proyecto/Controlador/CCalificacion.java"

verificar "Java instalado" "java -version"
verificar "Maven instalado" "mvn -version"

echo ""
echo "═══════════════════════════════════════════════════════════════════"
echo "2. VERIFICACIÓN DE FRONTEND"
echo "═══════════════════════════════════════════════════════════════════"

verificar_archivo ".env.frontend.example" ".env.frontend.example"
verificar_archivo "FRONTEND_CONFIG_API.js" "FRONTEND_CONFIG_API.js"
verificar_archivo "EJEMPLO_COMPONENTE_REACT.jsx" "EJEMPLO_COMPONENTE_REACT.jsx"

verificar "Node.js instalado" "node -v"
verificar "npm instalado" "npm -v"

echo ""
echo "═══════════════════════════════════════════════════════════════════"
echo "3. VERIFICACIÓN DE BASE DE DATOS"
echo "═══════════════════════════════════════════════════════════════════"

verificar_archivo "application.properties" "proyecto/src/main/resources/application.properties"

echo ""
echo "═══════════════════════════════════════════════════════════════════"
echo "4. VERIFICACIÓN DE PUERTOS"
echo "═══════════════════════════════════════════════════════════════════"

echo -n "Puerto 8080 disponible ... "
if ! lsof -i :8080 &> /dev/null; then
    echo -e "${VERDE}✅ OK${NC}"
    ((PASSOU++))
else
    echo -e "${AMARILLO}⚠️ OCUPADO (usará 8080 cuando inicie)${NC}"
fi

echo -n "Puerto 5173 disponible ... "
if ! lsof -i :5173 &> /dev/null; then
    echo -e "${VERDE}✅ OK${NC}"
    ((PASSOU++))
else
    echo -e "${AMARILLO}⚠️ OCUPADO (usará 5173 cuando inicie)${NC}"
fi

echo -n "Puerto 3306 (MySQL) disponible ... "
if lsof -i :3306 &> /dev/null; then
    echo -e "${VERDE}✅ MySQL CORRIENDO${NC}"
    ((PASSOU++))
else
    echo -e "${AMARILLO}⚠️ MySQL no está corriendo (necesitarás iniciarlo)${NC}"
fi

echo ""
echo "═══════════════════════════════════════════════════════════════════"
echo "5. VERIFICACIÓN DE DOCUMENTACIÓN"
echo "═══════════════════════════════════════════════════════════════════"

verificar_archivo "PASOS_RAPIDOS.md" "PASOS_RAPIDOS.md"
verificar_archivo "GUIA_INTEGRACION_COMPLETA.md" "GUIA_INTEGRACION_COMPLETA.md"
verificar_archivo "INDICE_ARCHIVOS_GENERADOS.md" "INDICE_ARCHIVOS_GENERADOS.md"
verificar_archivo "RESUMEN_EJECUTIVO.md" "RESUMEN_EJECUTIVO.md"

echo ""
echo "═══════════════════════════════════════════════════════════════════"
echo "6. RESUMEN"
echo "═══════════════════════════════════════════════════════════════════"

TOTAL=$((PASSOU + FAILLOU))
PORCENTAJE=$((PASSOU * 100 / TOTAL))

echo "Verificaciones completadas: $PASSOU/$TOTAL"
echo "Éxito: $PORCENTAJE%"

if [ $FAILLOU -eq 0 ]; then
    echo ""
    echo -e "${VERDE}╔════════════════════════════════════════╗${NC}"
    echo -e "${VERDE}║  ✅ TODO ESTÁ CONFIGURADO CORRECTAMENTE  ║${NC}"
    echo -e "${VERDE}╚════════════════════════════════════════╝${NC}"
    echo ""
    echo "Próximos pasos:"
    echo "1. Lee PASOS_RAPIDOS.md"
    echo "2. Ejecuta: mvn spring-boot:run (Terminal 1)"
    echo "3. Ejecuta: npm run dev (Terminal 2)"
    echo "4. Abre: http://localhost:5173"
else
    echo ""
    echo -e "${ROJO}╔════════════════════════════════════════╗${NC}"
    echo -e "${ROJO}║  ❌ REVISA LOS ERRORES ANTERIORES       ║${NC}"
    echo -e "${ROJO}╚════════════════════════════════════════╝${NC}"
fi

echo ""
