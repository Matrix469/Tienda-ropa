

Spring Web:



Para qué sirve: Nos permite crear APIs REST y manejar peticiones HTTP. Incluye el servidor Tomcat embebido.



Spring Data JPA:



Para qué sirve: Es la capa de abstracción para interactuar con bases de datos SQL sin escribir tanto código SQL manual.



PostgreSQL Driver:



Para qué sirve: Es el "traductor" que permite a Java hablar el idioma de tu base de datos PostgreSQL.

loombok

para el manejo de setters y getters

Spring Boot DevTools:



Para qué sirve: Mejora la experiencia de desarrollo (ej. reinicia el servidor automáticamente cuando guardas un cambio).



Lombok (Opcional pero recomendado):



Para qué sirve: Una librería que reduce el código repetitivo (getters, setters, constructores) mediante anotaciones.







## 2.-Conectarnos a nuestra BD



Vamos resources, donde tenedremos las carpetas static, templates y aplication propies, seleccionamos la tercera.



spring.application.name=rh



\# Configuración de la base de datos para Postgres

\# spring.datasource.url=jdbc:postgresql://localhost:5432/rh

\# spring.datasource.username=postgres

\# spring.datasource.password=postgres



\# # Driver de la base de datos

\# spring.datasource.driver-class-name=org.postgresql.Driver



\# # Configuración de JPA

\# spring.jpa.hibernate.ddl-auto=update

\# spring.jpa.show-sql=true

\# spring.jpa.properties.hibernate.format\_sql=true





\# Configuración de la base de datos para MySQL

spring.datasource.url=jdbc:mysql://localhost:3306/recursos\_humanos\_db?createDatabaseIfNotExist=true\&useSSL=false\&serverTimezone=UTC\&allowPublicKeyRetrieval=true

spring.datasource.username=root

spring.datasource.password=matrix469



\# Driver de la base de datos

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver



\# Configuración de JPA

\# spring.jpa.hibernate.ddl-auto=update es para cuando creamos

\# nuestras tablas en la base de datos y este se encarga de crearlas y actualizarlas

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

spring.jpa.properties.hibernate.format\_sql=true

\# Ya no es requerida en la nuevas versiones de spring boot

\#spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect



\# Configurar el patron del Log

\# cuando manejemos el nivel de patron de log lo vamos a hacer a nivel del info

logging.level.root=INFO

\# Configurar el patron del Log para la consola

logging.pattern.console=\[%thread] %-5level %logger{36} - %msg%n



\# Configurar el puerto del servidor a uno diferente al 8080

server.port=1000



\# Desactivamos el banner de spring boot

spring.main.banner-mode=console







Creamos el paquete de servicio.

Dentro de este paquete









🏛️ Parte 1: La Arquitectura del Proyecto (Tus Carpetas)

Hemos construido una arquitectura en Capas. Imagina un restaurante:



1\. 📦 Paquete model (o entity)

Archivo: Empleado.java



¿Qué es? Son los Ingredientes/Moldes.



Función: Representan los datos puros. Aquí no hay lógica, solo atributos (nombre, sueldo) que mapean directamente a las columnas de tu tabla en MySQL.



Anotación Clave: @Entity (Convierte la clase en Tabla).



2\. 🗄️ Paquete repository

Archivo: EmpleadoRepositorio.java (Interfaz)



¿Qué es? Es el Almacenista/Bibliotecario.



Función: Es la única capa que tiene permiso para tocar la base de datos. Se encarga de hacer el trabajo sucio: guardar, buscar, borrar (CRUD).



Anotación Clave: @Repository y extends JpaRepository.



3\. 🧠 Paquete service

Archivos: EmpleadoServicio.java (Interfaz) y EmpleadoServicioImpl.java (Clase).



¿Qué es? Es el Chef/Gerente.



Función: Aquí vive la "Lógica de Negocio". El servicio recibe los ingredientes del controlador, decide qué hacer con ellos (validar, calcular), y le da órdenes al Repositorio.



Anotación Clave: @Service y @Transactional.



Nota: Usaste el patrón Interfaz + Implementación para mantener el código desacoplado y flexible.



