package fuentes;

import interfaces.FuenteDatos;
import modelo.Documento;
import java.util.Arrays;
import java.util.List;

public class FuenteWeb implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde Web...");
        return Arrays.asList(
                new Documento("WebDoc1", "Contenido web doc 1", "Web"),
                new Documento("WebDoc2", "Contenido web doc 2", "Web")
        );
    }
}