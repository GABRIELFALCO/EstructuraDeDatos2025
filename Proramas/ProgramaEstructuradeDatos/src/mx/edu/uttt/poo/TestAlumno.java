package mx.edu.uttt.poo;
import javax.swing.JOptionPane;
public class TestAlumno {
    public static void main(String[] args) {

        String nombre = "",colorPiel = "";
        int edad = 0;
        char sexo = '\0';
        Alumno a1 = new Alumno();
        nombre = JOptionPane.showInputDialog("Ingrese el nombre ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el edad "));
        sexo = JOptionPane.showInputDialog("Introduce el sexo ").charAt(0);
        colorPiel = JOptionPane.showInputDialog("Ingrese el color Piel { Blanco ,Negro}");
        a1.setNombre(nombre);
        a1.setEdad(edad);
        a1.setSexo(sexo);
        a1.setColorPiel(colorPiel);
        String salida = "Resultados: \n" +  "Nombre: "+a1.getNombre()+
                                            "\nEdad: "+a1.getEdad()+
                                            "\nSexo: "+a1.getSexo()+
                                            "\nColorPiel: "+a1.getColorPiel();
        JOptionPane.showMessageDialog(null, salida);
        JOptionPane.showMessageDialog(null, "Resultados\n"+a1);

    }
}
