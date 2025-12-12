public class Clasica extends Proyeccion{

    public Clasica(int precio, String titulo) {
        super(precio, titulo);
    }

    @Override
    int calcularPrecio() {
        return getPrecio();
    }
}
