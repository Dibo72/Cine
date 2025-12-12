public class TresD extends Proyeccion{
    int recargo;

    public TresD(int precio, String titulo, int recargo) {
        super(precio, titulo);
        this.recargo = recargo;
    }

    public int getRecargo() {
        return recargo;
    }

    public void setRecargo(int recargo) {
        this.recargo = recargo;
    }

    @Override
    int calcularPrecio() {
        return getPrecio() + getRecargo();
    }
}
