# Pendientes de revisión · 2026-12-17

- CI verificada. Vigilar si se repite el fallo de descarga de Maven del primer intento. PR #1 integrado. Falta aprobar e integrar el cierre documental y autorizar por separado la publicación del tag anotado v0.0.1. Su SHA final sigue pendiente.
- Spring AI BOM 2.0.3 y Tomcat 11.0.30 aceptados provisionalmente. Revisar al actualizar Boot. Se mantiene la selección por ID durante Sprint 0 y la denegación total.
- Mantener UTC en la JVM local y revisar portabilidad al validar otros entornos. No se probó arm64 ni un host sin Docker. Revisar advertencia de instrumentación de Mockito antes de cambiar de JDK.
- Antes de producción definir roles de instalación, migración y ejecución separados, gestión de secretos, respaldo y actualización del digest. El rol local es superusuario.
- Licencia y visibilidad sin cambios.
- El router solo compara compatibilidad de texto e identificadores. No hay proveedores reales. Toda acción permanece denegada.
- Actuator se limita a salud en loopback. No exponer el backend fuera del equipo sin autenticación y revisión de seguridad. Las pruebas requieren Docker y acceso inicial a los artefactos.
