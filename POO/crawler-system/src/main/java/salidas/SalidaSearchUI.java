package salidas;

import interfaces.Salida;
import modelo.Documento;
import java.util.List;

public class SalidaSearchUI implements Salida {
    @Override
    public void mostrar(List<Documento> documentos) {
        System.out.println("Mostrando " + documentos.size() + " documentos en la UI de búsqueda");
        documentos.forEach(doc -> System.out.println(" - " + doc));
    }
}