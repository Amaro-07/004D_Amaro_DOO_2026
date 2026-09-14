import java.util.Scanner;
import java.util.ArrayList;

public class Tienda {
  static ArrayList<ProductoFisico> coleccion_juegos_fisicos = new ArrayList<>();
  static ArrayList<ProductoDigital> coleccion_juegos_digitales = new ArrayList<>();
  static Scanner sc = new Scanner(System.in);
  public static void main(String[] args) {
    mostrarMenu();
  }
    
  public static void mostrarMenu() {
    boolean mostrar_menu = true;
    while (mostrar_menu) {
      System.out.println("=== MENÚ PRINCIPAL ===");
      System.out.println("1. Registrar producto");
      System.out.println("2. Listar inventario");
      System.out.println("3. Buscar producto por nombre");
      System.out.println("4. Vender producto");
      System.out.println("5. Resumen del inventario");
      System.out.println("6. Insertar datos de prueba");
      System.out.println("7. Salir");
      System.out.println("======================");
      System.out.print("Ingrese su opción: ");
      String opcion_menu = sc.nextLine();
      switch (opcion_menu) {
        case "1":
          System.out.println("=== REGISTRAR PRODUCTO ===");
          registrarProducto();           
          break;
        case "2":
          System.out.println("=== LISTAR INVENTARIO ===");
          listarInventario();
          break;
        case "3":
          System.out.println("=== BUSCAR PRODUCTO POR NOMBRE ===");
          buscarProductoPorNombre();
          break;
        case "4":
          System.out.println("=== VENDER PRODUCTO ===");
          venderProducto();
          break;
        case "5":
          System.out.println("=== RESUMEN DEL INVENTARIO ===");
          resumenInvntario();
          break;
        case "6":
          System.out.println("=== INSERTAR DATOS DE PRUEBA ===");
          insertarDatosDePrueba();
          break;
        case "7":
          System.out.println("=== SALIR ===");            
          System.out.println("Gracias por usar el programa");
          mostrar_menu = false;
          break;
        default:
          System.out.println("Debes elegir entre 1 y 6");
          break;
      }
    }
  }

  public static void registrarProducto() {
    boolean mostrar_menu = true;
    while (mostrar_menu) {
      System.out.println("1. Registrar producto Físico");
      System.out.println("2. Registrar producto digital");
      System.out.println("3. Volver al menu");
      System.out.println("Elija su opción: ");
      String opcion_registro_juego = sc.nextLine();
      switch (opcion_registro_juego) {
        case "1":
          registrarProductoFisico();
          break;
        case "2":
          registrarProductoDigital();
          break;
        case "3":
          System.out.println("Volviendo al menú...");
          mostrar_menu = false;
          break;
        default:
          System.out.println("Opción inválida");
          break;
      }
    }
  }

  public static void registrarProductoFisico(){
    System.out.print("Ingrese nombre del juego: ");
    String nombre = sc.nextLine();
    System.out.print("Ingrese precio base del juego: ");
    int precioBase = Integer.parseInt(sc.nextLine());
    System.out.print("Ingrese stock del juego: ");
    int stock = Integer.parseInt(sc.nextLine());
    System.out.print("Ingrese costo de envio del juego: ");
    int costo_envio = Integer.parseInt(sc.nextLine());
    ProductoFisico juego = new ProductoFisico(nombre, precioBase, stock, costo_envio);
    coleccion_juegos_fisicos.add(juego);
  }

  public static void registrarProductoDigital(){
    System.out.print("Ingrese nombre del juego: ");
    String nombre = sc.nextLine();
    System.out.print("Ingrese precio base del juego: ");
    int precioBase = Integer.parseInt(sc.nextLine());
    System.out.print("Ingrese stock del juego: ");
    int stock = Integer.parseInt(sc.nextLine());
    System.out.print("Ingrese costo de envio del juego: ");
    int descuento = Integer.parseInt(sc.nextLine());
    System.out.print("Ingrese la plataforma del juego: ");
    String plataforma = sc.nextLine();
    ProductoDigital juego = new ProductoDigital(nombre, precioBase, stock, descuento, plataforma);
    coleccion_juegos_digitales.add(juego);
  }

  public static void listarInventario(){
    System.out.println("****Listado de juegos Físicos****");
    for (ProductoFisico productoFisico : coleccion_juegos_fisicos) {
      System.out.println(productoFisico.mostrarInfo());
    }
    System.out.println("****Listado de juegos Digitales****");
    for (ProductoDigital productoDigital : coleccion_juegos_digitales) {
      System.out.println(productoDigital.mostrarInfo());
    }
  }

  public static void buscarProductoPorNombre() {
    System.out.print("Ingrese el juego que deseas buscar: ");
    String nombre_buscar = sc.nextLine();
    for (ProductoFisico juego : coleccion_juegos_fisicos) {
      if (juego.getNombre().contains(nombre_buscar)) {
        System.out.println(juego.mostrarInfo());
      } else {
        System.out.println("Juego no encontrado.");
      }
    }
    for (ProductoDigital juego : coleccion_juegos_digitales) {
      if (juego.getNombre().contains(nombre_buscar)) {
        System.out.println(juego.mostrarInfo());
      } else {
        System.out.println("Juego no encontrado.");
      }
    }
  }

  public static void venderProducto() {
    System.out.print("¿Qué producto deseas vender?: ");
    String nombre_vender = sc.nextLine();
    boolean validado = false;
    while (validado) {
      for (ProductoFisico juego : coleccion_juegos_fisicos) {
        try {
          System.out.print("Ingrese la cantidad que deseas vender: ");
          int cantidad_vender = Integer.parseInt(sc.nextLine());
          if (juego.getNombre().contains(nombre_vender)) {
            juego.getStock() -= cantidad_vender;
            System.out.print("Juego vendido");
            validado = true;
            break;
          } else {
            System.out.println("Juego no encontrado.");
          }
        } catch (NumberFormatException e) {
          System.out.println("El valor debe ser un número entero.");
        }
      }
      for (ProductoDigital juego : coleccion_juegos_digitales) {
        try {
          System.out.print("Ingrese la cantidad que deseas vender: ");
          int cantidad_vender = Integer.parseInt(sc.nextLine());
          if (juego.getNombre().contains(nombre_vender)) {
            juego.getStock() -= cantidad_vender;
            System.out.print("Juego vendido");
            validado = true;
            break;
          } else {
            System.out.println("Juego no encontrado.");
          }
        } catch (NumberFormatException e) {
          System.out.println("El valor debe ser un número entero.");
        }
      }
    }
  }

  public static void resumenInvntario() {
    for (ProductoFisico juego: coleccion_juegos_fisicos) {
      System.out.println(juego.mostrarInfo());
    }
    for (ProductoDigital juego: coleccion_juegos_digitales) {
      System.out.println(juego.mostrarInfo());
    }
  }

  public static void insertarDatosDePrueba() {
    coleccion_juegos_fisicos.add(new ProductoFisico("Pokémon Escudo", 45000, 10, 2500));
    coleccion_juegos_fisicos.add(new ProductoFisico("Factorio", 18000, 60, 2500));
    coleccion_juegos_fisicos.add(new ProductoFisico("PES 2017", 32000, 100, 3000));
    coleccion_juegos_digitales.add(new ProductoDigital("Sonic Racing CrossWorld", 17000, 25, 30, "PC"));
    coleccion_juegos_digitales.add(new ProductoDigital("Undertale", 12000, 45, 50, "Switch"));
    System.out.println("Datos de prueba insertado");
  }
}
