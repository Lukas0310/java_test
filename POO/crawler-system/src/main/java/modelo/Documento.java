package modelo;

public class Documento {
    String titulo;
    String contenido;
    String fuenteOrigen;

    public Documento(String titulo, String contenido, String fuenteOrigen) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.fuenteOrigen = fuenteOrigen;
    }

    @Override
    public String toString() {
        return "Documento{" +
                "titulo='" + titulo + '\'' +
                ", fuenteOrigen='" + fuenteOrigen + '\'' +
                '}';
    }
}