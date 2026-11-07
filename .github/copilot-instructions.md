# Instrucciones

- No modifiques el código si no se pide.
- Responde siempre en español.
- Sigue las buenas prácticas de POO, escribe el código de la forma más sencilla posible, soy estudiante y estoy aprendiendo.
- Respetar experto, división lógica (MVP, passive view - server driven UI), herencia, polimorfismo y fachada.
- Mantén el código limpio.
- Se debe trabajar con las clases Commands.java, Command.java, BattleShipBoard.js, CommandDispatcher.js, ConexionNavegador.java y SSECommandDispatcher.js. Estas clases NO PUEDEN MODIFICARSE.
- Cuando se habla de batalla ganada o perdida, se refiera a la máquina.

# Proyecto Batalla Naval - Obligatorio

- Esta es la letra del obligatorio:

- Página 1:

En esta versión de la Batalla Naval el desarrollo se focalizará en:

1. Precarga de información
2. Casos de uso del juego
3. Interfaz web y el componente BattleShipBoard
   a. Objetivo del juego
   Batalla Naval es un juego entre un humano y una máquina. Cada uno tiene una flota de barcos ubicada en un tablero de
   océano que el oponente no puede ver. El humano es el usuario que interactúa con el sistema mientras que la máquina
   decidirá sus acciones automáticamente. La máquina dispone de una táctica de juego para decidir cómo jugar. Ambos
   tienen las mismas reglas, por lo que, en adelante los denominaremos simplemente jugadores.
   El objetivo es hundir todos los barcos del oponente antes de que el oponente hunda los propios.
   b. Océanos
   El jugador dispone de dos océanos en forma de tablero de iguales proporciones. Uno de los océanos se encuentra en
   aguas propias y el otro en aguas enemigas.  
   Cada océano está formado por una matriz de celdas. Cada celda se identifica mediante dos coordenadas:
   • una coordenada vertical, que indica la fila;
   • una coordenada horizontal, que indica la columna.
   Por ejemplo, una celda puede identificarse como: fila 3, columna 5. Las coordenadas comienzan en 0 y en el extremo
   inferior izquierdo, por lo que la primera celda del océano es (0, 0).
   El tamaño del océano es configurable. Por ejemplo, puede ser de 8 filas por 12 columnas.
   c. La flota de barcos

- Página 2:

Cada jugador dispone de una flota compuesta por barcos de diferentes tipos. Cada tipo de barco tiene un nombre y un
tamaño que determina cuantas celdas consecutivas ocupa en el océano. Por ejemplo, un portaaviones ocupa 5 celdas, un
acorazado 4, etc.
Al comenzar una batalla se debe definir la flota con la que se jugará. Por ejemplo, una batalla podría configurarse con:
• 1 Portaaviones
• 3 Acorazados
• 0 Submarinos
Los dos jugadores utilizan la misma configuración de flota durante una batalla.
Cada barco debe ocupar celdas consecutivas del océano y puede colocarse horizontal o verticalmente. Un barco no puede
quedar parcialmente fuera del océano ni ocupar una celda ya ocupada por otro barco. Los barcos tampoco pueden
“tocarse”, es decir, estar ubicados en celdas adyacentes, ni siquiera en forma diagonal.

La posición de los barcos se mantiene oculta para el oponente.
La composición de la flota forma parte de la configuración de la batalla y debe establecerse antes de comenzar a jugar.
d. Desarrollo del juego
Antes de comenzar los disparos, cada jugador posiciona sus barcos en su océano de aguas propias. Una vez posicionada
la flota, comienza la batalla.
Los jugadores se turnan para realizar disparos. Siempre comienza el jugador humano.
e. Rondas
Una ronda se compone típicamente por dos disparos, uno del humano y el otro de la máquina, en ese orden. En caso de
que el disparo del humano ocasione el hundimiento de la flota enemiga, la batalla termina y el disparo de la maquina no
se efectúa.

- Página 3:

