import java.util.ArrayList;
import java.util.Scanner;

public class Colecciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean mostrar_menu = true;
        while(mostrar_menu){
            System.err.println("1. Conociendo Arrays");
            System.err.println("2. Conociendo ArraysList");
            System.err.println("3. Salir");
            System.out.print("Ingrese una opcion: ");
            String opcion_ingresada = sc.nextLine();

            switch(opcion_ingresada){
                case "1":
                    conociendoArrays();
                    break;
                case "2":
                    conociendoArrayList();
                    break;
                case "3":
                    System.out.println("Gracias por usar el sistema");
                    mostrar_menu = false;
                    break;
                default:
                    System.out.println("Eliga una opción válida");
                    break;
            }
        }
        conociendoArrays();
    }

    static void conociendoArrays(){
        String[] alumnos = new String[4];
        alumnos[0] = "Diego Marín";
        alumnos[1] = "Amaro López";
        alumnos[2] = "Mariany Sanchez";
        alumnos[3] = "Gustavo Araneda";
        Integer[] edades = new Integer[4];
        edades[0] = 18;
        edades[1] = 19;
        edades[2] = 19;
        edades[3] = 18;

        for (int i = 0; i < alumnos.length; i++) {
            System.out.println("Nombre: " + alumnos[i] + ", Edad: " + edades[i]);
        }
    }

    static void conociendoArrayList(){
        ArrayList<String> alumnos = new ArrayList<>();
        alumnos.add("Diego Marín");
        alumnos.add("Amaro López");
        alumnos.add("Mariany Sanchez");
        alumnos.add("Gustavo Araneda");

        alumnos.set(1, "Camila Camila");

        for (int i = 0; i < alumnos.size(); i++){
            System.out.println(alumnos.get(i));
        }
    }
}
