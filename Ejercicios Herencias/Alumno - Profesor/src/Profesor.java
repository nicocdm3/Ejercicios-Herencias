public class Profesor extends Persona{

    private String asignatura;
    private String departamento;

    public Profesor (String nombre, String apellido, String dni, String asignatura, String departamento) {
        super(nombre, apellido, dni);
        this.asignatura = asignatura;
        this.departamento = departamento;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    } 

    @Override
    public String toString() {
        String profesor = """
        ***********
        NOMBRE: %s
        APELLIDO: %s
        DNI: %s
        ASIGNATURA: %s
        DEPARTAMENTO: %s
        """.formatted(this.getNombre(), this.getApellido(), this.getDni(), this.asignatura, this.departamento);
        return profesor;
    }

    @Override
    public void saludar() {
        System.out.println("Mi nombre es: " + this.getNombre() + ". Soy Profesor");
    }

    
}