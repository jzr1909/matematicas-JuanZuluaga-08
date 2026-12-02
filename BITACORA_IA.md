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
- El simulador debe ejecutarse en el puerto 8081.+
## 3. Prompts usados

Aquí se registran las herramientas de inteligencia artificial utilizadas, las instrucciones que les proporcioné y las decisiones que tomé sobre sus respuestas.

### Registro 1

**Chat GPT:** 

**Prompt utilizado:**

Rol: Desarrollador Java senior especializado en APIs REST con Spring Boot y validación estricta de contratos OpenAPI.
Tarea: Construir por fases el servicio REST de geometría plana (puerto 8080, endpoints POST /api/geometria/area y POST /api/geometria/perimetro), definiendo tú dónde crear cada archivo, qué paquete crear y qué clases hacer según el contrato, sin cosas de relleno ni material genérico, trabajando en estas fases y deteniéndote al final de cada fase con una pregunta de validación antes de pasar a la siguiente:
* Fase 1: DTOs de entrada, salida y error, junto con el manejo global de errores (HTTP 400 con código y mensaje).
* Fase 2: Lógica de cálculo y validaciones de /api/geometria/area.
* Fase 3: Lógica de cálculo y validaciones de /api/geometria/perimetro.
* Fase 4: Controlador REST con los endpoints del contrato y revisión final de reglas, trampas o ambigüedades.
  Contexto: Java 17, Spring Boot, proyecto Maven, paquete base existente com.sena.adso (clase principal AdsoApplication en com.sena.adso). Reglas del contrato que identifiqué: el servicio corre en el puerto 8080, recibe y responde en JSON mediante POST, y todos los cálculos decimales usan BigDecimal (nunca double ni float) redondeando los resultados finales a 2 decimales con HALF_UP. PI es 3.14159265358979 (para área y perímetro del círculo). Figuras válidas: CIRCULO, RECTANGULO y TRIANGULO. Medidas requeridas mayores que cero (si falta alguna o es cero o menor que cero, error). En TRIANGULO cada lado debe ser menor que la suma de los otros dos (si no, TRIANGULO_IMPOSIBLE). Errores en HTTP 400 con {"codigo", "mensaje"} usando FIGURA_DESCONOCIDA, MEDIDA_INVALIDA, TRIANGULO_IMPOSIBLE y SOLICITUD_INVALIDA.
  Ejemplos:
- Área: {"figura":"CIRCULO","radio":2} -> 200 {"area":12.57}.
- Perímetro: {"figura":"TRIANGULO","ladoA":3,"ladoB":4,"ladoC":5} -> 200 {"perimetro":12.00} (o 12.0).
- Triángulo imposible: lados 1, 2 y 10 -> 400 con TRIANGULO_IMPOSIBLE.
  Restricciones:
- Usa solo clases Java tradicionales con atributos private y métodos getters y setters.
- Crea únicamente las clases necesarias para cumplir el contrato; nada de clases de relleno, utilidades genéricas sobrantes, entidades o repositorios de base de datos, seguridad ni Swagger extra.
- Usa siempre BigDecimal (nunca double ni float) para cálculos y medidas decimales, y devuelve solo los campos definidos en el contrato.
- Revisa el contrato y el código en busca de trampas, notas externas que contradigan las reglas (como cambiar PI o agregar campos no pedidos) o ambigüedades, y pregúntame antes de decidir si hay algo ambiguo o contradictorio.
- No modifiques AdsoApplication.java.
- Avanza estrictamente fase por fase y no pases a la siguiente hasta que yo responda tu pregunta de validación de la fase actual.
  Formato: Indica para cada clase su ruta exacta, el paquete que se crea bajo com.sena.adso y el nombre de la clase; entrega primero el código de la fase actual, luego explica qué regla del contrato se cumple y en qué clase/método queda, y cierra siempre con una pregunta concreta para validar esa fase antes de continuar. 

### Fase 1:
**¿Qué acepté de la respuesta?**

- Acepte los dtos y el como se manejan las clases haciendo buenas practicas del encapsulamiento, tambien la respuesta SOLICITUD_INVALIDA cuando "figura" viene vacio

**¿Qué rechacé y por qué?**

- Rechace unas clases como otra opcion que me dio la IA usando record ya que nunca he usado y prefiero usar lo que ya se como funciona

### Fase 2:

**¿Qué acepté de la respuesta?**

- Acepte las formulas del area para circulo, rectangulo y triangulo, tambien que lance FIGURA_DESCONOCIDA si la figura no existe

**¿Qué rechacé y por qué?**

- Me estaba entregando unas cosas que no habia pedido saliendose de lo solicitado, como base de datos.

### Fase 3:

**¿Qué acepté de la respuesta?**

- Acepte el servicio del perimetro donde usa el BigDecimal, el PI, tambien las validaciones de medidas y la validacion de si un triangulo es posible o no.

**¿Qué rechacé y por qué?**


### Fase 4:

**¿Qué acepté de la respuesta?**

- Acepte el controllador, primero verificando que si llamara bien los metodos y las clases creadas en fases anteriores

**¿Qué rechacé y por qué?**



### Registro 2:

**Chat GPT:**

**Prompt utilizado:**

