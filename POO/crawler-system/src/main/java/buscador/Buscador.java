package buscador;

import modelo.Documento;
import java.util.List;

public class Buscador {
    public List<Documento> buscar(String termino, List<Documento> documentos) {
        System.out.println("Buscando término: '" + termino + "' en " + documentos.size() + " documentos...");
        // Simulación: devolvemos los primeros 3
        return documentos.subList(0, Math.min(3, documentos.size()));
    }
}