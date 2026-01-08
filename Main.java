import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;

        do {
            opc = menu(sc);

            switch (opc) {
                case 1:
                    solicitarDatos(sc);
                    break;

                case 2:
                    break;
                    
                case 3:
                    break;

                case 4:
                    break; 

                default:
                    break;   
            }

        } while (opc != 0);

    }

    // METODOS ESTATICOS
    public static int menu(Scanner sc) {
        System.out.println("\n=== GESTIÓN DE ENVIOS ===\r\n" + //
                "\r\n" + //
                "1. Calcular coste de un paquete\r\n" + //
                "2. Comparar dos paquetes\r\n" + //
                "3. Simulador de tarifas de peso\r\n" + //
                "4. Calcular días de entrega\r\n" + //
                "0. Salir\r\n" + //
                "============================================\n");
        System.out.print("\tSeleccione opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public static Paquete solicitarDatos(Scanner sc){
        System.out.println("Dame el codigo del paquete: ");
        String codigo = sc.nextLine();
        System.out.println("Dime el peso del paquete (kg): ");
        double peso = Double.parseDouble(sc.nextLine());
        System.out.println("Dime la distancia del envio (km): ");
        int distancia = Integer.parseInt(sc.nextLine());
        System.out.println("¿Es urgente?(s/n)");
        String urgenteStr = sc.nextLine();
        boolean urgente = false;
        if (urgenteStr.equals("s")) {
            urgente = true;
        }
        return new Paquete(codigo, peso, distancia, urgente);
    }
}
