public class Persona {

    private String nombre;
    private String apellido;
    private String dni;

    public Persona(String nombre, String apellido, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    } 

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public void saludar(){
        System.out.println("Mi nombre es: " + this.nombre);
    }

        @Override
    public String toString() {
        String persona = """
        ***********
        NOMBRE: %s
        APELLIDO: %s
        DNI: %s
        """.formatted(this.nombre, this.apellido, this.dni);
        return persona;
    }

    
}