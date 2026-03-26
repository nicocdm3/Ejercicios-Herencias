public class Animal {

    private String nombre;
    private String tipo_alimentacion;
    private String reproduccion;
    private String especie;

    public Animal(String nombre, String tipo_alimentacion, String reproduccion, String especie) {
        this.nombre = nombre;
        this.tipo_alimentacion = tipo_alimentacion;
        this.reproduccion = reproduccion;
        this.especie = especie;
    }


    //GETTERS

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getReproduccion() {
        return reproduccion;
    }

    public String getTipo_alimentacion() {
        return tipo_alimentacion;
    }
    

    //SETTERS

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setReproduccion(String reproduccion) {
        this.reproduccion = reproduccion;
    }

    public void setTipo_alimentacion(String tipo_alimentacion) {
        this.tipo_alimentacion = tipo_alimentacion;
    }

    @Override
    public String toString() {
        String animal = "***************** ANIMAL *****************" + "\n NOMBRE: " + this.nombre + "\n ALIMENTACION: " + this.tipo_alimentacion + "\n REPRODUCCION: " + this.reproduccion + "\n ESPECIE: " + this.especie;
        return animal;
    }

    
}