En su turno, un jugador selecciona una celda del océano del oponente y efectúa el disparo contra ella.
Por ejemplo: "Disparo a la fila 3, columna 5." El disparo puede producir uno de los siguientes resultados:
Agua
Si en esa celda no hay ningún barco, el disparo es agua. La celda queda marcada para indicar que ya fue disparada.
Impacto
Si en esa celda hay una parte de un barco, el disparo es un impacto. La celda queda marcada como alcanzada. Si
todavía quedan partes del barco sin alcanzar, el barco continúa en juego.
Barco hundido
Si el disparo alcanza la última parte que quedaba sin alcanzar de un barco, el barco queda hundido. La celda queda
marcada como alcanzada y el barco pasa a considerarse hundido. Los barcos hundidos quedan registrados
cronológicamente en la lista de “bajas enemigas”.
f. No se puede disparar dos veces a la misma celda
Una celda que ya fue disparada no puede volver a ser seleccionada, por lo tanto, cada disparo debe dirigirse a una celda
que todavía no haya sido atacada.
g. Fin de la batalla
La batalla termina cuando uno de los jugadores consigue hundir todos los barcos del oponente (la flota). Ese jugador es
el ganador.
No hay posibilidad de empate. Si el ganador fuera el jugador humano (que tuvo el primer turno), la batalla termina allí,
aunque el perdedor haya tenido un disparo menos.

1. Precarga de información

No es necesario implementar una vista de usuario para el mantenimiento de esta información. El sistema deberá tener
precargada la información de modo que, al iniciarse, ya cuente con un conjunto de datos definido. La información que se
debe precargar es:

- Tipos de barcos: nombre y tamaño. Deben incluirse los siguientes tipos de barcos:

Tipo de barco Tamaño
Portaaviones 5 celdas
Acorazado 4 celdas
Crucero 3 celdas
Submarino 2 celdas

- Página 4:

Destructor 1 celda

- Tácticas de juego (para el jugador maquina): nombre. (El sistema debe permitir agregar nuevas tácticas en el futuro).
  Se deben incluir las siguientes tácticas:

o Secuencial: la maquina recorre el océano de izquierda a derecha y de abajo hacia arriba, sin saltear celdas.
Por ejemplo:

o Espiral: esta táctica comienza disparando a una de las celdas centrales del océano. Luego, cada disparo
sigue una trayectoria en espiral expansiva. La espiral sigue su patrón como si el océano fuese cuadrado,
aunque no necesariamente lo sea. Por ejemplo:

o Caza y ataque: la maquina tiene dos modos:
▪ Caza: busca un barco disparando a posiciones aleatorias. Cuando consigue un impacto, cambia
al modo ataque.
▪ Ataque: intenta disparar a las celdas adyacentes al impacto para determinar la orientación del
barco y hundirlo. Cuando consigue hundirlo, vuelve al modo caza.

- Batallas: deberá precargar al menos una batalla valida en cada estado (En preparación -sin barcos posicionados-,
  En combate, Ganada y Perdida). Datos: lugar del combate, táctica de juego del oponente, celdas horizontales, celdas
  verticales, flota (al menos dos barcos de diferente tamaño)

2. Casos de uso del juego

CU01: SALA DE OPERACIONES
Esta la vista principal del juego. Este caso de uso puede ejecutarse múltiples veces en simultaneo en diferentes
sesiones/navegadores y siempre debe mostrar la misma información.

- Página 5:

Flujo normal

Usuario Aplicación

1. Muestra: - Total de batallas ganadas: ## - Total de batallas perdidas: ## - Éxito de la campaña: ##% (porcentaje que refleja las batallas ganadas sobre
   el total de batallas) - Lista de las batallas con los siguientes datos: - Lugar del combate - Dimensiones del océano (ancho x alto) en número de celdas - Estado (En preparación | En combate | Ganada | Perdida) - Integridad de la flota propia (partes sanas / tamaño total) - Integridad de la flota enemiga (partes sanas / tamaño total) - Una opción “Entrar” (botón o link en cada renglón) - Opción para “Iniciar nueva batalla”.
2. Opcionalmente selecciona la
   opción de Iniciar nueva batalla.
3. Ejecuta el CU02: Preparar una nueva batalla
4. Opcionalmente selecciona la
   opción Entrar en una batalla.
5. Ejecuta el CU03: Librar batalla

- Página 6:

CU02: PREPARAR UNA NUEVA BATALLA
Este caso de uso cuenta con dos pasos. En el primero se introducen y validan datos básicos para “Preparar una nueva
batalla”. Si el usuario no logra superar las validaciones, si abandona la vista o si selecciona “Volver a la sala de
operaciones” la información se pierde.
Una vez que se avanza al segundo paso (“Desplegando la flota”), se conserva la situación actual de la nueva batalla. De
este modo, si el usuario abandona la vista o selecciona “Volver a la sala de operaciones”, puede volver a “Entrar” y
continuar con la configuración desde el punto en que la dejó.

Flujo normal

Usuario Aplicación

1. Indica que desea iniciar una
   nueva batalla
