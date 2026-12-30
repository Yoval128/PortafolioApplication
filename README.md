# Portafolio Dev

## Descripción

Aplicación web de portafolio profesional desarrollada con Java 21 y Spring Boot 4, como proyecto práctico durante mi aprendizaje de desarrollo backend a través de un curso de Udemy.

El objetivo de esta aplicación es presentar y administrar información profesional, como datos personales, habilidades, experiencia laboral, formación académica y proyectos.

Cuenta con una interfaz pública para visualizar el portafolio y un panel de administración que permite gestionar su contenido de manera sencilla.

## Tecnologías utilizadas

- Java 21: lenguaje de programación.
- Spring Boot 4: framework principal para el desarrollo de la aplicación.
- Spring MVC: gestión de solicitudes HTTP y controladores.
- Spring Security: autenticación y autorización de usuarios.
- Spring Data JDBC / JdbcTemplate: acceso y comunicación con la base de datos.
- Thymeleaf: generación de vistas HTML dinámicas.
- PostgreSQL: base de datos relacional.
- Bean Validation: validación de datos de formularios.
- Maven: gestión de dependencias y construcción del proyecto.
- HTML, CSS y JavaScript: desarrollo de la interfaz de usuario.
- Lombok: reducción de código repetitivo.
- Virtual Threads: soporte para tareas concurrentes.

## Funcionalidades

### Portafolio público

- Visualización de información personal.
- Presentación de habilidades y conocimientos.
- Consulta de experiencia laboral.
- Visualización de formación académica.
- Presentación de proyectos realizados.

### Panel de administración

- Administración de información personal.
- Registro, edición y eliminación de experiencia laboral.
- Gestión de formación académica.
- Administración de habilidades.
- Registro y administración de proyectos.
- Carga de imágenes para los proyectos.

### Seguridad y validaciones

- Inicio de sesión para acceder al área administrativa.
- Autenticación y autorización mediante Spring Security.
- Validación de datos en los formularios.
- Manejo personalizado de errores y excepciones.

### API REST

- Exposición de endpoints REST para consultar determinadas secciones del portafolio.
- Separación de controladores web y controladores REST.

## Arquitectura del proyecto

El proyecto utiliza una arquitectura organizada por capas y responsabilidades, buscando mantener un código ordenado, reutilizable y fácil de mantener.

|Paquete|Descripción|
|---|---|
|controller|Gestiona las solicitudes web y la navegación entre vistas.|
|rest|Contiene los controladores que exponen endpoints REST.|
|service|Implementa la lógica de negocio de la aplicación.|
|repository|Gestiona el acceso y las operaciones con la base de datos.|
|model|Contiene las clases que representan los datos de la aplicación.|
|dto|Define los objetos utilizados para transferir información.|
|mapper|Realiza conversiones entre diferentes objetos.|
|config|Contiene las configuraciones generales de la aplicación.|
|exception|Gestiona las excepciones y los errores personalizados.|
|templates|Almacena las vistas HTML desarrolladas con Thymeleaf.|
|static|Contiene archivos CSS, JavaScript e imágenes.|

## Base de datos

La aplicación utiliza PostgreSQL para almacenar la información del portafolio.

El acceso a los datos se realiza mediante JdbcTemplate y repositorios implementados en Java, permitiendo ejecutar consultas SQL y realizar operaciones CRUD:

- Create: crear registros.
- Read: consultar información.
- Update: actualizar registros.
- Delete: eliminar registros.

## Requisitos previos

Para ejecutar el proyecto localmente necesitas tener instalado:

- Java 21 o superior.
- Maven.
- PostgreSQL.
- Git.

## Instalación y ejecución

### 1. Clonar el repositorio

```
git clone https://github.com/Yoval128/PortafolioApplication
```

### 2. Acceder al directorio del proyecto

```
cd PortafolioApplication
```

### 3. Configurar la base de datos

Crea una base de datos en PostgreSQL y configura los datos de conexión en el archivo application.properties o application.yml, según la configuración del proyecto.

Ejemplo de configuración:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/portfolio
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
```

Nota: Se recomienda utilizar variables de entorno para almacenar las credenciales y evitar incluir información sensible directamente en el repositorio.

### 4. Ejecutar la aplicación

Con Maven puedes ejecutar el proyecto utilizando:

```
./mvnw spring-boot:run
```

En Windows:

```
mvnw.cmd spring-boot:run
```

También puedes abrir el proyecto desde un IDE como IntelliJ IDEA y ejecutarlo desde la clase principal de Spring Boot.

## Objetivo y aprendizajes

Este proyecto fue desarrollado como parte de mi proceso de aprendizaje de Java y Spring Boot, tomando como referencia un curso de Udemy.

Durante su desarrollo pude poner en práctica diferentes conceptos del desarrollo backend:

- Desarrollo de aplicaciones web con Spring Boot.
- Organización del código mediante arquitectura por capas.
- Conexión y consultas a bases de datos relacionales.
- Implementación de operaciones CRUD.
- Desarrollo de controladores MVC y endpoints REST.
- Autenticación y autorización con Spring Security.
- Validación de datos mediante Bean Validation.
- Manejo de excepciones personalizadas.
- Uso de Thymeleaf para crear vistas dinámicas.
- Gestión de dependencias con Maven.

El desarrollo de esta aplicación me permitió reforzar mis conocimientos y comprender mejor cómo se estructura y desarrolla una aplicación web utilizando el ecosistema Spring.

## Estado del proyecto

Proyecto desarrollado con fines educativos y de aprendizaje práctico.

---

Desarrollado como parte de mi aprendizaje en Java y Spring Boot.
