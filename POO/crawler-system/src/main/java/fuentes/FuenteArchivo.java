package fuentes;

import interfaces.FuenteDatos;
import modelo.Documento;
import java.util.Arrays;
import java.util.List;

public class FuenteArchivo implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde Archivos locales...");
        return Arrays.asList(
                new Documento("Archivo1", "Contenido archivo 1", "Archivo"),
                new Documento("Archivo2", "Contenido archivo 2", "Archivo")
        );
    }
}