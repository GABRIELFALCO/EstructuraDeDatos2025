package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class ProductoVector {
    private Producto[] productos;
    private final int TAMANO = 2;

    public ProductoVector() {
        this.productos = new Producto[TAMANO];
    }


    public ProductoVector(int tamanio) {
        if (tamanio <= 0) tamanio = TAMANO;
        this.productos = new Producto[tamanio];
    }

//    llenarArreglo
    public void llenarArreglo(Producto producto) {
        int pos = buscarPosicion();
        if (pos == -1) {
            JOptionPane.showMessageDialog(null, "El vector está lleno");
            return;
        }
        this.productos[pos] = producto;
    }

    private int buscarPosicion() {
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] == null) return i;
        }
        return -1;
    }

    public boolean estaLleno() {
        return buscarPosicion() == -1;
    }


    public void EliminarProducto(Producto producto) {
        for (int i = 0; i < this.productos.length; i++) {
            if (this.productos[i] == producto) {
                this.productos[i] = null;
                break;
            }
        }
    }

    //Eliminar
    public boolean eliminarProducto(String nombre) {
        if (nombre == null) return false;
        String target = nombre.trim();
        for (int i = 0; i < this.productos.length; i++) {
            Producto p = this.productos[i];
            if (p != null && p.getNombre() != null &&
                    p.getNombre().trim().equalsIgnoreCase(target)) {

                for (int j = i; j < this.productos.length - 1; j++) {
                    this.productos[j] = this.productos[j + 1];
                }
                this.productos[this.productos.length - 1] = null;
                return true;
            }
        }
        return false;
    }

    //BuscarPronombre
    public Producto buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        String target = nombre.trim();
        for (Producto p : this.productos) {
            if (p != null && p.getNombre() != null &&
                    p.getNombre().trim().equalsIgnoreCase(target)) {
                return p;
            }
        }
        return null;
    }

    public boolean modificarProducto(String nombreActual,
                                     String nuevoNombre,
                                     Double nuevoPrecio,
                                     Integer nuevaExistencia) {
        Producto p = buscarPorNombre(nombreActual);
        if (p == null) return false;

        if (nuevoNombre != null && !nuevoNombre.isBlank()) p.setNombre(nuevoNombre);
        if (nuevoPrecio != null) p.setPrecio(nuevoPrecio);
        if (nuevaExistencia != null) p.setExistencia(nuevaExistencia);
        return true;
    }


    public String imprimir() {
        StringBuilder sb = new StringBuilder("Lista de productos\n");
        boolean vacio = true;
        for (Producto p : this.productos) {
            if (p != null) {
                vacio = false;
                int existencia = p.getExistencia(); // asegúrate de tener getExistencia() en Producto
                double importe = p.getPrecio() * existencia;
                sb.append(String.format("%s | $%.2f | existencia: %d | importe: %.2f%n",
                        p.getNombre(), p.getPrecio(), existencia, importe));
            }
        }
        if (vacio) sb.append("(sin productos)\n");
        return sb.toString();
    }
}
