# BITÁCORA DE USO DE INTELIGENCIA ARTIFICIAL

**Proyecto:**  
**Aprendiz:** Juan José Zuluaga Rincón  
**Programa:** Tecnólogo en Análisis y Desarrollo de Software  
**Fecha de elaboración:** 26/11/2026

---

## 1. Reglas del contrato del servicio (con mis palabras)

El servicio 08 corresponde a geometría plana y permite calcular el área y el perímetro de tres figuras: círculo, rectángulo y triángulo.

- El servicio corresponde a geometría plana, corre en el puerto 8080 y se construye con Java 17 y Spring Boot.
- El servicio debe recibir solicitudes mediante métodos POST y trabajar con información en formato JSON.
- Para calcular el área, se debe indicar la figura y sus medidas correspondientes. En el círculo se utiliza el radio, mientras que en el rectángulo y el triángulo se utilizan la base y la altura.
- Para calcular el perímetro, se utilizan las medidas correspondientes a cada figura: radio para el círculo, base y altura para el rectángulo, y los tres lados para el triángulo.
- Las medidas necesarias deben ser mayores que cero. Si falta alguna medida o tiene un valor inválido, se debe generar un error.
- Para calcular el área del círculo se utiliza el valor de PI establecido en el contrato: 3.14159265358979.
- Los resultados del área y del perímetro deben redondearse a dos decimales utilizando el método HALF_UP.
- En el caso del triángulo, se debe comprobar que sus tres lados realmente puedan formar un triángulo. Cada lado debe ser menor que la suma de los otros dos.
- Los cálculos decimales deben realizarse utilizando BigDecimal y no double ni float.
- Cuando se presente un error, el servicio debe responder con código HTTP 400 y un JSON que contenga el código y el mensaje del error.
- El servicio debe ejecutarse en el puerto 8080.
- El área del triángulo se calcula como (base * altura) / 2.
- El valor de PI (3.14159265358979) también aplica para calcular el perímetro del círculo.
- El perímetro del círculo es 2 * PI * radio, el del rectángulo es 2 * (base + altura) y el del triángulo es ladoA + ladoB + ladoC.
- Los códigos de error en respuestas 400 son FIGURA_DESCONOCIDA, MEDIDA_INVALIDA, TRIANGULO_IMPOSIBLE y SOLICITUD_INVALIDA.




## 2. Reglas del contrato del simulador (con mis palabras)

El simulador 09 corresponde al lanzamiento vertical de un objeto. Su función es calcular cuánto tiempo tarda el objeto en volver al suelo y cuál es la altura máxima que alcanza. Para realizar estos cálculos debe consumir el servicio de ecuaciones cuadráticas del aprendiz 9.

- El simulador debe recibir la velocidad inicial y la altura inicial del objeto.
- La velocidad inicial debe ser mayor que cero y la altura inicial debe ser mayor o igual a cero.
- El simulador no debe realizar directamente los cálculos matemáticos, sino solicitar los resultados al servicio de ecuaciones cuadráticas del aprendiz 9.
- Para realizar las solicitudes debe construir una ecuación con los coeficientes a = -4.9, b = velocidad inicial y c = altura inicial.
- Debe realizar una solicitud al endpoint /api/cuadratica/raices para obtener las raíces de la ecuación. De las raíces obtenidas debe tomar la mayor como tiempo de vuelo.
- También debe realizar una solicitud al endpoint /api/cuadratica/vertice para obtener el vértice de la parábola. El valor de y corresponde a la altura máxima.
- La dirección del servicio del aprendiz 9 debe configurarse mediante la propiedad proveedor.url y no escribirse directamente en las clases Java.
- Las solicitudes al proveedor deben tener un tiempo máximo de espera de dos segundos.
- Si los datos ingresados no cumplen las validaciones, el simulador debe responder HTTP 400 con el código SOLICITUD_INVALIDA y no debe comunicarse con el proveedor.
- Si el proveedor responde con un error HTTP 400, el simulador debe responder HTTP 422 con el código DATOS_RECHAZADOS y conservar el mensaje enviado por el proveedor.
- Si el proveedor no responde, tarda más de dos segundos o presenta un error HTTP 5xx, el simulador debe responder HTTP 503 con el código PROVEEDOR_NO_DISPONIBLE.
- Los cálculos decimales deben realizarse utilizando BigDecimal.
- El simulador debe ejecutarse en el puerto 8081.


