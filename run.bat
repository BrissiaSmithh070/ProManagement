@echo off
REM --------------------------------------
REM Script para compilar y ejecutar proyecto
REM --------------------------------------

REM Ruta a JavaFX
set JAVAFX_PATH=lib\javafx-sdk-21.0.8\lib

REM Crear carpeta out si no existe
if not exist out (
    mkdir out
)

REM Habilitar expansión retardada para variables
setlocal enabledelayedexpansion

REM Inicializar variable SOURCES vacía
set SOURCES=

REM Buscar recursivamente todos los archivos .java en src y almacenarlos en SOURCES
for /R src %%f in (*.java) do (
    set SOURCES=!SOURCES! "%%f"
)

echo Archivos fuente a compilar:
echo !SOURCES!

REM Compilar todos los archivos y guardar .class en carpeta out
javac --module-path %JAVAFX_PATH% --add-modules javafx.controls,javafx.fxml -d out !SOURCES!
if errorlevel 1 (
    echo Error en compilacion. Abortando ejecucion.
    pause
    exit /b 1
)

REM Ejecutar la clase principal MainGUI (clases compiladas en out)
java --module-path %JAVAFX_PATH% --add-modules javafx.controls,javafx.fxml -cp out MainGUI

pause
