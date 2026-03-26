import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    final static Scanner SC = new Scanner (System.in);
    public static void main(String[] args) throws Exception {
        System.out.println("**** BIENVENIDO ****");
        int IDS = 1;
        boolean seguir = false;

        ArrayList<Persona> personas = new ArrayList<>();

        ArrayList<Alumno> alumnos = new ArrayList<>();

        // Alumno 1
        ArrayList<String> asig1 = new ArrayList<>();
        asig1.add("Matemáticas");
        asig1.add("Lengua");
        Alumno alumno_1 = new Alumno("Carlos", "García", "12345678A", asig1, IDS++);
        alumnos.add(alumno_1);
        personas.add(alumno_1);

        // Alumno 2
        ArrayList<String> asig2 = new ArrayList<>();
        asig2.add("Historia");
        asig2.add("Inglés");
        Alumno alumno_2 = new Alumno("Lucía", "Martínez", "23456789B", asig2, IDS++);
        alumnos.add(alumno_2);
        personas.add(alumno_2);

        // Alumno 3
        ArrayList<String> asig3 = new ArrayList<>();
        asig3.add("Física");
        asig3.add("Química");
        Alumno alumno_3 = new Alumno("Pedro", "López", "34567890C", asig3, IDS++);
        alumnos.add(alumno_3);
        personas.add(alumno_3);


        // Alumno 4
        ArrayList<String> asig4 = new ArrayList<>();
        asig4.add("Biología");
        asig4.add("Geografía");
        Alumno alumno_4 = new Alumno("Ana", "Sánchez", "45678901D", asig4, IDS++);
        alumnos.add(alumno_4);
        personas.add(alumno_4);

        // Alumno 5
        ArrayList<String> asig5 = new ArrayList<>();
        asig5.add("Programación");
        asig5.add("Bases de Datos");
        Alumno alumno_5 = new Alumno("Miguel", "Fernández", "56789012E", asig5, IDS++);
        alumnos.add(alumno_5);
        personas.add(alumno_5);


        ArrayList<Profesor> profesores = new ArrayList<>();

        // Profesor 1
        Profesor profesor_1 = new Profesor("Juan", "Pérez", "11111111A", "Matemáticas", "Ciencias");
        profesores.add(profesor_1);
        personas.add(profesor_1);

        // Profesor 2
        Profesor profesor_2 = new Profesor("María", "Gómez", "22222222B", "Lengua", "Humanidades");
        profesores.add(profesor_2);
        personas.add(profesor_2);

        // Profesor 3
        Profesor profesor_3 = new Profesor("Luis", "Rodríguez", "33333333C", "Física", "Ciencias");
        profesores.add(profesor_3);
        personas.add(profesor_3);

        // Profesor 4
        Profesor profesor_4 = new Profesor("Elena", "Fernández", "44444444D", "Historia", "Humanidades");
        profesores.add(profesor_4);
        personas.add(profesor_4);

        // Profesor 5
        Profesor profesor_5 = new Profesor("David", "Sánchez", "55555555E", "Programación", "Informática");
        profesores.add(profesor_5);
        personas.add(profesor_5);

        while (seguir == false){
            System.out.println("**************************");
            System.out.println(" 1 - Ver Datos Personas");
            System.out.println(" 2 - Ver Datos Alumno");
            System.out.println(" 3 - Ver Datos Profesor");
            System.out.println(" 4 - Cambiar DNI");
            System.out.println(" 5 - SALIR");

            int opcion = pedirNumero();

            switch (opcion) {
                case 1:
                    for (int i = 0; i < personas.size(); i++){
                        personas.get(i).saludar();
                    }
                break;
                case 2:

                    for (int i = 0; i < personas.size(); i++){
                        if (personas.get(i) instanceof Alumno){ //SI LA LISTA DE PERSONAS QUE INCLUYE ALUMNO Y ESTUDIANTES, CON EL instanceof PERMITE SABER A QUE TIPO DE CLASE PERTENECE
                            personas.get(i).saludar();
                        }
                    }
                    // for (int i = 0; i < alumnos.size(); i++){
                    //     System.out.println(alumnos.get(i));
                    // }
                break;
                case 3:
                    for (int i = 0; i < profesores.size(); i++){
                        personas.get(i).saludar();
                    }
                break;
                case 4:
                    System.out.println("POR FAVOR INGRESE SU NUMERO DE DNI");
                    String respuesta = SC.nextLine();
                    boolean encontrado = false;
                    int posicion_dni = -1;

                    for (int i = 0; i < personas.size(); i++){ //BUSCAR LA POSICION DEL DNI
                        if (personas.get(i).getDni().equalsIgnoreCase(respuesta)){
                            posicion_dni = i;
                            encontrado = true;
                        }
                    }

                    if (encontrado == false){
                        System.out.println("NO HEMOS ENCONTRADO SU DNI");
                    }
                    else {
                        System.out.println("POR FAVOR INGRESE EL NUEVO DNI");
                        String new_dni = SC.nextLine();
                        personas.get(posicion_dni).setDni(new_dni);

                        System.out.println("DNI ACTUALIZADO. GRACIAS! ");
                    }
                  
                    
                break;
                case 5:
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