## 3. Prompts usados

Aquí se registran las herramientas de inteligencia artificial utilizadas, las instrucciones que les proporcioné y las decisiones que tomé sobre sus respuestas.

### Registro 1

**Chat GPT:** 

**Prompt utilizado:**

- Rol: Desarrollador Java con Spring Boot que construye APIs REST siguiendo contratos OpenAPI.
- Tarea: Ayúdame a construir por partes el servicio de geometría plana en el puerto 8080 con los endpoints POST /api/geometria/area y POST /api/geometria/perimetro . Vamos a hacer esto en 4 fases y al terminar cada una me haces una pregunta para revisar antes de seguir:
  1. DTOs de entrada, salida y error, más el manejador global de errores.
  2. Lógica y validaciones para calcular el área.
  3. Lógica y validaciones para calcular el perímetro.
  4. Controlador REST con las dos rutas y revisión final contra el contrato.
- Contexto: Proyecto Maven en Spring Boot, paquete com.sena.adso con la clase AdsoApplication. 
- Las reglas del contrato son:
  - Figuras válidas: CIRCULO, RECTANGULO y TRIANGULO.
  - Para área: círculo usa radio; rectángulo y triángulo usan base y altura.
  - Para perímetro: círculo usa radio; rectángulo usa base y altura; triángulo usa ladoA, ladoB y ladoC.
  - Todas las medidas requeridas deben ser mayores que 0; si falta alguna o es 0 o negativa, devolver MEDIDA_INVALIDA.
  - En triángulo, cada lado debe ser menor que la suma de los otros dos; si no se cumple, devolver TRIANGULO_IMPOSIBLE.
  - Si la figura no existe, devolver FIGURA_DESCONOCIDA. Si falta la figura o el JSON viene mal, devolver SOLICITUD_INVALIDA.
  - Todos los errores responden HTTP 400 con {"codigo", "mensaje"}.
  - Usar BigDecimal en todos los cálculos, PI = 3.14159265358979 y redondeo a 2 decimales con HALF_UP.
- Ejemplos:
  - Área círculo con radio = 2 -> HTTP 200 con {"area": 12.57}.
  - Perímetro triángulo con lados 3, 4, 5 -> HTTP 200 con {"perimetro": 12.00}.
  - Triángulo imposible con lados 1, 2, 10 -> HTTP 400 con código TRIANGULO_IMPOSIBLE.
- Restricciones: Usa clases normales de Java con atributos privados, getters y setters. Crea solo las clases necesarias para el contrato, sin base de datos ni código extra. No modifiques AdsoApplication.java. Si algo no está claro, pregúntame antes de decidir.
- Formato: Indica en qué paquete va cada clase, muestra el código de la fase actual, explica dónde se cumple cada regla y cierra con una pregunta para validar antes de pasar a la siguiente fase.

### Fase 1:
**¿Qué acepté de la respuesta?**

- Acepte los dtos y el como se manejan las clases haciendo buenas practicas del encapsulamiento, tambien la respuesta SOLICITUD_INVALIDA cuando "figura" viene vacio

**¿Qué rechacé y por qué?**

- Rechace unas clases como otra opcion que me dio la IA usando record ya que nunca he usado y prefiero usar lo que ya se como funciona.

### Fase 2:

**¿Qué acepté de la respuesta?**

