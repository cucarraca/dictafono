# Dictáfono Android App

![Android CI/CD](https://github.com/cucarraca/dictafono-apps/workflows/Android%20CI/CD/badge.svg)
![Release APK](https://github.com/cucarraca/dictafono-apps/workflows/Build%20Release%20APK/badge.svg)

## 🚀 SOLUCIÓN INMEDIATA - PWA (¡FUNCIONA YA!):

Tu aplicación Dictáfono está lista para usar ahora mismo:

```bash
# 1. Ve al directorio:
cd /home/r2d2/scripts_ois/apk_android/android_java_dictafono

# 2. Ejecuta la aplicación:
chmod +x run.sh
./run.sh

# 3. Abre en tu navegador:
# http://localhost:8000/dictafono_web.html
```

### ✨ Funcionalidades incluidas:
- 🎤 Reconocimiento de voz en español 
- 🌙 Interfaz oscura hermosa con gradientes
- ⏱️ Auto-stop tras 6 segundos de silencio  
- ▶️ Botón Iniciar reconocimiento
- ⏹️ Botón Detener reconocimiento
- 📋 Copiar texto al portapapeles
- 🗑️ Borrar texto
- 💾 Guardar como archivo .txt
- 📊 Panel de estado informativo con emojis
- 📱 Instalable como PWA (app nativa)
- 🌐 Funciona offline después de instalarse

### 🎯 Cómo usarla:
1. Ejecuta `./run.sh` 
2. Abre http://localhost:8000/dictafono_web.html
3. Presiona "Iniciar" y habla
4. Se detiene automáticamente tras 6 segundos de silencio
5. Usa los botones para copiar, borrar o guardar el texto

### 📱 Para instalarla como app nativa:
1. Abre la URL en Chrome o Edge
2. Busca el ícono "Instalar" en la barra de direcciones
3. O ve al menú del navegador > "Instalar Dictáfono..."
4. ¡Ya tienes la app instalada como si fuera nativa! reconocimiento de voz a texto con tema oscuro.

## Características:
- Reconocimiento de voz en español
- Interfaz oscura hermosa 
- Auto-stop tras 6 segundos de silencio
- Botones: Play, Stop, Copiar, Borrar, Guardar, Ortografía
- Panel informativo con emojis

## ⚠️ IMPORTANTE - Compilación en ARM64/Termux:

El archivo ./gradlew no funciona en ARM64/Termux porque requiere Android SDK completo.

## � SOLUCIÓN INMEDIATA - PWA (FUNCIONA AHORA):

¡Ya tienes una versión web de la aplicación!

```bash
# Ejecuta el servidor web:
python3 -m http.server 8000

# Luego abre en tu navegador:
# http://localhost:8000/dictafono_web.html
```

### Características de la versión PWA:
- ✅ Reconocimiento de voz en español 
- ✅ Interfaz oscura hermosa
- ✅ Auto-stop tras 6 segundos de silencio  
- ✅ Botones: Play, Stop, Copiar, Borrar, Guardar
- ✅ Se instala como app nativa
- ✅ Funciona offline después de instalarse

## �🛠️ OPCIONES DE COMPILACIÓN ANDROID:

### OPCIÓN 1 - Android Studio (RECOMENDADO):
1. Instala Android Studio en PC/Mac
2. File > Open > android_java_dictafono/
3. Build > Build Bundle(s)/APK(s) > Build APK(s)
4. APK: app/build/outputs/apk/debug/app-debug.apk

### OPCIÓN 2 - Transferir a PC:
```bash
tar -czf dictafono.tar.gz android_java_dictafono/
# Transfiere a PC y descomprime
```

### OPCIÓN 3 - Compilación Online:
- GitHub Actions
- Appetize.io  
- Repl.it

## ✅ Estado del Proyecto:
- MainActivity.java: ✅ Completo (297 líneas)
- SpellChecker.java: ✅ Completo
- FileManager.java: ✅ Completo
- Layout XML: ✅ Completo
- Recursos: ✅ Completo
- Permisos: ✅ Configurado

## 🚀 COMPILACIÓN AUTOMÁTICA CON GITHUB ACTIONS

¡Tu aplicación ya está configurada para compilar automáticamente en GitHub!

### 📋 Workflows Configurados:
- **Android CI/CD**: Compila en cada push y PR
- **Release APK**: Genera APK firmado con tags

### 🔧 Pasos para usar GitHub Actions:

#### 1. Subir el código a GitHub:
```bash
# Inicializar git (si no está inicializado)
git init

# Agregar todos los archivos
git add .

# Hacer commit
git commit -m "Add Dictáfono Android app with GitHub Actions"

# Conectar con GitHub (reemplaza con tu usuario)
git remote add origin https://github.com/cucarraca/dictafono-apps.git

# Subir a GitHub
git push -u origin main
```

#### 2. Ver la compilación automática:
1. Ve a tu repositorio en GitHub
2. Click en la pestaña **"Actions"**
3. Verás los workflows ejecutándose automáticamente

#### 3. Descargar APK compilado:
1. En **Actions** → Selecciona un workflow completado
2. En **"Artifacts"** descarga:
   - `debug-apk`: APK para desarrollo/testing

#### 4. Para generar Release APK:
```bash
# Crear tag de versión
git tag v1.0.0
git push origin v1.0.0
```

### ✨ Ventajas GitHub Actions:
- ✅ Compilación automática en la nube
- ✅ APK generado sin Android Studio local
- ✅ Funciona desde cualquier dispositivo
- ✅ Historial de builds
- ✅ APKs descargables directamente
- ✅ CI/CD profesional
- Layout XML: ✅ Completo
- Recursos: ✅ Completo
- Permisos: ✅ Configurado

El proyecto está 100% listo para compilar!