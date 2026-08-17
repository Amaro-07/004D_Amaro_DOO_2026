import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        mostrarMenu();
    }
    static void mostrarMenu() {
        Personaje personaje_jugador = new Personaje();
        String opcion_elegida;
        Scanner scanner = new Scanner(System.in);
        boolean iniciar_menu = true;

        while (iniciar_menu) {
            System.out.println("1. Crear personaje");
            System.out.println("2. Ver personaje");
            System.out.println("3. Salir");
            System.out.print("Por favor, ingrese una opción: ");
            opcion_elegida = scanner.nextLine();
        
            // Este sirve para hacer acciones en función de un valor o sus posibles valores
            switch (opcion_elegida) {
                case "1":
                    System.out.println("Creación de personaje...");
                    System.out.print("¿Cómo llamarás a tu héroe?: ");
                    personaje_jugador.nombre = scanner.nextLine();
                    System.out.print("¿Cuál es el apellido del héroe?: ");
                    personaje_jugador.apellido = scanner.nextLine();
                    System.out.print("Indique la vida del héroe: ");
                    personaje_jugador.setearVida(Integer.parseInt(scanner.nextLine()));
                    System.out.println("Personaje agregado");
                    break;
                case "2":
                    System.out.println("Ver personaje...");
                    System.out.println("Nombre: " + personaje_jugador.nombre);
                    System.out.println("Apellido: " + personaje_jugador.apellido);
                    System.out.println("Vidas: " + personaje_jugador.verVida());
                    break;
                case "3":
                    System.out.println("Saliendo...");
                    System.out.println("Gracias por jugar");
                    iniciar_menu = false;
                    break;
                default:
                    System.out.println("Por favor, ingrese una de las opciones permitidas");
                    break;
            }
        }
        
    }

        
    
}
