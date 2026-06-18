import java.util.ArrayList;
import java.util.Scanner;

public class Gestor {
    private static final int RAM_MAXIMA_CLUSTER = 512;
    private static ArrayList<NodoServidor> tiposNodos = new ArrayList<>();

    public static void desplegarControladorDominio() throws CapacidadExcedidaException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el hostname");
        String hostnameControlador = sc.nextLine();
        System.out.println("Dime la RAM");
        int ramControlador = sc.nextInt();
        sc.nextLine();
        System.out.println("Dime el numero de usuarios");
        int numUsuariosControlador = sc.nextInt();
        ControladorDominio cd= new ControladorDominio(hostnameControlador, ramControlador, numUsuariosControlador);

        double ramConsumida = 0;
        for (NodoServidor nodo : tiposNodos) {
            ramConsumida += nodo.getRamAsignadaGB();
        }
        if (ramConsumida > RAM_MAXIMA_CLUSTER) {
            throw new CapacidadExcedidaException("Te pasas de Ram");
        }
        tiposNodos.add(cd);
        System.out.println("Controlador de dominio despegado");
    }

    public static void desplegarServidorVirtual() throws CapacidadExcedidaException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el hostname");
        String hostnameServidor = sc.nextLine();
        System.out.println("Dime la RAM");
        int ramServidor = sc.nextInt();
        sc.nextLine();
        System.out.println("Dime el tipo de sistema operativo");
        String sistemaOperativo = sc.nextLine();
        ServidorVirtual sv= new ServidorVirtual(hostnameServidor, ramServidor, sistemaOperativo);

        double gastoActual = 0;
        for (NodoServidor nodo : tiposNodos) {
            gastoActual += nodo.getRamAsignadaGB();
        }
        if (gastoActual + ramServidor > RAM_MAXIMA_CLUSTER) {
            throw new CapacidadExcedidaException("Te pasas de Ram");
        }
        tiposNodos.add(sv);
        System.out.println("Servidor Virtual despegado");
    }

    public static void apagarNodo() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el hostname");
        String hostnameNodo = sc.nextLine();

            boolean encontrado = tiposNodos.removeIf(n -> n.getHostname().equalsIgnoreCase(hostnameNodo));
            if (!encontrado) {
                throw new ServidorApagadoException("No se encontró el hostname " + hostnameNodo);
            } else {
                System.out.println("Nodo apagado");
        }
    }

    public static void verDashboard(){
        double totalCarga = 0;
        for (NodoServidor nodo : tiposNodos) {
            totalCarga = totalCarga+ nodo.calcularCarga();
            System.out.println("Hostname: " + nodo.getHostname());
            System.out.println( nodo.getDetalleRol());
            System.out.println("Carga de procesamiento " +  nodo.calcularCarga());
        }
        System.out.println("Carga final: " + totalCarga);
    }


}

