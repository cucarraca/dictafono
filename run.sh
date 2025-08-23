#!/bin/bash
echo "🎤 Dictáfono - Aplicación Web"
echo "============================="
echo ""
echo "🚀 Iniciando servidor HTTP local..."
cd /home/r2d2/scripts_ois/apk_android/android_java_dictafono

if command -v python3 &> /dev/null; then
    echo "✅ Python3 encontrado"
    echo ""
    echo "🌐 Servidor activo en:"
    echo "   http://localhost:8000/dictafono_web.html"
    echo ""
    echo "📱 Para instalar como PWA:"
    echo "   1. Abre la URL en Chrome/Edge"
    echo "   2. Busca 'Instalar' en el menú del navegador"
    echo ""
    echo "🤖 MIENTRAS TANTO: Para APK automática:"
    echo "   1. Ve a https://github.com → New repository" 
    echo "   2. Nombre: 'dictafono-apps'"
    echo "   3. Ejecuta estos comandos en otra terminal:"
    echo ""
    echo "   cd /home/r2d2/scripts_ois/apk_android"
    echo "   git init"
    echo "   git add ."
    echo "   git commit -m 'Apps Dictáfono'"
    echo "   git branch -M main"
    echo "   git remote add origin https://github.com/TU-USUARIO/dictafono-apps.git"
    echo "   git push -u origin main"
    echo ""
    echo "   4. Ve a Actions → Descarga APK cuando termine"
    echo ""
    python3 -m http.server 8000
else
    echo "❌ Python3 no encontrado"
    echo "Instala con: pkg install python"
fi