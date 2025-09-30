package mx.edu.uttt.ejercicios;

public class Producto {
    private String nombre;
    private double precio;
    private int existencia;

    public Producto() {}

    public Producto(String nombre, double precio, int existencia) {
        this.nombre = nombre;
        this.precio = precio;
        this.existencia = existencia;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getExistencia() { return existencia; }
    public void setExistencia(int existencia) { this.existencia = existencia; }

    @Override
    public String toString() {
        return String.format("%s | $%.2f | existencia: %d", nombre, precio, existencia);
    }
}
