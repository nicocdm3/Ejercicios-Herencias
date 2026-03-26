import java.util.ArrayList;

public class Alumno extends Persona{

    private ArrayList<String> asignaturas;
    private int id_alumno;

    public Alumno (String nombre, String apellido, String dni, ArrayList<String> asignaturas, int id_alumno) {
        super(nombre, apellido, dni);
        this.asignaturas = asignaturas;
        this.id_alumno = id_alumno;
    }

    public ArrayList<String> getAsignaturas() {
        return asignaturas;
    }

    public int getId_alumno() {
        return id_alumno;
    }

    public void setAsignaturas(ArrayList<String> asignaturas) {
        this.asignaturas = asignaturas;
    }

    public void setId_alumno(int id_alumno) {
        this.id_alumno = id_alumno;
    } 

    public static String imprimirAsignaturas(ArrayList<String> asignaturas){
    String texto = "";
    for (int i = 0; i < asignaturas.size(); i++){
        texto += "- " + asignaturas.get(i) + "\n";
    }
    return texto;
}

    
    @Override
    public String toString() {
        String alumno = """
        ***********
        ID: %d
        NOMBRE: %s
        APELLIDO: %s
        DNI: %s
        ASIGNATURAS: %s
        """.formatted(this.id_alumno, super.toString(), imprimirAsignaturas(this.asignaturas)); // super.toString() ----> HEREDA EL TOSTRING DE PERSONA
        return alumno;
    }

    @Override
    public void saludar() {
        System.out.println("Mi nombre es: " + this.getNombre() + ". Soy Alumno");
    }

    
}