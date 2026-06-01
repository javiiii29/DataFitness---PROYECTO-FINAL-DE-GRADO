MANUAL DE USUARIO DATAFITNES 
Este manual de usuario tiene como objetivo servir de guía práctica para el uso y 
manejo de la aplicación móvil DataFitness. A través de este documento, se 
detallan paso a paso los flujos lógicos, las interfaces y las distintas 
funcionalidades transaccionales y comunitarias que ofrece la plataforma para 
optimizar el seguimiento deportivo del usuario. 
La aplicación ha sido diseñada con un enfoque intuitivo y limpio, permitiendo que 
cualquier deportista, independientemente de su nivel de experiencia técnica, 
pueda registrar sus sesiones de entrenamiento en tiempo real, interactuar con la 
comunidad local y consultar su progreso analítico sin complicaciones. A lo largo 
de las siguientes secciones, se explican de forma visual y estructurada las pautas 
operativas desde el primer acceso al sistema hasta el uso avanzado de sus 
módulos principales. 
PREINSTALACIÓN DE LA APLICACIÓN 
Para que la aplicación este conectada a la base de datos de MySQL se necesitan 
hacer una serie de pasos básicos con la aplicación de XAMPP, se tendrá que 
añadir el archivo api.php en la carpeta htdocs, a continuación, los pasos: 
Pulsar en la carpeta “Explorer” 
Ahora entraremos en la carpeta “htdocs” 
Dentro de esta carpeta crearemos una llamada “datafitness”  
Por último, dentro de esta carpeta adjuntaremos el archivo api.php 
Junto a la carpeta del programa se adjuntará el archivo build.gradle y 
libs.versions.toml para evitar errores de compilación o en caso de dudas poder 
recurrir a estos  
1. LOGIN 
Lo primero que veremos tras abrir la app será la pestaña de login:  
Si ya tienes una cuenta creada: Introduce tu correo electrónico y tu contraseña en 
los campos de texto que aparecen en pantalla. Una vez rellenados, pulsa el botón 
principal de "Iniciar sesión" para acceder directamente al panel de la aplicación 
Si no tienes cuenta todavía: No intentes rellenar los campos de texto. Dirígete 
directamente a la parte inferior de la pantalla, busca el texto que dice “¿No tienes 
cuenta? Regístrate” (justo debajo del botón de Iniciar sesión) y pulsa sobre él para 
que la app te abra el formulario de registro. 
2. REGISTRO 
Después de indicarle al sistema que el usuario no tiene cuenta esta le llevará a la 
pantalla de registro donde tendrá que poner una serie de datos tanto personales 
como corporales. En caso de haberse equivocado, el usuario puede volver hacia la 
pantalla del login a través de los botones inferiores del teléfono 
3. PANTALLA DE EVENTOS 
Después de hacer el proceso de login o de registro exitosamente, la aplicación nos 
llevara predeterminadamente a la pantalla de los eventos. 
En esta pantalla tendremos varias opciones las cuales vamos a ver 
individualmente  
Lo primero será el uso del menú de navegación donde podremos ir hacia la 
pantalla de entrenamientos o la pantalla del perfil (La pantalla de eventos no la 
incluyo porque el usuario ya estaría en ella). Este menú lo veremos siempre que 
estemos tanto en la pantalla principal de los entrenamientos como en la pantalla 
del perfil y se podrá navegar perfectamente entre ellos. 
3.1. 
PANTALLA CREAR EVENTO 
Esta es una de las salidas que tiene la pantalla de eventos, el cual nos permitirá 
publicar un evento en la pantalla principal de estos, para ello se necesitaran los 
datos del evento el cual se quiere crear. 
3.2. 
VER EVENTO 
En caso de que en la pantalla principal se pulse en 
uno de los eventos mostrados (si los hay) 
entraríamos en esta pantalla para ver todos los 
detalles del evento donde si el evento no es 
nuestro, la aplicación nos da la opción de 
apuntarse en este evento. Si el evento fuese nuestro 
como vemos en pantalla no nos dejaría apuntarnos 
dado a que se da por hecho de que el organizador 
va a asistir a ese evento. 
4. PERFIL 
La pantalla del perfil tiene un objetivo meramente visual e informativo para 
mostrar los datos principales del usuario: 
En esta pantalla el usuario podrá ver los sus datos principales como su nombre y 
su correo electrónico, además debajo de estos tenemos los entrenamientos y los 
eventos que el usuario ha creado, también el usuario podrá ver sus últimos 5 
entrenamientos como una forma resumida del historial (que veremos más 
adelante) 
4.1. 
CERRAR SESION  
El usuario durante su experiencia en la aplicación puede querer cambiar de 
cuenta, simplemente cerrar sesión, que se meta otro usuario desde el mismo 
dispositivo, etc. Por lo que arriba en la izquierda de la pantalla del perfil tenemos la 
opción de cerrar sesión  
Donde al pulsar nos saldra un mensaje para verificar que el usuario quiere cerrar 
la sesion o solamente ha pulsado sin querer  
Si el usuario ha elegido cerrar la sesión, la aplicación le llevará a la pantalla 
anteriormente explicada del login donde podrá crear otro usuario o introducirse a 
la aplicación con otra cuenta 
5. ENTRENAMIENTO 
Esta es la pantalla principal si lo que quiere el usuario es registrar sus 
entrenamientos. En esta pantalla tendremos varias funcionalidades, empezando 
por arriba tenemos el botón para crear un entrenamiento y debajo de este 
tenemos la función para empezar un entrenamiento, el apartado para ver el 
historial de entrenamientos, estas tres últimas funcionalidades las vamos a ver en 
los siguientes puntos. Y por último tenemos la actividad semanal la cual servirá 
para que el usuario vea los días de la semana que ha ido a hacer su ejercicio físico  
5.1. 
CREAR ENTRENAMIENTO 
Después de darle al botón de “EMPEZAR ENTRENAMIENTO” nos llevara a la 
siguiente pantalla: 
En esta pantalla el usuario podrá ponerle un nombre al 
entrenamiento y registrar las series de dos formas las cuales 
veremos a continuación. Cuando estas estén registradas se 
añadirán en la lista de series 
5.1.1 REGISTRAR SERIE 
Aqui el usuario podrá registrar su serie donde tendrá que 
rellenar una serie de datos, los cuales se pueden rellenar 
rápidamente. 
5.1.2. REUSAR SERIE  
En caso de que el usuario no le apetezca o quiera registrar una serie que ya ha 
hecho en otras ocasiones puede reutilizarla pulsando el botón de reutilizar serie: 
Al pulsar el botón si el usuario tuviese hecha alguna serie ya registrada le saldrá un 
cuadro de dialogo donde le mostrara esas series, en caso de que el usuario no 
tuviese series registradas, se lo hará saber al usuario. 
5.2. 
AÑADIR DESCRIPCION O SENSACIONES Y GUARDAR ENTRENAMIENTO 
Continuando con el punto 5.1, si el usuario desliza esa misma pantalla se 
encontrará con un campo de texto donde el usuario puede poner sus sensaciones 
o describir su entrenamiento opcionalmente, y debajo tenemos el botón para 
guardar el entrenamiento.  
Un punto muy importante es que para que el entrenamiento se guarde 
correctamente tiene que haber al menos 1 serie registrada, sino este no se 
mostrará ni contará para funcionalidades como la actividad semanal o el historial 
6. HISTORIAL DE ENTRENAMIENTOS 
El historial le sirve al usuario para ver sus entrenamientos pasados, estos 
mostraran los detalles básicos de la actividad física, una funcionalidad importante 
para el usuario es que se pueda observar el tiempo total que esta entrenando 
entre el ejercicio y el descanso postejercicio así el deportista puede juzgar por si 
mismo el tiempo que puede llegar a ahorrar o perder 
También el usuario tiene la opción de borrar el entrenamiento en cualquier 
momento si este quisiese o lo necesitase  
Si el usuario necesitase ver que series habría hecho en ese entrenamiento valdría 
con pulsar ese entrenamiento donde aparecerá un cuadro de dialogo donde 
veremos esas series  
7. EMPEZAR ENTRENAMIENTO 
Esta función trata de coger las series de otro entrenamiento elegido previamente 
por el usuario. 
El deportista ira marcando las series en función de las que complete a través del 
checkbox, también, como en crear entrenamiento el usuario también podrá 
añadirle un nombre y una descripción 