2. Solicita completar los siguientes datos: - Lugar del combate: - Nombre - Táctica de juego (despliega las tácticas definidas) - Océano: - Cantidad de celdas horizontales - Cantidad de celdas verticales - Flota:
   Se muestran los tipos de barcos definidos y se permite ingresar una cantidad
   para cada uno de ellos. Mínimo 0, máximo 6. - Muestra el botón “Continuar”

- Página 7:

3. Ingresa los datos requeridos e
   indica la opción Continuar.

4. La batalla es incorporada a la lista en la sala de operaciones con el estado
   “En preparación”.

Muestra: - Los océanos con el título “Desplegando la Flota”, lo cual permite al usuario
ubicar sus barcos en su océano de aguas propias. - El lugar del combate. - La lista de barcos disponibles ordenados por longitud, de mayor a menor. Si
en la configuración de la flota se ingresó una cantidad mayor a 1 en un tipo
de barco, se muestra el nombre del barco tantas veces como esa cantidad.
El primer barco de la lista debe estar siempre seleccionado. - La opción de elegir horizontal o vertical. Horizontal debe estar seleccionado
por defecto. - Mientras haya un elemento en la lista de barcos disponibles, se muestra la
leyenda de acción “Posicione su [Tipo de barco] en forma [Orientación]”. Por
ejemplo “Posicione su destructor en forma vertical”. - Un botón “Librar batalla”. - Un botón “Volver a la sala de operaciones”.

- Página: 8

5. Selecciona (haciendo click)
   una coordenada en el océano de
   aguas propias.
6. - El barco seleccionado es ubicado en el océano con la posición indicada. La
     celda seleccionada corresponde a la proa del barco, es decir, el extremo
     izquierdo (si el barco se coloca horizontalmente) o el extremo inferior (si el
     barco se acomoda verticalmente). - El barco es eliminado de la lista de barcos disponibles y el siguiente
     elemento es seleccionado. La leyenda de acción se actualiza
     adecuadamente. (Si no quedan barcos disponibles para ubicar, la leyenda de acción muestra “Batalla preparada”)
     Los pasos 5 y 6 continúan hasta que todos los barcos están posicionados.
7. Opcionalmente selecciona
   “Volver a la sala de operaciones”
8. Ejecuta el CU01
9. Opcionalmente selecciona
   “Librar batalla”
10. Ejecuta el CU03

Postcondiciones

El océano propio es establecido para la batalla con la disposición de la flota designado por el usuario.
El océano del enemigo es establecido con una distribución aleatoria, pero con las mismas reglas.

Flujos alternativos

3. Si el nombre del lugar de combate no es proporcionado, el sistema asignara un texto aleatorio de 6 caracteres alfabéticos
   en mayúsculas.
4. Si el nombre del lugar de combate ya existe se muestra el mensaje “No se puede librar más de una batalla en el mismo
   lugar, cambie de nombre”.
5. Si alguna cantidad de celdas del océano es menor a 6 o mayor a 12, se indica un error específico.
6. Si se ingresan más de 6 unidades de un tipo de embarcación, se indica un error específico.
7. Si todos los tipos de naves tienen 0 unidades, se indica un error específico.
8. Si el tamaño de la flota no entra en el océano, se indica un error específico. Para eso, el sistema debe validar que la
   densidad de ocupación de un océano sea menor al 25%, es decir, los barcos colocados ocupan menos de la cuarta parte de las celdas disponibles.

𝑎𝑛𝑡𝑖𝑑𝑎𝑑 𝑑𝑒 𝑐𝑒𝑙𝑑𝑎𝑠 𝑑𝑒 𝑙𝑎 𝑓𝑙𝑜𝑡𝑎 / 𝑐𝑎𝑛𝑡𝑖𝑑𝑎𝑑 𝑑𝑒 𝑐𝑒𝑙𝑑𝑎𝑠 𝑑𝑒𝑙 océano < 0.25

5. Si el barco no puede ser ubicado en el océano, se indica un error y se ignora el intento. Un barco no puede ser ubicado
   en el océano de aguas propias, si se da alguna de las siguientes condiciones: - Parte del barco cae fuera de los límites del océano. - Parte del barco colisiona (se superpone) con un barco ya ubicado. - Parte del barco toca al menos una celda con un barco ya ubicado. (Siempre debe haber una celda con agua entre dos barcos).
6. Si el usuario interactúa con el océano de aguas enemigas durante este caso de uso, se muestra el mensaje “No puede ubicar barcos en aguas enemigas”
7. Si el usuario intenta librar batalla antes de posicionar todos sus barcos, se muestra el mensaje “Debe posicionar todos
   sus barcos primero”.

CU03: LIBRAR BATALLA

- Página 9:

