import buscador.Buscador;
import fuentes.*;
import interfaces.FuenteDatos;
import interfaces.Salida;
import modelo.Documento;
import salidas.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {

        // 1. Instanciamos fuentes de datos
        List<FuenteDatos> fuentes = Arrays.asList(
                new FuenteArchivo(),
                new FuenteWeb(),
                new FuenteExcel()
        );

        // 2. Obtenemos todos los documentos
        List<Documento> documentos = new ArrayList<>();
        for (FuenteDatos fuente : fuentes) {
            documentos.addAll(fuente.obtenerDocumentos());
        }

        // 3. Creamos buscador y realizamos búsqueda
        Buscador buscador = new Buscador();
        List<Documento> resultados = buscador.buscar("IA", documentos);

        // 4. Mostramos resultados en diferentes salidas
        Salida salidaUI = new SalidaSearchUI();
        Salida salidaDashboard = new SalidaDashboard();

        System.out.println("\n--- Salida UI ---");
        salidaUI.mostrar(resultados);

        System.out.println("\n--- Salida Dashboard ---");
        salidaDashboard.mostrar(resultados);
    }
}