4\. 🌐 Paquete controller

Archivo: EmpleadoController.java



¿Qué es? Es el Mesero/Recepción.



Función: Es la cara pública. Recibe los pedidos del cliente (Frontend/Postman), se los pasa al Chef (Servicio) y devuelve el plato terminado (Respuesta JSON) al cliente. Nunca toca la base de datos directamente.



Anotación Clave: @RestController.



📖 Parte 2: Diccionario de Anotaciones y Conceptos

Aquí tienes el desglose técnico de los términos que me pediste, con analogías para que nunca se te olviden.



🎮 Anotaciones de Controlador

@RestController

Definición: Es una combinación de @Controller + @ResponseBody.



¿Qué hace? Le dice a Spring: "Esta clase manejará peticiones web, pero NO devolverá vistas HTML (como una página web antigua), sino que devolverá DATOS puros (JSON)". Es esencial para crear APIs modernas.



@RequestMapping("...")

Definición: El enrutador base.



¿Qué hace? Define la dirección URL "padre" de la clase.



Ejemplo: Si pones @RequestMapping("rh-app/empleados"), todos los métodos de esa clase empezarán por ahí. Es como el código postal del edificio.



@CrossOrigin(value = "http://localhost:3000")

Definición: Permiso de Intercambio de Recursos de Origen Cruzado (CORS).



¿Qué hace? Por seguridad, los navegadores bloquean que una web en el puerto 3000 hable con un servidor en el 8080. Esta anotación es el "Pase de Seguridad" que le dice al navegador: "Tranquilo, conozco al chico del puerto 3000, déjalo pasar".



Ojo: En tu código pusiste hhtp (error de dedo) y puerto 1000. Lo estándar para React es http://localhost:3000.



📦 Manejo de Datos HTTP

ResponseEntity<T>

Concepto: El "Sobre" de la carta.



¿Por qué usarlo? Si devuelves solo un objeto Empleado, Spring asume que todo salió bien (Código 200). Pero, ¿y si quieres decir "No lo encontré" (404) o "Creado con éxito" (201)?



Función: ResponseEntity te permite controlar:



El Cuerpo (los datos del empleado).



El Código de Estado (200, 404, 500).



Los Encabezados (Headers).



Ejemplo: return ResponseEntity.ok(empleado); o return ResponseEntity.notFound().build();



@PathVariable

Traducción: Variable de Ruta.



Uso: Cuando el dato viaja formando parte de la URL.



Escenario: Quieres borrar al empleado 5.



URL: /empleados/5



Código: @DeleteMapping("/{id}") public ... (@PathVariable Long id) -> Aquí id toma el valor 5.



@RequestBody

Traducción: Cuerpo de la Petición.



Uso: Cuando envías un objeto complejo (JSON) dentro del cuerpo del mensaje HTTP.



Escenario: Vas a crear un empleado nuevo. No puedes mandar todos sus datos en la URL. Los empaquetas en un JSON y los metes "dentro" del envío.



Código: Spring toma ese JSON y automáticamente lo convierte en un objeto Java Empleado.









## Instalar React



En la terminal **npm create vite@latest recursos\_humanos\_app -- --template react**





**Borramos el .css y .html index que la carpeta que compartia main.jsx y app.jsx.**



**Vamos a la página oficial de Bootstrap y pegamos en el index.html como metadato y como script**



<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>







Agregamos unas tabla en nuestro nueva carpeta empleados/ListadoEmpleados.jsx



Nos conectaremos a nuestro backen por medio de un libreria que es **Axios npm i axios**



**instalación de un componente**

**npm i react-number-format**





### **Rutas en React**

**Tenemos que descargar ese modulo react-router-dom**

npm i react-router-dom



Piezas clave (v6)

BrowserRouter: habilita el enrutamiento en tu app.



Routes y Route: definen las rutas.



Link: navegación declarativa (sin recargar).



useNavigate: navegación programática (desde código).



useParams: leer parámetros dinámicos (ej. :id).



Outlet: anidar rutas (layouts).



useSearchParams: leer/escribir ?query=...



Nota v6: ya no existe exact; el matching es preciso por defecto.

