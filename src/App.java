import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        // Crear instancia de Direcciones
        Direcciones agenda = new Direcciones();
        agenda.load(); // cargar contactos al iniciar
        // Scanner para leer entrada del usuario
        Scanner sc = new Scanner(System.in);
        int opcion;

        // Menú interactivo
        do {
            System.out.println("\n--- MENÚ AGENDA ---");
            System.out.println("1. Lista de contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                     // Mostrar lista de contactos
                    agenda.list();
                    break;
                case 2:
                        // Pedir datos para nuevo contacto
                    System.out.print("Número: ");
                    String numero = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    agenda.create(numero, nombre);
                    break;
                case 3:
                        // Pedir número a eliminar
                    System.out.print("Número a eliminar: ");
                    String num = sc.nextLine();
                    agenda.delete(num);
                    break;
                case 4:
                        // Salir del programa
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 4);// repetir hasta salir

        sc.close();
        //cerrar scanner
    }
}
