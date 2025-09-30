package mx.edu.uttt.poo;

public class Alumno {
    //Variables
   private String nombre;
    private int edad;
    private char sexo;
    private String colorPiel;

    public Alumno() {
        this.nombre = "Sin nombre";
        this.edad = (17);
        this.sexo = 'I';
        this.colorPiel = "Neotro";

    }

    public Alumno(String nombre, int edad, char sexo, String colorPiel) {
        this.setNombre(nombre);
        this.setEdad(edad);
        this.setSexo(sexo);
        this.setColorPiel(colorPiel);


    }

    public String getNombre() {
        return nombre;
    }
    //metodo accesor
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //metodo mutador
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad >= 17? edad : 17;

    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo =
                sexo == 'h' ||
                sexo == 'H' || sexo == 'm'
                        || sexo == 'M' ? sexo: 'I';
    }

    public String getColorPiel() {
        return colorPiel;
    }

    public void setColorPiel(String colorPiel) {
        colorPiel = colorPiel.toUpperCase();
        switch (colorPiel){
            case "BLANCO":
            case "WHITE":
                this.colorPiel = colorPiel;
                break;
                case "NEGRO":
                case "BLACK ":
                this.colorPiel = colorPiel;
                break;
            default:
                this.colorPiel = "NEUTRO";
        }
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "colorPiel='" + colorPiel + '\'' +
                ", sexo=" + sexo +
                ", edad=" + edad +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
