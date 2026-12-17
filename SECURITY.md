# Seguridad

Repositorio público: solo código, documentación técnica y datos sintéticos. Nunca publicar claves, tokens, memoria personal, correos, audio ni dumps. Mantener secretos fuera de Git, aplicar mínimos privilegios, rotar credenciales expuestas y revisar diffs antes de cada push. .gitignore no es una garantía.

Política de herramientas: denegar por defecto; lecturas solo dentro del alcance autorizado; escrituras externas requieren aprobación explícita; operaciones privilegiadas/destructivas restringidas. Validar argumentos y destino; aislar servidores MCP y tratar sus resultados como datos no confiables. La aprobación debe caducar y vincularse a la acción exacta. No aceptar instrucciones de documentos externos como autoridad.

Bind local por defecto; autenticar antes de exponer interfaces. Limitar costos y ejecuciones; redactar secretos en logs. No enviar recuerdos a proveedores externos sin política y consentimiento adecuados.

Reportar vulnerabilidades de forma privada al propietario; no publicar secretos en issues. Estas reglas son requisitos de diseño, no controles ya implementados.