- Acepte las formulas del area para circulo, rectangulo y triangulo, tambien que lance FIGURA_DESCONOCIDA si la figura no existe

**¿Qué rechacé y por qué?**

- Me estaba entregando unas cosas que no habia pedido saliendose de lo solicitado, como base de datos.

### Fase 3:

**¿Qué acepté de la respuesta?**

- Acepte el servicio del perimetro donde usa el BigDecimal, el PI, tambien las validaciones de medidas y la validacion de si un triangulo es posible o no.

**¿Qué rechacé y por qué?**

- No rechace nada completo, solo mire que no hubieran validaciones o cosas que van fuera del contrato.

### Fase 4:

**¿Qué acepté de la respuesta?**

- Acepte el controllador, primero verificando que si llamara bien los metodos y las clases creadas en fases anteriores

**¿Qué rechacé y por qué?**
- Revise que si estuvieran bien los endpoints que me entrego y que no tuviera logica en el controllador


### Registro 2:

**Chat GPT:**

**Prompt utilizado:**

- Rol: Desarrollador Java que escribe pruebas automatizadas con JUnit 5 y MockMvc para servicios REST en Spring Boot.
- Tarea: Ayúdame a escribir las pruebas en src/test/java para probar los endpoints POST /api/geometria/area y POST /api/geometria/perimetro del servicio de geometría plana. Hagámoslo en 2 fases y al final de cada fase con una pregunta antes de seguir:
  1. Pruebas para el endpoint de área (casos exitosos, errores y casos límite).
  2. Pruebas para el endpoint de perímetro (casos exitosos, errores y casos límite).
- Contexto: Proyecto Maven en paquete com.sena.adso con las clases GeometriaController, GeometriaAreaService, GeometriaPerimetroService, GlobalExceptionHandler y los DTOs del servicio. 
- Las reglas a verificar son: PI = 3.14159265358979, redondeo a 2 decimales con HALF_UP, medidas mayores que cero (MEDIDA_INVALIDA), triángulo válido (TRIANGULO_IMPOSIBLE), figura desconocida (FIGURA_DESCONOCIDA), JSON o figura inválida (SOLICITUD_INVALIDA) y respuestas de error en HTTP 400 con {"codigo", "mensaje"}.
- Ejemplos:
  - POST /api/geometria/area con {"figura":"CIRCULO","radio":2} -> HTTP 200 y area igual a 12.57.
  - POST /api/geometria/perimetro con {"figura":"TRIANGULO","ladoA":3,"ladoB":4,"ladoC":5} -> HTTP 200 y perimetro igual a 12.00.
  - POST /api/geometria/perimetro con lados 1, 2, 10 -> HTTP 400 con código TRIANGULO_IMPOSIBLE.
- Restricciones: Compara siempre los decimales usando BigDecimal.compareTo y nunca equals. No modifiques el código principal del servicio, no uses `record` y escribe pruebas claras que yo pueda explicar fácilmente.
- Formato: Muestra las pruebas de la fase actual en AdsoApplicationTests.java, explica qué regla, error o caso límite verifica cada método y hazme una pregunta de confirmación antes de continuar.

### Fase 1:
**¿Qué acepté de la respuesta?**

- Acepte las pruebas con MockMvc para el endpoint /api/geometria/area, cubriendo las tres figuras, el redondeo a la mitad, medidas en cero o negativas, figura desconocida y la solucitud mal hecha.

**¿Qué rechacé y por qué?**

- Rechace crear clases de prueba separadas con configuracion demas.

### Fase 2:
**¿Qué acepté de la respuesta?**

- Acepte las pruebas del endpoint /api/geometria/perimetro, incluyendo casos validos, redondeo en la mitad, lados en cero o negativo, triangulos imposibles y errores de solicitud.

**¿Qué rechacé y por qué?**

- Revise que no se usara el .equal para el bigDecimal y organice los nombres de los metodos para que describieran lo que hace cada uno.


