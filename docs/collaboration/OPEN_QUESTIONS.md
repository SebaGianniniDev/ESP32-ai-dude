# Pendientes tras fases 5 y 6 · 2026-12-15

- Revisar la ejecución remota del nuevo workflow por SHA. PR, merge y tag quedan fuera del alcance autorizado. Esperar autorización de fase 7.
- Spring AI BOM 2.0.3 y Tomcat 11.0.30 aceptados provisionalmente. Revisar al actualizar Boot. Se mantiene la selección por ID durante Sprint 0 y la denegación total.
- Mantener UTC en la JVM local y revisar portabilidad al validar otros entornos. No se probó arm64 ni un host sin Docker. Revisar advertencia de instrumentación de Mockito antes de cambiar de JDK.
- Antes de producción definir roles de instalación, migración y ejecución separados, gestión de secretos, respaldo y actualización del digest. El rol local es superusuario.
- Licencia y visibilidad sin cambios.
