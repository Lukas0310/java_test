// This file defines the interface Salida, which requires implementing classes to define the method void mostrar(List<Documento> documentos) for displaying documents in different formats.

package interfaces;

import modelo.Documento;
import java.util.List;

public interface Salida {
    void mostrar(List<Documento> documentos);
}