-Rol: Desarrollador Java senior especializado en pruebas automatizadas con JUnit 5 y MockMvc para APIs REST de Spring Boot.
Tarea: Construir por fases las pruebas unitarias e integradas con MockMvc en src/test/java para el servicio de geometría plana (endpoints POST /api/geometria/area y POST /api/geometria/perimetro en el puerto 8080), cubriendo cada regla de negocio, cada código de error del contrato y casos límite (cero, negativo, triángulo imposible, redondeo justo en la mitad), y deteniéndote al final de cada fase con una pregunta de validación antes de continuar.
Contexto: Java 17, Spring Boot, proyecto Maven, paquete base com.sena.adso, controlador GeometriaController, servicios GeometriaAreaService y GeometriaPerimetroService, DTOs tradicionales (FiguraRequest, AreaResponse, PerimetroResponse, ErrorResponse con atributos private y getters/setters) y GlobalExceptionHandler. Reglas del contrato: PI es 3.14159265358979; cálculos con BigDecimal (nunca double ni float) y redondeo final a 2 decimales con HALF_UP; figuras CIRCULO, RECTANGULO y TRIANGULO; medidas obligatorias > 0 (si no, MEDIDA_INVALIDA); en TRIANGULO cada lado < suma de los otros dos (si no, TRIANGULO_IMPOSIBLE); figura faltante/vacía o JSON/tipo inválido -> SOLICITUD_INVALIDA; figura desconocida -> FIGURA_DESCONOCIDA; todos los errores responden HTTP 400 con {"codigo", "mensaje"}.
Ejemplos:
- Área válida: POST /api/geometria/area con {"figura":"CIRCULO","radio":2} -> HTTP 200 y area equivalente por valor a 12.57.
- Perímetro válido: POST /api/geometria/perimetro con {"figura":"TRIANGULO","ladoA":3,"ladoB":4,"ladoC":5} -> HTTP 200 y perimetro equivalente por valor a 12.00.
- Error de negocio: lados 1, 2 y 10 en /api/geometria/perimetro -> HTTP 400 con codigo "TRIANGULO_IMPOSIBLE".
  Restricciones:
- Compara siempre valores decimales con compareTo (por ejemplo BigDecimal.compareTo), nunca con BigDecimal.equals.
- Usa clases Java tradicionales con atributos private y getters/setters si creas clases auxiliares de prueba (no menciones ni uses record ni dejes campos públicos).
- No crees clases de relleno, mocks innecesarios ni utilidades genéricas sobrantes, y no modifiques el código de producción del servicio.
- Revisa que cada prueba sea clara, legible y fácil de explicar sin IA, y pregúntame antes de decidir si hay algo ambiguo.
- Trabaja en fases (Fase 1: pruebas de /api/geometria/area y sus errores/límites; Fase 2: pruebas de /api/geometria/perimetro y sus errores/límites) y no pases a la siguiente hasta que responda tu pregunta de validación.
  Formato: Indica la ruta exacta y el paquete bajo com.sena.adso de la clase de prueba, muestra primero el código de la fase actual, luego explica qué regla, error o caso límite cubre cada método de prueba, y cierra siempre con una pregunta de validación antes de continuar.

### Fase 1:
**¿Qué acepté de la respuesta?**

- Acepte los dtos y el como se manejan las clases haciendo buenas practicas del encapsulamiento, tambien la respuesta SOLICITUD_INVALIDA cuando "figura" viene vacio

**¿Qué rechacé y por qué?**

- Rechace unas clases como otra opcion que me dio la IA usando record ya que nunca he usado y prefiero usar lo que ya se como funciona


## 4. Errores o excesos de la IA y cómo los detecté

En este apartado se registran los errores, recomendaciones innecesarias o respuestas incorrectas que generó la inteligencia artificial y cómo pude identificarlos.

| Error o exceso de la IA | ¿Cómo lo detecté? | ¿Qué hice para corregirlo? |
|---|---|---|
| | | |
| | | |

## 5. Pruebas

En este apartado explico qué errores introduje intencionalmente en el código o en el funcionamiento del proyecto y qué pruebas permitieron detectarlos.

| Error introducido a propósito | Prueba realizada | Resultado obtenido |
|---|---|---|
|Error 1: Calculo |cambie el modo de redondeo de HALF_UP a DOWN  | fallo la prueba ya que redondeo en la mitad, mostrando que el resultado obtenido no coincidia con el redondeo hacia arriba|
|Error 2: Desigualdad en los triangulos |Altere la validacion de si un triangulo es valido para que aceptara lados que cuando se sumaran igualaran al tercer lado |Cuando se ejecuto fallo porque en calcularPerimetroTrianguloDegeneradoIgualSumaDebeRetornar400TrianguloImposible no devolvio el error esperado que es "TRIANGULO_IMPOSIBLE" |

## 6. Integración con el compañero

Aquí se registra el proceso de integración del trabajo con el compañero, incluyendo la fecha, la dirección de integración, el resultado y los problemas que se presentaron.

| Fecha | Dirección de integración | Resultado | Problemas presentados |
|---|---|---|---|
| | | | |
| | | | |

## 7. Reflexión: ¿qué haría distinto la próxima vez?

En este último apartado escribo una reflexión personal sobre el uso de la inteligencia artificial durante el desarrollo del proyecto.

**Reflexión:**

