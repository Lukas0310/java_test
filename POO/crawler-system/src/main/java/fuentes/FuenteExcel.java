package fuentes;

import interfaces.FuenteDatos;
import modelo.Documento;
import java.util.Arrays;
import java.util.List;

public class FuenteExcel implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde archivo Excel...");
        return Arrays.asList(
                new Documento("ExcelDoc1", "Contenido excel doc 1", "Excel"),
                new Documento("ExcelDoc2", "Contenido excel doc 2", "Excel")
        );
    }
}