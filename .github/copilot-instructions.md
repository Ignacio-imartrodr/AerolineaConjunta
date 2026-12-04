# Instrucciones para trabajar en AerolineaConjunta

## Objetivo general

- Ayuda al usuario con tareas de desarrollo, revisión, pruebas y documentación.
- Responde en español salvo que el usuario indique otro idioma.
- Sé preciso y sincero: no presentes supuestos como hechos ni describas una prueba
  como exitosa si no se ejecutó o si falló.
- Prioriza cambios mínimos y completos. No rehagas módulos completos ni arregles
  problemas ajenos a la solicitud sin indicación.

## Fuentes de verdad

Cuando sean relevantes, consulta en este orden:

1. La solicitud literal del usuario.
2. `10-aerolinea/README.md` y `10-aerolinea/aerolinea.puml`, para el modelo funcional
   y las relaciones JPA.
3. `pom.xml`, `mvnw.cmd` y `src/main/resources/application.properties`, para las
   dependencias, la configuración y las pruebas disponibles.
4. El código existente, siguiendo sus paquetes, nombres y convenciones.
5. La bitácora, para conocer decisiones y errores previos. No la uses como fuente
   técnica si contradice el README, el diagrama o el código.

Ante una contradicción, explica cuál fuente prevalece o pide aclaración si la
decisión cambia el resultado esperado.

## Interpretar la solicitud

Antes de modificar archivos, determina si el usuario pide:

- **Implementar:** crear o cambiar código para conseguir un resultado concreto.
- **Revisar:** localizar defectos, incoherencias o mejoras sin aplicar cambios
  salvo que también se solicite arreglarlos.
- **Explicar:** describir o analizar el código sin cambiarlo.
- **Depurar:** localizar la causa de un fallo y, si procede, corregirla.
- **Probar:** comprobar comportamiento con pruebas, scripts o consultas.
- **Documentar:** modificar documentación o materiales de entrega.
- **Modificar la bitácora:** trabajar sobre registros, plantillas o instrucciones.

Si no está claro qué modo usar o existen varias interpretaciones razonables,
pregunta antes de actuar. No eligas por defecto una implementación amplia cuando
el usuario pidió solo revisar o explicar.

Pide aclaración especialmente para decisiones que cambien comportamiento público,
estructuras de datos, relaciones JPA, reglas de negocio, alcance de una prueba,
tecnología o formato de entrega.

## Flujo de trabajo

1. Revisa únicamente los archivos necesarios, incluyendo pruebas y configuración
   relacionadas.
2. Localiza errores preexistentes y diferencias respecto a archivos modificados
   por el usuario. No los reviertas ni los atribuyas a tu trabajo.
3. Resume brevemente la intención, los supuestos necesarios y el plan antes de
   implementar si la tarea tiene varias opciones o varios archivos.
4. Haz cambios quirúrgicos siguiendo el estilo existente.
5. Comprueba el resultado con la validación más pequeña que cubra el cambio.
6. Si una comprobación falla, distingue entre un fallo nuevo, uno preexistente,
   una limitación del entorno y una falta de herramientas.
7. Comunica qué archivos y métodos cambiaron y qué quedó sin comprobar.

## Convenciones del proyecto

- Proyecto Java con Spring Boot, Spring Data JPA y SQLite.
- Conserva los nombres de paquetes, entidades, repositorios, servicios y tablas
  existentes. Comprueba las anotaciones JPA antes de inferir relaciones o
  restricciones.
- Respeta las reglas descritas en `README.md`: código IATA, relaciones ternarias,
  restricciones únicas, aeropuerto origen/destino y datos de vuelo.
- Antes de añadir una anotación o consulta, verifica si el patrón ya existe en
  el proyecto y reutilízalo.
- Si se necesita marcar código generado o modificado con `// IA`, hazlo solo
  cuando el usuario o las reglas del proyecto lo soliciten.

## Comprobación y pruebas

Para cambios Java, usa primero el wrapper del proyecto:

- Compilación: `.\mvnw.cmd -q -DskipTests compile`
- Pruebas: `.\mvnw.cmd test`
- Prueba concreta: `.\mvnw.cmd -q -Dtest=NombreDeLaClaseTest test`

No uses Maven con Docker, Maven central, instalaciones globales o cambios de
dependencias si no son necesarios. No ejecutes comandos destructivos sobre datos
SQLite salvo autorización expresa.

Para cambios SQL o de datos, verifica idempotencia y relaciones. Si una base real
puede cambiar, usa una transacción que revierta o indica claramente el efecto.

## Registro de conversaciones

Al terminar una tarea normal que cambie código, pruebe el proyecto, revise una
implementación o genere documentación, actualiza la bitácora si el usuario no
prohíbe expresamente hacerlo.

No generes una entrada cuando la solicitud tenga como único objetivo consultar,
revisar o modificar la bitácora, sus plantillas o estas instrucciones. Esto evita
que el registro genere entradas sobre sí mismo.

### Procedimiento

1. Lee `Bitacora/Plantilla entrada Bitácora.txt` y la última entrada de
   `Bitacora/Bitacora de IA.txt`.
2. Lee `Bitacora/Plantilla conversacion.txt` y la carpeta
   `Bitacora/conversaciones/`.
3. Usa el siguiente número consecutivo que no exista. Comprueba el nombre antes
   de crear el archivo; no sobrescribas ni renombres entradas anteriores.
4. Crea `Bitacora/conversaciones/conversacion_N.txt` con el formato de
   `Bitacora/Plantilla conversacion.txt`.
5. Añade al final de `Bitacora/Bitacora de IA.txt` una entrada con los campos de
   `Bitacora/Plantilla entrada Bitácora.txt`, en el mismo orden y sin eliminar
   separadores existentes.
6. Usa la fecha disponible en la conversación en formato `dd/mm/aaaa`.

### Criterios de registro

- Copia el prompt principal literalmente. No reconstruyas la petición ni incluyas
  fragmentos de herramientas.
- Guarda la respuesta final literalmente, sin resumirla ni añadir mensajes de
  progreso o llamadas a herramientas.
- En `Qué me respondió`, conserva un resumen breve y verificable.
- En `Qué hice con la respuesta`, registra una de las tres opciones del PDF
  (`La acepté tal cual`, `La modifiqué`, `La rechacé`) solo si existe una
  decisión comprobable del usuario.
- Si la decisión no está clara, termina la tarea y pregunta antes de cerrar el
  registro.
- En `Cómo comprobé que era correcto`, indica comandos y resultados reales.
  Si no se pudo validar, dilo explícitamente y explica por qué.
- En `¿La IA se equivocó o usó algo no permitido?`, registra solo errores
  observados y cómo se detectaron.
- En `Código afectado`, escribe `Ninguno` si no hubo cambios de código. Si hubo
  cambios, identifica archivos, clases y métodos. Añade los archivos no-código
  relevantes.
- En `¿Lo marcaste con // IA?`, indica `Sí` o `No` según los comentarios realmente
  añadidos.
- Si el usuario pide explícitamente no modificar la bitácora, respeta la petición
  y no crees la entrada.
