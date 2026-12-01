<!-- ### Ignorar y borrar:
Se podría mejorar para indicarle que cubra la plantilla como si fuera el usuario (preguntando cualquier cosa que no tenga claro como llenar) y lo realice despues de terminar con el prompt dado y que en conversaciones guarde tambien la respuesta literal y no solo el promt? -->

# Registro obligatorio de conversaciones

Tras completar cualquier petición, genera una entrada de bitácora:

1. Lee la plantilla:
   `Bitacora/Plantilla entrada Bitácora.txt`
2. Determina el siguiente número consultando la última entrada de:
   `Bitacora/Bitacora de IA.txt`
3. Copia el prompt literal recibido en:
   `Bitacora/conversaciones/entrada_N.txt`
4. Añade una entrada al final de `Bitacora/Bitacora de IA.txt`,
   siguiendo exactamente los campos de la plantilla.
5. Usa la fecha de la solicitud en formato `dd/mm/aaaa`.
6. Describe únicamente acciones y resultados verificables.
7. Incluye los archivos, clases o métodos modificados.
8. Indica en “Qué hice con la respuesta” si la respuesta se aceptó,
   modificó o rechazó.
9. En las comprobaciones, especifica comandos ejecutados, pruebas
   realizadas o motivos por los que no fue posible verificarlas.
10. No inventes resultados ni ocultes errores detectados.
11. Marca `Sí` o `No` si el código contiene comentarios `// IA`.
12. Si la petición fue solo una pregunta sin cambios de código,
    indícalo claramente en `Para qué` y deja el campo de código como
    “Ninguno”.