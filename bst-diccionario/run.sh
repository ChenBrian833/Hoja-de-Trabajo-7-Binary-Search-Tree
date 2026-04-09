#!/bin/bash
# ============================================================
# Script para compilar y ejecutar el proyecto BST Diccionario
# ============================================================

set -e  # Salir si hay error

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_MAIN="$PROJECT_DIR/src/main/java"
SRC_TEST="$PROJECT_DIR/src/test/java"
OUT_DIR="$PROJECT_DIR/out"

echo "============================================"
echo "   BST Diccionario Francés-Español"
echo "============================================"

# Limpiar y crear directorio de salida
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR/main" "$OUT_DIR/test"

# Compilar fuentes principales
echo ""
echo ">>> Compilando clases principales..."
javac -d "$OUT_DIR/main" \
    "$SRC_MAIN/diccionario/Association.java" \
    "$SRC_MAIN/diccionario/BinaryTree.java" \
    "$SRC_MAIN/diccionario/Diccionario.java"
echo "    Compilación exitosa."

# Compilar pruebas
echo ""
echo ">>> Compilando pruebas unitarias..."
javac -cp "$OUT_DIR/main" -d "$OUT_DIR/test" \
    "$SRC_TEST/diccionario/BSTTest.java"
echo "    Compilación exitosa."

# Ejecutar pruebas unitarias
echo ""
echo ">>> Ejecutando pruebas unitarias..."
java -cp "$OUT_DIR/main:$OUT_DIR/test" diccionario.BSTTest

# Ejecutar programa principal
echo ""
echo ">>> Ejecutando programa principal..."
cd "$PROJECT_DIR"
java -cp "$OUT_DIR/main" diccionario.Diccionario

echo ""
echo "============================================"
echo "   Ejecución completada."
echo "============================================"
