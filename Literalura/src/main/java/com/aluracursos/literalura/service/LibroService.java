import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;
import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;
    @Autowired
    private AutorRepository autorRepository;

    private final String URL_BASE = "https://gutendex.com/books/";

    public void buscarLibroPorTitulo(String titulo) {
        String url = URL_BASE + "?search=" + titulo.replace(" ", "%20");
        try {
            String json = consumirApi(url);
            ObjectMapper objectMapper = new ObjectMapper();
            DatosBusqueda datosBusqueda = objectMapper.readValue(json, DatosBusqueda.class);

            if (!datosBusqueda.resultados().isEmpty()) {
                DatosLibro datosLibro = datosBusqueda.resultados().get(0);
                guardarLibro(datosLibro);
            } else {
                System.out.println("Libro no encontrado.");
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Ocurrió un error al buscar el libro: " + e.getMessage());
        }
    }

    private String consumirApi(String url) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    private void guardarLibro(DatosLibro datosLibro) {
        Optional<Libro> libroExistente = libroRepository.findByTitulo(datosLibro.titulo());

        if (libroExistente.isPresent()) {
            System.out.println("El libro ya está registrado.");
        } else {
            DatosAutor datosAutor = datosLibro.autor().get(0);
            Autor autor = buscarOcrearAutor(datosAutor);

            Libro libro = new Libro(datosLibro);
            libro.setAutor(autor);
            libroRepository.save(libro);
            System.out.println("Libro guardado exitosamente: " + libro.getTitulo());
        }
    }

    private Autor buscarOcrearAutor(DatosAutor datosAutor) {
        Optional<Autor> autorExistente = autorRepository.findByNombre(datosAutor.nombre());
        if (autorExistente.isPresent()) {
            return autorExistente.get();
        } else {
            return autorRepository.save(new Autor(datosAutor));
        }
    }

    public List<Libro> listarLibrosRegistrados() {
        return libroRepository.findAll();
    }

    public List<Autor> listarAutoresRegistrados() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresVivosPorAno(Integer ano) {
        return autorRepository.buscarAutoresVivosPorAno(ano);
    }

    public List<Libro> listarLibrosPorIdioma(String idioma) {
        return libroRepository.findByIdioma(Idioma.fromString(idioma.toLowerCase()));
    }

    public List<Libro> listarTop10Libros() {
        return libroRepository.findTop10ByNumeroDeDescargas();
    }
}