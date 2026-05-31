import java.util.HashMap;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;

public class AddressBook {

    private HashMap<String, String> contactos;

    public AddressBook() {
        contactos = new HashMap<>();
    }
    public void create() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese número telefónico: ");
        String numero = scanner.nextLine();

        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();

        contactos.put(numero, nombre);

        System.out.println("Contacto agregado correctamente.");
    }
    public void list() {

        System.out.println("\nContactos:");

        for (String numero : contactos.keySet()) {
            System.out.println(numero + " : " + contactos.get(numero));
        }
    }
    public void delete() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número a eliminar: ");
        String numero = scanner.nextLine();

        if (contactos.containsKey(numero)) {
            contactos.remove(numero);
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("El número no existe en la agenda.");
        }
    }
    public void save() {

        try {
            FileWriter writer = new FileWriter("contacts.txt");

            for (String numero : contactos.keySet()) {
                writer.write(numero + "," + contactos.get(numero) + "\n");
            }

            writer.close();

            System.out.println("Contactos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
    public void load() {

        try {
            File file = new File("contacts.txt");

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 2) {
                    String numero = parts[0];
                    String nombre = parts[1];

                    contactos.put(numero, nombre);
                }
            }

            reader.close();

            System.out.println("Contactos cargados correctamente.");

        } catch (FileNotFoundException e) {
            System.out.println("No existe archivo, se iniciará vacío.");
        }
    }

}