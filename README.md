# Parcial 2 - Programación III

## Alumna

Carina Aranchet

## Descripción

Aplicación desarrollada en Java utilizando JPA (Jakarta Persistence API), Hibernate y H2 Database.

El proyecto implementa un sistema de gestión de Categorías y Productos mediante un menú de consola, permitiendo realizar operaciones ABM (Alta, Baja lógica, Modificación y Listado) sobre ambas entidades.

Además, incorpora una consulta JPQL personalizada para obtener los productos activos pertenecientes a una categoría determinada.

## Tecnologías utilizadas

* Java 21
* Gradle
* JPA (Jakarta Persistence API)
* Hibernate ORM
* H2 Database
* Lombok

## Funcionalidades implementadas

### Categorías

* Alta de categoría
* Modificación de categoría
* Baja lógica de categoría
* Listado de categorías activas

### Productos

* Alta de producto
* Modificación de producto
* Baja lógica de producto
* Listado de productos activos

### Reportes

* Consulta de productos por categoría mediante JPQL

## Estructura del proyecto

* BaseRepository<T>
* CategoriaRepository
* ProductoRepository
* JPAUtil
* Main (menú de consola)

## Instrucciones de ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Esperar la sincronización de Gradle.
3. Verificar que las dependencias se descarguen correctamente.
4. Ejecutar la clase `Main`.
5. Utilizar el menú de consola para gestionar categorías y productos.

## Base de datos

La aplicación utiliza H2 Database en modo archivo, generando automáticamente las tablas mediante Hibernate al ejecutar el proyecto por primera vez.

## Autor

Carina Aranchet
Tecnicatura Universitaria en Programación – UTN
