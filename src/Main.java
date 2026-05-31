import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        AddressBook agenda = new AddressBook();
        Scanner scanner = new Scanner(System.in);

        agenda.load();

        int opcion;

        do {
            System.out.println("\n===== AGENDA TELEFONICA =====");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Listar contactos");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Guardar cambios");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {

                case 1:
                    agenda.create();
                    break;

                case 2:
                    agenda.list();
                    break;

                case 3:
                    agenda.delete();
                    break;

                case 4:
                    agenda.save();
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    agenda.save(); // guardado automático
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }
}