package modelo;

public class Comida extends Producto {
    private boolean requiereCubiertos;

    public Comida(String nombre, double precioBase, boolean requiereCubiertos) {
        super(nombre, precioBase);
        this.requiereCubiertos = requiereCubiertos;
    }

    @Override
    public String getTipo() {
        return "Comida";
    }
}
