public abstract class Proyeccion {
    private int precio;
    private String titulo;

    public Proyeccion(int precio, String titulo) {
        this.precio = precio;
        this.titulo = titulo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    abstract int calcularPrecio();
}
