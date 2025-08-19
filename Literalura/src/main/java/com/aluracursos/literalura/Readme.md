LiterAlura: Explorador de Libros

LiterAlura es una aplicación de consola desarrollada en Java con el framework Spring Boot que permite a los usuarios interactuar con la API de Gutendex para buscar y registrar información de libros y autores. La aplicación utiliza una base de datos PostgreSQL para persistir los datos, lo que permite a los usuarios consultar y gestionar los registros incluso después de reiniciar la aplicación.

Características

    Búsqueda de libros: Busca libros por título en la API de Gutendex.

    Gestión de datos: Registra libros y autores en una base de datos PostgreSQL.

    Prevención de duplicados: Valida si un libro o autor ya existe en la base de datos para evitar registros duplicados.

    Consultas a la base de datos:

        Lista todos los libros registrados.

        Lista todos los autores registrados.

        Filtra autores que estaban vivos en un año específico.

        Filtra libros por idioma.

        Muestra un ranking de los 10 libros más descargados.

Requisitos

Para ejecutar el proyecto, necesitas tener instalado:

    Java 17 o superior

    Maven

    PostgreSQL

    Un IDE como IntelliJ IDEA o Eclipse