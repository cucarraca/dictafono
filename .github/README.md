# GitHub Actions CI/CD Setup

Este proyecto tiene configurado GitHub Actions para compilar APK automáticamente.

## Workflows:

1. **android.yml** - Compila en cada push
2. **release.yml** - Compila APK release con tags

## Uso:
1. Hacer push del código a GitHub
2. Ver pestaña "Actions" en GitHub
3. Descargar APKs desde "Artifacts"

## Para Release:
```bash
git tag v1.0.0
git push origin v1.0.0
```
