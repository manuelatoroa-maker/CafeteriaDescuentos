package modelo;

public class Bebida extends Producto {
    private boolean esFria;

    public Bebida(String nombre, double precioBase, boolean esFria) {
        super(nombre, precioBase);
        this.esFria = esFria;
    }

    @Override
    public String getTipo() {
        return esFria ? "Bebida Fría" : "Bebida Caliente";
    }
}