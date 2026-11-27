package Practicas;

public class Libro {
    private final String titulo;
    private final String autor;
    private boolean prestado;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public boolean isPrestado() { return prestado; }

    void marcarPrestado() { prestado = true; }
    void marcarDevuelto() { prestado = false; }
}
