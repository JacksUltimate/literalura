import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List;

@SpringBootApplication
public class Principal implements CommandLineRunner {

    @Autowired
    private LibroService servicio;

    private Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        SpringApplication.run(Principal.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        mostrarMenu();
    }

    private void mostrarMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ----------- BIENVENIDO A LITERALURA -----------
                    1- Buscar libro por titulo
                    2- Listar libros registrados
                    3- Listar autores registrados
                    4- Listar autores vivos en un determinado año
                    5- Listar libros por idioma
                    6- Listar los 10 libros más descargados
                    0- Salir
                    -----------------------------------------------
                    """;

            try {
                System.out.println(menu);
                System.out.print("Elige una opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        buscarLibroPorTitulo();
                        break;
                    case 2:
                        listarLibrosRegistrados();
                        break;
                    case 3:
                        listarAutoresRegistrados();
                        break;
                    case 4:
                        listarAutoresVivosPorAno();
                        break;
                    case 5:
                        listarLibrosPorIdioma();
                        break;
                    case 6:
                        listarTop10Libros();
                        break;
                    case 0:
                        System.out.println("Saliendo de la aplicación...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                teclado.nextLine(); // Limpiar el buffer del scanner
                opcion = -1;
            }
        }
    }

    private void buscarLibroPorTitulo() {
        System.out.print("Escribe el titulo del libro que quieres buscar: ");
        var titulo = teclado.nextLine();
        servicio.buscarLibroPorTitulo(titulo);
    }

    private void listarLibrosRegistrados() {
        List<Libro> libros = servicio.listarLibrosRegistrados();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = servicio.listarAutoresRegistrados();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    private void listarAutoresVivosPorAno() {
        try {
            System.out.print("Escribe el año: ");
            var ano = teclado.nextInt();
            teclado.nextLine(); // Consumir el salto de línea
            List<Autor> autores = servicio.listarAutoresVivosPorAno(ano);
            if (autores.isEmpty()) {
                System.out.println("No hay autores vivos en ese año.");
            } else {
                autores.forEach(System.out::println);
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, ingresa un año válido.");
            teclado.nextLine();
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.print("Escribe el idioma (es, en, fr, pt): ");
        var idioma = teclado.nextLine();
        List<Libro> libros = servicio.listarLibrosPorIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("No hay libros en ese idioma.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private void listarTop10Libros() {
        List<Libro> libros = servicio.listarTop10Libros();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            libros.forEach(System.out::println);
        }
    }
}