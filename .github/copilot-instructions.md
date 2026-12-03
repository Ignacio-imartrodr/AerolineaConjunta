# Registro de conversaciones

Al completar una solicitud del usuario, registra la interacción en la bitácora
después de terminar el trabajo solicitado. No interrumpas la tarea principal
para preparar el registro.

No generes una entrada nueva cuando la solicitud tenga como único objetivo
consultar, revisar o modificar la bitácora, su plantilla o estas instrucciones;
esto evita que el registro genere entradas sobre sí mismo. Si una tarea normal
incluye trabajo de bitácora, registra la tarea como de costumbre.

## Procedimiento

1. Lee `Bitacora/Plantilla entrada Bitácora.txt` y la última entrada de
   `Bitacora/Bitacora de IA.txt`.
2. Usa el siguiente número consecutivo disponible y comprueba que
   `Bitacora/conversaciones/entrada_N.txt` no exista. No sobrescribas entradas
   anteriores.
3. En `Bitacora/conversaciones/entrada_N.txt`, incluye:
   - `Prompt literal:` el texto exacto de la solicitud que originó el trabajo.
   - `Respuesta literal:` la respuesta final exacta que se entregará al usuario,
     sin resumirla ni reformularla. No incluyas mensajes de progreso ni llamadas
     a herramientas.
4. Añade al final de `Bitacora/Bitacora de IA.txt` una entrada con todos los
   campos de la plantilla y en el mismo orden. Conserva el prompt literal y el
   resumen de la respuesta que solicita la plantilla.
5. Usa la fecha de la solicitud en formato `dd/mm/aaaa`, según la fecha
   disponible en la conversación. No la inventes.

## Criterios para completar la entrada

- Registra solo acciones, archivos afectados y resultados comprobables. Incluye
  los archivos y, cuando corresponda, las clases y métodos modificados.
- En `Qué hice con la respuesta`, registra si el usuario la aceptó, modificó o
  rechazó. No deduzcas su decisión a partir de la solicitud. Si no está clara,
  termina primero la tarea y luego pregúntale antes de cerrar la entrada.
- En `Cómo comprobé que era correcto`, indica los comandos y pruebas ejecutados
  y sus resultados. Si no se ejecutaron pruebas, dilo y explica por qué.
- En `¿La IA se equivocó o usó algo no permitido?`, informa los errores
  observados y cómo se detectaron. No afirmes que no hubo errores si no puedes
  sostenerlo con lo ocurrido.
- En `Código afectado`, pon `Ninguno` si no se modificó código; si hubo cambios
  de código, identifica las clases y métodos disponibles. Menciona también los
  archivos no-code modificados cuando sean relevantes.
- En `¿Lo marcaste con // IA?`, indica `Sí` o `No` según los comentarios
  `// IA` que se hayan añadido al código. Si no se modificó código, indica `No`.
- Si la solicitud fue solo una pregunta y no hubo cambios, indícalo en `Para
  qué`, deja `Código afectado` como `Ninguno` y explica en las comprobaciones
  que no se modificó código.
- No inventes datos para completar campos. Si un dato obligatorio no está
  disponible y solo el usuario puede aclararlo, pregúntaselo después de acabar
  el trabajo principal y antes de cerrar el registro.
- Si el usuario pide explícitamente que no se modifiquen los archivos de
  bitácora, respeta esa indicación y explica que no se generó la entrada.
