public class Aves extends Animal{

    private Boolean volar;

    public Aves(String nombre, String tipo_alimentacion, String reproduccion, String especie, Boolean volar) {
        super(nombre,tipo_alimentacion,reproduccion,especie);
        this.volar = volar;
    }


    //GETTERS

    public Boolean getVolar() {
        return volar;
    }
    

    //SETTERS

    public void setVolar(Boolean volar) {
        this.volar = volar;
    }

    //METODOS
    public void volar(){
        if (this.volar == true){
            double metros = (double)(Math.random()*100);
            System.out.println("El Ave Voló" + metros + "Metros");
        }

    }

    @Override
    public String toString() {

        return super.toString() + "\n VOLAR: " + this.volar;
    }


    
}