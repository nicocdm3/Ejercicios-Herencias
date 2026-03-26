public class Mamiferos extends Animal{

    private String bioma;
    private Boolean bipedo;

    public Mamiferos(String nombre, String tipo_alimentacion, String reproduccion, String especie, String bioma ,Boolean bipedo) {
        super(nombre,tipo_alimentacion,reproduccion,especie);
        this.bioma = bioma;
        this.bipedo = bipedo;
    }


    //GETTERS

    public Boolean getBipedo() {
        return bipedo;
    }


    public String getBioma() {
        return bioma;
    }


    //SETTERS

    public void setBioma(String bioma) {
        this.bioma = bioma;
    }


    public void setBipedo(Boolean bipedo) {
        this.bipedo = bipedo;
    }

    @Override
    public String toString() {
        return super.toString() + "\n BIOMA: " + this.bioma + "\n BIPEDO: " + this.bipedo;
    }


    

    
}