# practica-mvn-mvc-bd

Aplicación de ejemplo — JavaFX + Maven con patrón MVC y acceso a base de datos MySQL.

Proyecto creado como práctica educativa. Implementa tres módulos principales: Estudiantes, Profesores y Cursos.

## Resumen

Esta aplicación usa JavaFX para la interfaz, FXML para las vistas y un patrón MVC ligero. La persistencia se realiza
mediante DAOs que usan JDBC (MySQL). El punto de entrada es `com.uniajc.mvn.main`.

## Contenido del repositorio

- `pom.xml` — configuración de Maven y dependencias (JavaFX, MySQL Connector/J).
- `config.properties` — propiedades para la conexión JDBC (URL, usuario, contraseña).
- `src/main/java/com/uniajc/mvn/` — código fuente organizado en paquetes:
  - `modelo` — modelos y DAOs (`Estudiante`, `Profesor`, `Curso`, `*DAO`, `ConexionDatabase`).
  - `controlador` — controladores JavaFX (`ControladorPrincipal`, `ControlarEstudiante`, `ControladorProfesor`, `ControladorCurso`).
  - `vista` — clases auxiliares para la UI.
- `src/main/resources/` — archivos FXML y CSS (`VistaGeneral`, `VistaEstudiante`, `VistaProfesor`, `styles.css`).
- `src/main/resources/DB` — Base de datos .sql (`practica_mvc.sql`).

## Requisitos

- JDK 22 (el proyecto está configurado con source/target 22 en `pom.xml`).
- Maven 3.6+.
- MySQL server.
- JavaFX (las dependencias están declaradas en Maven — OpenJFX).

## Dependencias principales en (`pom.xml`)

- `com.mysql:mysql-connector-j:8.0.33` — driver JDBC para MySQL.
- `org.openjfx:javafx-controls` y `org.openjfx:javafx-fxml` — JavaFX.

## Configuración de la base de datos

El archivo `config.properties` se debe crear en la raíz del proyecto junto a `pom.xml`. Modifica estos valores según tu entorno y credenciales de MySQL:

```
URL=jdbc:mysql://localhost:3306/practica_mvc
USERNAME=root
PASSWORD=admin
```

### Esquema (SQL)

DDL para crear la base de datos y las tablas usadas por los DAOs:

```sql
CREATE DATABASE practica_mvc;
USE practica_mvc;

CREATE TABLE estudiante (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  edad INT NOT NULL
);

CREATE TABLE profesor (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  asignatura VARCHAR(100) NOT NULL
);

CREATE TABLE curso (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  codigo INT NOT NULL
);
```

Nota: Los DAOs actuales usan columnas `nombre`, `edad`, `asignatura`, `codigo` e `id` auto-increment en el esquema.


## Cómo compilar y ejecutar

1. Asegúrese de que Java 22 y Maven están instalados y en `PATH`.
2. Configura el archivo config.properties con tus datos.
3. Desde la terminal, compila y ejecuta:

```bash
mvn clean install -U && mvn exec:java
```

## Uso básico

1. Al iniciar la aplicación se carga `VistaGeneral.fxml` y se inicializa `ControladorPrincipal`.
2. Use los formularios para crear y eliminar Estudiantes, Profesores y Cursos.
3. Las tablas se cargan desde la base de datos al iniciar (métodos `listar()` en los DAOs).