### Registro 3 (Construcción del simulador 09):

**Chat GPT:**

**Prompt utilizado:**

- Rol: Desarrollador Java con Spring Boot que construye servicios REST siguiendo contratos OpenAPI.
- Tarea: Ayúdame a construir por partes el simulador de lanzamiento vertical en el puerto 8081 con el endpoint POST /api/simulador/proyectil, consumiendo el servicio de ecuaciones cuadráticas. Hagámoslo en 3 fases y al terminar cada una me haces una pregunta para revisar antes de seguir:
- Configuración (application.properties), DTOs de entrada, salida, comunicación con el proveedor y error, más el manejo global de errores.
- Cliente HTTP con RestClient y timeout de 2 segundos para llamar a POST /api/cuadratica/raices y POST /api/cuadratica/vertice.
- Servicio del simulador y controlador REST para POST /api/simulador/proyectil, con revisión final contra el contrato.
- Contexto: Proyecto Maven en Spring Boot sobre el paquete com.sena.adso (con la clase principal AdsoApplication). Las reglas del contrato son:
- El simulador escucha en el puerto 8081 y lee la URL del proveedor desde application.properties con la propiedad proveedor.url (por ejemplo http://localhost:8080), sin dejar la dirección fija en el código Java para poder cambiarla con --proveedor.url=....
- Recibe velocidadInicial (mayor que 0) y alturaInicial (mayor o igual que 0). Si falta un campo, viene mal o no cumple esas condiciones, responde HTTP 400 con SOLICITUD_INVALIDA y no llama al proveedor.
- No hace los cálculos matemáticos por su cuenta: arma la ecuación con a = -4.9, b = velocidadInicial y c = alturaInicial, llama a /api/cuadratica/raices tomando la mayor raíz como tiempoVuelo, y llama a /api/cuadratica/vertice tomando y como alturaMaxima.
- Si el proveedor responde HTTP 400, el simulador responde HTTP 422 con DATOS_RECHAZADOS y copia el mensaje que envió el proveedor.
- Si el proveedor no responde, tarda más de 2 segundos o responde un error 5xx, el simulador responde HTTP 503 con PROVEEDOR_NO_DISPONIBLE.
- Todos los cálculos decimales usan BigDecimal (nunca double ni float).

### Fase 1:
**¿Qué acepté de la respuesta?**

- Acepte las clases tradicionales con el BigDecimal y el manejo de los errores.

**¿Qué rechacé y por qué?**

- Aunque le dije que no queria usar record me sugirio pero pues no se como funciona y por ende lo rechace

### Fase 2:
**¿Qué acepté de la respuesta?**

- Acepté el cliente con RestClient configurado con tiempo de espera de 2 segundos, la lectura de proveedor.url desde configuración y el mapeo de errores del proveedor

**¿Qué rechacé y por qué?**

- Al pegarlo en el IDE, ObjectMapper marcó error por la versión del proyecto, así que quité ObjectMapper y dejé la extracción directa del mensaje sin depender de esa clase.

### Fase 3:
**¿Qué acepté de la respuesta?**

- Acepté que primero revise que velocidadInicial y alturaInicial estén bien antes de llamar al otro servicio, que le pida las cuentas a él sin calcularlas yo y que responda en POST /api/simulador/proyectil.

**¿Qué rechacé y por qué?**

- Revisé que no se usara mal la comparación de decimales ni se metieran cosas que no pedían 


### Registro 4 (Pruebas del simulador 09):

**Chat GPT:**

**Prompt utilizado:**


- Rol: Ayudante que sabe programar en Java con Spring Boot y hacer pruebas automáticas para revisar que todo funcione bien.
- Tarea: Ayúdame a hacer las pruebas automáticas del simulador en el puerto 8081 para la ruta POST /api/simulador/proyectil, simulando el otro servicio dentro de las pruebas para no depender de tenerlo encendido. Haz estas cuatro pruebas y dime cómo comprobar que fallan si yo meto un error a propósito:
- Una prueba de un caso que sí funciona y revise la respuesta completa con tiempoVuelo y alturaMaxima.
- Una prueba con datos malos para ver que responde 400 con SOLICITUD_INVALIDA y que no llame al otro servicio ni una vez.
- Una prueba donde el otro servicio responde 400 y el simulador responde 422 con DATOS_RECHAZADOS y el mismo mensaje.
- Una prueba donde el otro servicio responde 500 o no responde y el simulador responde 503 con PROVEEDOR_NO_DISPONIBLE.
- Contexto: Proyecto en Java con Spring Boot en el paquete com.sena.adso, donde ya tengo el controlador, el servicio, la conexión al otro servicio y el manejo de errores. El simulador no hace las cuentas matemáticas por su cuenta sino que se las pide al otro servicio, y usa BigDecimal para los decimales.
- Ejemplos:
- Datos válidos con velocidadInicial 20 y alturaInicial 1.5 -> responde 200 con tiempoVuelo y alturaMaxima.
- Datos malos como velocidadInicial 0 o alturaInicial -1 -> responde 400 con SOLICITUD_INVALIDA sin llamar al otro servicio.
- El otro servicio responde 400 con un mensaje -> responde 422 con DATOS_RECHAZADOS y el mismo mensaje.
- El otro servicio responde 500 o no responde -> responde 503 con PROVEEDOR_NO_DISPONIBLE.
- Restricciones: No dependas de tener el servicio del compañero encendido ni el del puerto 8090. Usa BigDecimal para comparar números y no uses double, float ni record. No cambies las reglas del proyecto y si toca acomodar algo para probar, avísame primero.
- Formato: Dime en qué ruta y paquete va cada prueba, muéstrame el código claro y explícame qué revisa cada prueba y cómo ver que fallan si meto un error a propósito.

### Fase 1:
¿Qué acepté de la respuesta?
- Acepte las 4 pruebas que me dio para revisar casp valido con 200, datos malos con 400, rechazo con 422 y falla con 500

¿Qué rechacé y por qué?
- El poner la espera de 2 segundos en el contructor de CuadraticaProveedorClient hacia que las pruebas dieran 503 porque tapaba el servidor simulado.  

## 4. Errores o excesos de la IA y cómo los detecté

En este apartado se registran los errores, recomendaciones innecesarias o respuestas incorrectas que generó la inteligencia artificial y cómo pude identificarlos.

| Error o exceso de la IA | ¿Cómo lo detecté? | ¿Qué hice para corregirlo? |
|---|---|---|
|En la clase GlobalExceptionHandler falto la anotacion @RestControllerAdvice | Cuando corri las pruebas de error, me devolvia un cuerpo vacio en lugar de el JSON con error 400 |Agregue la anotacion @RestControllerAdvice y cuando corri otra vez las pruebas ya me devolvia lo que necesitaba |
|Me dijo que usara clases record y cosas que no se piden en el laboratorio como base de datos |Cuando revise la propuesta contra las reglas del contrato |No acepte las sugerencias y como me dio las dos opciones, si usar record o clases tradicionales con getters y setters. Elegi la opcion con clases que se como funcionan |
|Un error fue que me dijo que agregara el tiempo de espera que piden en el contrado del simulador 09 dentro del constructor del cliente |Cuando se ejecutaban las pruebas entonces nos daba como respuesta 503 | Lo solucione creando una clase de configuracion aparte|
 | Al pegar el cliente del simulador me dio error por ObjectMapper  |Cuando el IDE marcó que no reconocía ObjectMapper por la versión del proyecto   |Quité la dependencia de ObjectMapper en ese punto y dejé la lectura/extracción directa del mensaje sin depender de esa clase.  |
## 5. Pruebas

En este apartado explico qué errores introduje intencionalmente en el código o en el funcionamiento del proyecto y qué pruebas permitieron detectarlos.

| Error introducido a propósito | Prueba realizada | Resultado obtenido |
|---|---|---|
|Error 1: Calculo |cambie el modo de redondeo de HALF_UP a DOWN  | fallo la prueba (calcularAreaCirculoConRadioDosDebeRetornarDocePuntoCincuentaYSiete) ya que redondeo en la mitad, mostrando que el resultado obtenido no coincidia con el redondeo hacia arriba|
|Error 2: Desigualdad en los triangulos |Altere la validacion de si un triangulo es valido para que aceptara lados que cuando se sumaran igualaran al tercer lado |Cuando se ejecuto fallo porque en calcularPerimetroTrianguloDegeneradoIgualSumaDebeRetornar400TrianguloImposible no devolvio el error esperado que es "TRIANGULO_IMPOSIBLE" |
|Error 3: Dejar pasar velocidad inicial en cero |Cambié por un momento la regla para que aceptara velocidad inicial en cero en vez de pedir que fuera mayor que cero |Falló la prueba datosInvalidosDebeRetornar400SinLlamarAlProveedor porque no frenó el cero con 400 sino que siguió adelante; al volverlo a dejar bien volvió a pasar |
|Error 4: Cambiar el rechazo de 422 a 400 |Puse temporalmente que cuando el proveedor rechazara devolviera 400 en vez de 422 |Falló la prueba proveedorResponde400DebeRetornar422ConMensajeDelProveedor porque la prueba esperaba 422 y le llegó 400; al regresarlo a 422 pasó normal |
|Error 5: Simular caída o falta de respuesta del servicio proveedor |Envié una petición válida a POST /api/simulador/proyectil en Postman y en pruebas con el servicio proveedor detenido |Respondió 503 con el JSON limpio (PROVEEDOR_NO_DISPONIBLE) y mensaje claro, sin mostrar codigos de error incomprensibles |

## 6. Integración con el compañero

Aquí se registra el proceso de integración del trabajo con el compañero, incluyendo la fecha, la dirección de integración, el resultado y los problemas que se presentaron.

| Fecha | Dirección de integración | Resultado | Problemas presentados |
|---|---|---|---|
|03/12/2026 |Simulador 09 (localhost:8081/api/simulador/proyectil) hacia el servicio del compañero (172.20.10.4:8080) |Quedó funcionando bien: con datos válidos responde normal y cuando meto datos malos responde 400 (Solicitud incorrecta) |Al principio me daba (503) Servidor no disponible porque en IntelliJ seguía puesto --proveedor.url=http://localhost:8090 en los argumentos y eso le ganaba al application.properties.  |
|03/12/2026 |Servicio de geometría plana (172.20.10.3:8080/api/geometria/area y /api/geometria/perimetro) consumido desde el equipo de la compañera |Todo quedó bien la compañera probó el consumo contra el servicio y confirmó que funcionó sin problema |Hubo que ajustar reglas de firewall para dejar pasar la conexión en red y pasarle la IP, el puerto |

## 7. Reflexión: ¿qué haría distinto la próxima vez?

En este último apartado escribo una reflexión personal sobre el uso de la inteligencia artificial durante el desarrollo del proyecto.

**Reflexión:**
Usar la inteligencia artificial por fases y con reglas claras del contrato me ayudó a avanzar con orden sin llenar el proyecto de código innecesario o cosas que no dominaba, como los record. También aprendí a no confiar ciegamente en lo que genera la IA tuve que revisar anotaciones como @RestControllerAdvice, ajustar configuraciones de timeout para las pruebas y resolver fallos de conexión en red y parámetros de ejecución. La próxima vez definiría desde el inicio los casos de prueba de red y error antes de integrar con otro equipo, y verificaría más rápido los argumentos de arranque y las reglas de firewall.
