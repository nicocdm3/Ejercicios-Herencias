public class Reptiles extends Animal{

    private String bioma;

    public Reptiles(String nombre, String tipo_alimentacion, String reproduccion, String especie, String bioma ) {
        super(nombre,tipo_alimentacion,reproduccion,especie);
        this.bioma = bioma;

    }


    //GETTERS

        public String getBioma() {
        return bioma;
    }


    //SETTERS

    public void setBioma(String bioma) {
        this.bioma = bioma;
    }


    @Override
    public String toString() {

        return super.toString() + "\n BIOMA " + this.bioma;
    }




    

    
}