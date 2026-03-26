import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    final static Scanner SC = new Scanner (System.in);
    public static void main(String[] args) throws Exception {


        ArrayList<Animal> animales = new ArrayList<>();

        // AVES
        Aves ave_1 = new Aves("Aguila", "Carnivoro", "Oviparo", "Ave", true);
        animales.add(ave_1);
        Aves ave_2 = new Aves("Pinguino", "Carnivoro", "Oviparo", "Ave", false);
        animales.add(ave_2);
        Aves ave_3 = new Aves("Gallina", "Omnivoro", "Oviparo", "Ave", false);
        animales.add(ave_3);
        Aves ave_4 = new Aves("Loro", "Herbivoro", "Oviparo", "Ave", true);
        animales.add(ave_4);
        Aves ave_5 = new Aves("Buitre", "Carnivoro", "Oviparo", "Ave", true);
        animales.add(ave_5);
        Aves ave_6 = new Aves("Avestruz", "Omnivoro", "Oviparo", "Ave", false);
        animales.add(ave_6);
        Aves ave_7 = new Aves("Canario", "Herbivoro", "Oviparo", "Ave", true);
        animales.add(ave_7);

        // REPTILES
        Reptiles reptiles_1 = new Reptiles("Serpiente", "Carnivoro", "Oviparo", "Reptil", "Selva");
        animales.add(reptiles_1);
        Reptiles reptiles_2 = new Reptiles("Cocodrilo", "Carnivoro", "Oviparo", "Reptil", "Rio");
        animales.add(reptiles_2);
        Reptiles reptiles_3 = new Reptiles("Tortuga", "Herbivoro", "Oviparo", "Reptil", "Mar");
        animales.add(reptiles_3);
        Reptiles reptiles_4 = new Reptiles("Iguana", "Herbivoro", "Oviparo", "Reptil", "Selva");
        animales.add(reptiles_4);
        Reptiles reptiles_5 = new Reptiles("Camaleon", "Insectivoro", "Oviparo", "Reptil", "Bosque");
        animales.add(reptiles_5);
        Reptiles reptiles_6 = new Reptiles("Lagarto", "Omnivoro", "Oviparo", "Reptil", "Desierto");
        animales.add(reptiles_6);
        Reptiles reptiles_7 = new Reptiles("Gecko", "Insectivoro", "Oviparo", "Reptil", "Selva");
        animales.add(reptiles_7);

        // MAMIFEROS
        Mamiferos mamifero_1 = new Mamiferos("Humano", "Omnivoro", "Viviparo", "Mamifero", "Global", true);
        animales.add(mamifero_1);
        Mamiferos mamifero_2 = new Mamiferos("Perro", "Omnivoro", "Viviparo", "Mamifero", "Domestico", false);
        animales.add(mamifero_2);
        Mamiferos mamifero_3 = new Mamiferos("Leon", "Carnivoro", "Viviparo", "Mamifero", "Sabana", false);
        animales.add(mamifero_3);
        Mamiferos mamifero_4 = new Mamiferos("Vaca", "Herbivoro", "Viviparo", "Mamifero", "Granja", false);
        animales.add(mamifero_4);
        Mamiferos mamifero_5 = new Mamiferos("Murcielago", "Omnivoro", "Viviparo", "Mamifero", "Cueva", false);
        animales.add(mamifero_5);
        Mamiferos mamifero_6 = new Mamiferos("Ballena", "Carnivoro", "Viviparo", "Mamifero", "Oceano", false);
        animales.add(mamifero_6);


        boolean seguir = false;

        while (seguir == false){
            System.out.println("********** ZOO **********");
            System.out.println("    1 - Ver Animales");
            System.out.println("    2 - Ver Aves");
            System.out.println("    3 - Ver Reptiles");
            System.out.println("    4 - Ver Mamiferos");
            System.out.println("    5 - Ver Por Alimentacion");
            System.out.println("    6 - Ver Por Reproduccion");
            System.out.println("    7 - Salir");
            System.out.println("*************************");


            int opcion = pedirNumero();

            switch (opcion) {
                case 1:
                    for (int i = 0; i < animales.size(); i++){
                        System.out.println(animales.get(i));
                    }
                break;
                case 2:
                    for (int i = 0; i < animales.size(); i++){
                        if (animales.get(i) instanceof Aves){
                                System.out.println(animales.get(i));
                        }
                        
                    }
                break;
                case 3:
                    for (int i = 0; i < animales.size(); i++){
                        if (animales.get(i) instanceof Reptiles){
                            System.out.println(animales.get(i));
                        }
                        
                    }
                break;
                case 4:
                    for (int i = 0; i < animales.size(); i++){
                        if (animales.get(i) instanceof Mamiferos){
                            System.out.println(animales.get(i));
                        }
                        
                    }
                break;
                case 5:
                    System.out.println("POR FAVOR INGRESE EL TIPO DE ALIMENTACION");
                    String respuesta = SC.nextLine();

                    for (int i = 0; i < animales.size(); i++){
                        if (animales.get(i).getTipo_alimentacion().equalsIgnoreCase(respuesta)){
                            System.out.println(animales.get(i));
                        }
                        
                    }
                break;
                case 6:
                    System.out.println("POR FAVOR INGRESE EL TIPO DE REPRODUCCION");
                    String respuesta_2 = SC.nextLine();

                    for (int i = 0; i < animales.size(); i++){
                        if (animales.get(i).getReproduccion().equalsIgnoreCase(respuesta_2)){
                            System.out.println(animales.get(i));
                        }
                        
                    }
                break;
                case 7:
                    seguir = true;
                break;
                default:
                    break;
            }
        }


    }

    public static int pedirNumero(){

        int numero = -1;
        boolean correcto = false;

        do {
            try{
                numero = SC.nextInt();
                correcto = true;
            } catch (InputMismatchException e){
                System.out.println("POR FAVOR INGRESE UN NUMERO VÁLIDO");
            }
            finally{
                SC.nextLine(); //Limpiar Buffer
            }
        } while (correcto == false);

        return numero;
    }

}
