// This file defines the interface FuenteDatos, which requires implementing classes to define the method List<Documento> obtenerDocumentos() for obtaining documents from various sources.

package interfaces;

import modelo.Documento;
import java.util.List;

public interface FuenteDatos {
    List<Documento> obtenerDocumentos();
}