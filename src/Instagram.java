import java.util.ArrayList;
import java.util.Scanner;

public class Instagram {
    public static void main(String[] args) {
        mostrarMenu();
    }
    static void mostrarMenu(){
        Scanner sc = new Scanner(System.in);
        boolean opcion_menu = true;
        while(opcion_menu){
            System.out.println("1. Crear autor");
            System.out.println("2. Crear publicación");
            System.out.println("3. Mostrar autores");
            System.out.println("4. Salir");
            String opcion_seleccionado = sc.nextLine();
            switch(opcion_seleccionado){
            }
        }
    }
    static void crearAutor(){
        System.out.print("Ingrese el ID del autor: ");
        int id = Integer.parseInt(sc.nextLine());
    }
}
