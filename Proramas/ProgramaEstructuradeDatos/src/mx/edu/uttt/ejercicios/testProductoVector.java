package mx.edu.uttt.ejercicios;
import javax.swing.*;
public class testProductoVector {
    public static void main(String[] args) {
        iniciar();
    }
    public static void iniciar(){
        int tamanio = Integer.parseInt(JOptionPane.showInputDialog("introduce el numero de productos"));
        ProductoVector pv = new ProductoVector(tamanio);
        String opcion ="";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(menu());
                switch (opcion) {
                    case "1":
                        if (!pv.estaLleno())
                        pv.llenarArreglo(LlenarProducto());
                        else
                            JOptionPane.showMessageDialog(null, "El producto esta lleno");
                        break;
                    case "2":
                        JOptionPane.showMessageDialog
                                (null, pv.imprimir());
                        break;
                    case "3":
                        JOptionPane.showMessageDialog(null, pv.imprimir());
                        String aBorrar = JOptionPane.showInputDialog(null, "¿Qué producto desea eliminar?");
                        if (pv.eliminarProducto(aBorrar)) {
                            JOptionPane.showMessageDialog(null, "Producto eliminado correctamente");
                        } else {
                            JOptionPane.showMessageDialog(null, "El producto no existe");
                        }
                        break;
                        case "4":
                            //Modificar Producto
                            JOptionPane.showMessageDialog(null, pv.imprimir());
                            String aModificar = JOptionPane.showInputDialog(null, "Nombre del producto a modificar");
                            if (aModificar == null) break;
                            String nuevoNombre = JOptionPane.showInputDialog(null, "Nuevo nombre (dejar vacío para no cambiar)");
                            String sNuevoPrecio = JOptionPane.showInputDialog(null, "Nuevo precio (dejar vacío para no cambiar)");
                            Double nuevoPrecio = null;
                            if (sNuevoPrecio != null && !sNuevoPrecio.isBlank()) {
                                try { nuevoPrecio = Double.parseDouble(sNuevoPrecio); } catch (Exception ignored) {}
                            }
                            if (pv.modificarProducto(
                                    aModificar,
                                    (nuevoNombre != null && !nuevoNombre.isBlank()) ? nuevoNombre : null,
                                    nuevoPrecio,
                                    null  // no cambiar existencia
                            )) {
                                JOptionPane.showMessageDialog(null, "Producto modificado");
                            } else {
                                JOptionPane.showMessageDialog(null, "Producto no encontrado");
                            }
                            break;
                            case "5":
                                String aBuscar = JOptionPane.showInputDialog(null, "Nombre del producto a buscar");
                                if (aBuscar == null) break;
                                aBuscar = aBuscar.trim();
                                if (aBuscar.isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "Ingresa un nombre válido");
                                    break;
                                }

                                Producto p = pv.buscarPorNombre(aBuscar);
                                if (p == null) {
                                    JOptionPane.showMessageDialog(null, "Producto no encontrado");
                                } else {
                                    double importe = p.getPrecio() * p.getExistencia();
                                    JOptionPane.showMessageDialog(null,
                                            String.format("Encontrado:\nNombre: %s\nPrecio: %.2f\nExistencia: %d\nImporte: %.2f",
                                                    p.getNombre(), p.getPrecio(), p.getExistencia(), importe));
                                }
                                break;
                                case "6":
                                    JOptionPane.showMessageDialog(null,"Gracias por todo");
                                    break;

                    default:
                        JOptionPane.showMessageDialog(null, "opcion no valida");
                }
            }while (sentinel);
        }
    public static String menu(){

        return "Menu Principal\n" +
                "1) Agregar Producto\n"+
                "2) Imprimir Productos\n"+
                "3) Eliminar Producto\n " +
                "4) Modificar Producto\n"+
                "5) Buscar Producto\n"+
                "6) Salir\n"+
                "Elegir opcion";
    }
    public static Producto LlenarProducto (){
        Producto producto = new Producto();

        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto");
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el precio"));
        int existencia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la existencia"));

        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setExistencia(existencia);

        return producto;
    }
    public static void Eliminarr(ProductoVector pv) {
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto a eliminar");

        if (pv.eliminarProducto(nombre)) {
            JOptionPane.showMessageDialog(null, "Producto eliminado");
        } else {
            JOptionPane.showMessageDialog(null, "Producto no encontrado");
        }
    }
}
