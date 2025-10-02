import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Direcciones {
    
     //Mapa que guarda los contactos
    private HashMap<String, String> contactos = new HashMap<>();
    //archivo donde se guardarán los contactos
    private final String archivo = "contactos.txt";


      //  Metodo para cargar contactos desde el archivo
    public void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
             // Leer eñ archivo
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 2) {
                     // Guardar en el HashMap
                    contactos.put(datos[0], datos[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo cargar el archivo, se creará uno nuevo.");
        }
    }

    // Método para guardar los contactos en el archivo
    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Map.Entry<String, String> entry : contactos.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar contactos.");
        }
    }

    // Método para mostrar los contactos
    public void list() {
        System.out.println("Contactos:");
        for (Map.Entry<String, String> entry : contactos.entrySet()) {
              // Mostrar en formato {Número} : {Nombre}
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    //  Metodo para crear nuevo contacto
    public void create(String numero, String nombre) {
        if (contactos.containsKey(numero)) {
            System.out.println("Ese número ya existe en la agenda.");
        } else {
            contactos.put(numero, nombre);
            save();
            System.out.println("Contacto agregado.");
        }
    }

    //Metodo para  eliminar contacto
    public void delete(String numero) {
       // eliminar el contacto usando la clave (número)
        if (contactos.remove(numero) != null) {
            save();
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("No se encontró el número en la agenda.");
        }
    }
}