Las batallas que se encuentran en combate se desarrollan en una serie de rondas hasta que una de las flotas es hundida.
En cada ronda, el jugador humano realiza un disparo. Si ese disparo no provoca que la batalla termine con la victoria del
jugador, la máquina realiza inmediatamente su propio disparo como respuesta.

Desde el punto de vista del jugador, ambos disparos y sus respectivos efectos forman una única operación atómica: la
ronda se completa íntegramente y no puede ser dividida ni interrumpida entre ambos disparos. Por ejemplo, al hacer clic
sobre una celda de las aguas enemigas, el jugador verá inmediatamente los dos disparos correspondientes a esa ronda:
primero el suyo y, a continuación, el de la máquina.

Nota: este caso de uso no solo se ejecuta para batallas en combate, en donde ocurren rondas de disparos, también se
puede acceder a esta vista para ver batallas ya ganadas o perdidas.

Flujo normal

Usuario Aplicación

1.  Muestra: - El nombre del lugar de la batalla - El numero de ronda (comenzando con 1 e incrementándose cada
    vez que toca el turno al humano) - El estado de la batalla. - Los océanos con el siguiente contenido:

- Página 10:
  - La disposición de barcos en aguas propias. - Los disparos efectuados (si hubiera) indicando si fueron agua o
    impacto tanto en aguas propias como enemigas. - La lista de bajas enemigas en formato “{#} {#} {#}…” donde cada
    elemento entre llaves representa un barco hundido y el valor #
    corresponde al tamaño de este. La lista se debe mostrar en la misma
    secuencia en que fueron hundidos (cronológicamente) - Un botón “Volver a la sala de operaciones”

2. Selecciona (haciendo click) una
   coordenada en el océano de “Aguas
   enemigas”
3. La celda es marcada como “agua” o “impacto” según corresponda.
   Si un barco es hundido, se agrega a la lista de “Bajas enemigas”.
   Si la flota enemiga es hundida, fin de la batalla.
4. Siguiendo la táctica de juego configurada, el oponente realiza su
   correspondiente disparo, que es reflejado en el océano de “Aguas
   propias”
   Si la flota propia es hundida, fin de la batalla.
   Esta secuencia se repite hasta que una flota es completamente hundida.
5. Opcionalmente selecciona “Volver a la
   sala de operaciones”
6. La batalla se pausa en la situación actual y se ejecuta el CU01.

Postcondiciones

- En el campo de “Estado de la batalla” se muestra la leyenda “Ganada” o “Perdida” según corresponda. - Idénticamente, en la sala de operaciones la batalla pasa a estado “Ganada” o “Perdida”. - Si la batalla fue perdida, se revelan las celdas de los barcos o fragmentos de barcos que no fueron descubiertos en las
  aguas enemigas.

Flujos alternativos

2. Si el jugador intenta seleccionar una celda de su océano de aguas amigas, se indica error y la acción se ignora.
3. Si el jugador selecciona una celda que ya disparo anteriormente, se indica error y la acción se ignora.

Nota: las posibles omisiones, ambigüedades o contradicciones que surjan del estudio de los requerimientos
detallados en este documento serán analizadas y corregidas en clase durante el curso.

3. Interfaz web y el componente BattleShipBoard
   Las imágenes de interfaces de usuario de este documento son presentadas solo a los efectos de la comprensión del caso
   de uso. El diseño de la vista debe contener todos los elementos especificados en las pantallas de ejemplo y cumplir
   funcionalmente con lo especificado en el caso de uso correspondiente.

La aplicación debe ser anónima y multiusuario. No se requiere autenticación para acceder. Múltiples sesiones
independientes, por ejemplo, desde diferentes navegadores o perfiles de navegación privada (modo incógnito), deben
poder acceder simultáneamente a la aplicación. Todas las sesiones deben visualizar la misma información en la Sala de
Operaciones. Los usuarios podrán ingresar a cualquiera de las batallas disponibles e interactuar con ellas. Los cambios

- Página 11:

producidos por un usuario deberán reflejarse automáticamente en las demás sesiones que estén visualizando la misma
batalla, sin necesidad de recargar la página.

Requerimiento de la interfaz web:

- La integración de las vistas con los presentadores debe utilizar la biblioteca CommandDispatcher.js
  provista durante el curso. - También debe utilizar obligatoriamente el componente de batalla naval BattleShipBoard.js provisto por
  el curso. - No está permitido alterar las librerías JavaScript de estos componentes. - La vista de la Sala de Operaciones debe ser accesible directamente desde la ruta raíz (/) de la aplicación, sin
  requerir segmentos adicionales en la URL. Por ejemplo: http://localhost:8080/ - No se requiere autenticación ni autorización para acceder a la Batalla Naval. - La aplicación debe soportar que haya múltiples navegadores accediendo simultáneamente a la Sala de Operaciones
  y a las batallas. Si dos o más navegadores acceden simultáneamente a la misma batalla, el primer disparo registrado
  en cada ronda tendrá precedencia y será el que determine el resultado de dicha ronda. - La implementación de la interfaz de usuario debe permitir testear todos los cursos alternativos especificados en los
  casos de uso. Todos los botones/links/controles visuales deben estar habilitados todo el tiempo. Cuando una
  acción no sea válida, el sistema deberá informar el error correspondiente y no ejecutar la acción. - La información de todas las vistas debe obligatoriamente actualizarse de manera automática, sin necesidad de que
  el usuario indique que desea actualizar la información. - La implementación realizada no podrá recargar la página durante toda la ejecución del caso de uso.

Requerimientos de la entrega

o El equipo de obligatorio deberá dar acceso al docente del curso como colaborador con permisos de lectura al repositorio
PRIVADO de su obligatorio en GitHub y trabajar en ese repositorio desde el inicio de la implementación. El nombre del
repositorio debe seguir esta nomenclatura: DA-2026Agosto-[Grupo]-[NroEst1]-[NroEst2]. Esto
deberá realizarse como máximo hasta los 15 días posteriores a la publicación de esta letra.
o Se pide entregar un UNICO ZIP que contenga:
● Código completo de la implementación del sistema en Java con interfaz de usuario web, utilizando Maven, Springboot
en el servidor y HTML + JavaScript + css en el cliente, cumpliendo con todos los requerimientos funcionales y de diseño
solicitados.
● 2 diagramas de clases en formato .asta (ASTAH):  
• Un diagrama de clases conceptual modelando el dominio del problema.
• Un diagrama de clases de diseño (o más de uno si lo considera apropiado) que incluya a todas las entidades que
participan en la solución (modelo, vistas y presentadores). No es obligatorio agregar los atributos y los métodos al
diagrama de diseño.
● Un único PDF que incluya:
o Portada: Identificación de integrantes del equipo (foto, numero de estudiante y nombre), grupo y docente.
o Autoevaluación de errores: Descripción breve de aquellos requerimientos funcionales o de diseño que faltan o no
funcionan correctamente y/o pueden ser mejorados (si los hubiese). En caso de que no detecte nada de lo
mencionado anteriormente indicarlo explícitamente.

Requerimientos de diseño

- Página 12:

- Maximizar la modularidad y claridad del código. Para esto utilice el indicador que dice que ningún método debería tener más
  código que el que se puede visualizar en una pantalla. - Evitar la duplicación de código y métodos o porciones de código que realizan la misma tarea. - División física de las clases en paquetes. - División lógica en Modelo Vista Presentador. - Uso del patrón de diseño “Fachada”. - Aplicar el principio Experto. - Utilizar polimorfismo y los patrones que lo implementan donde corresponda. - Utilizar manejo de excepciones.

Distribución del puntaje

Concepto Pts.
Diagrama conceptual de domino 1
Diagrama de diseño 2
División lógica MVP (Passive View – Server Driven UI) 5
Experto 9
Fachada y arquitectura 2
Observador y manejo de eventos 4
Manejo de excepciones 3
Polimorfismo 9
Total: 35

Nota: de la tabla anterior serán los otorgados puntajes máximos si se cumplen los conceptos para todos los casos de usos
definidos y a su vez estén completamente implementados a nivel funcional.

Que la solución sea solo funcionalmente correcta no implica que el obligatorio este correcto pues lo que se evalúa es la
correcta aplicación de los conceptos, principios y patrones de diseño indicados. Si la solución realiza una implementación
parcial a nivel funcional de los casos de uso solicitados se restarán los puntos que correspondan en cada caso de uso.

En caso de que la solución presentada aplique otros patrones o principios no vistos hasta el momento en clase o utilice
elementos del lenguaje no vistos en clase no formarán parte de la evaluación, y deberá asegurarse de que su aplicación no
viole los puntos anteriores.

Defensa

La defensa del trabajo intenta:

● Evaluar el conocimiento general de los integrantes del grupo sobre la solución propuesta. Todos los integrantes deben
conocer toda la solución.  
● Evaluar el aporte individual al trabajo por parte de cada uno de los integrantes del equipo.
● El mecanismo de defensa se determinará al momento de la entrega, pudiendo ser el mismo escrito o en el laboratorio.
En ambos casos se verificará el aporte al trabajo de ambos integrantes.
