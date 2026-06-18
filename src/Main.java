import java.util.ConcurrentModificationException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean bandera = true;
        while (bandera) {
            mostrarMenu();
            int opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("Desplegando el controlador de dominio...");
                    try {
                        Gestor.desplegarControladorDominio();
                    } catch (CapacidadExcedidaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Desplegando el servidor virtual...");
                    try {
                        Gestor.desplegarServidorVirtual();
                    } catch (CapacidadExcedidaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Apagando el nodo...");
                    try {
                        Gestor.apagarNodo();
                    } catch (ServidorApagadoException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Viendo el dashboard de telematría...");
                    Gestor.verDashboard();
                    break;
                case 5:
                    bandera = false;
                    System.out.println("Saliendo del programa");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        }
    }
    public static void mostrarMenu () {
        System.out.println("--MENÚ INTERACTIVO--");
        System.out.println("1. Desplegar controlador de dominio");
        System.out.println("2. Desplegar servidor virtual");
        System.out.println("3. Apagar nodo");
        System.out.println("4. Ver dashboard de telematría");
        System.out.println("5. Salir");
    }
}



