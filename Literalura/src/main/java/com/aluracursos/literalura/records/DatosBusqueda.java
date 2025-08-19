import com.fasterxml.jackson.annotation.JsonAlias;
import java.util.List;

public record DatosBusqueda(
        @JsonAlias("results") List<DatosLibro> resultados
) {
}