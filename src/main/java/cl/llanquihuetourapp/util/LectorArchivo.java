
package cl.llanquihuetourapp.util;

import cl.llanquihuetourapp.model.Cliente;
import cl.llanquihuetourapp.model.Direccion;
import cl.llanquihuetourapp.model.Empleado;
import cl.llanquihuetourapp.model.Persona;
import cl.llanquihuetourapp.model.Rut;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class LectorArchivo {

   public ArrayList<Persona> cargarPersonas(String rutaArchivo) {
    ArrayList<Persona> personas = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            try {
                String[] datos = linea.split(";");
                if (datos.length == 10) {
                    String tipo = datos[0];
                    String nombre = datos[1];
                    Rut rut = new Rut(datos[2]);
                    int telefono = Integer.parseInt(datos[3]);
                    int edad = Integer.parseInt(datos[4]);
                    Direccion direccion = new Direccion(datos[5], datos[6], datos[7], Integer.parseInt(datos[8]));
                    String extra = datos[9];

                    if (tipo.equals("CLIENTE")) {
                        personas.add(new Cliente(extra, nombre, rut, telefono, edad, direccion));
                    } else if (tipo.equals("EMPLEADO")) {
                        personas.add(new Empleado(extra, nombre, rut, telefono, edad, direccion));
                    } else {
                        System.out.println("Tipo desconocido en línea: " + linea);
                    }
                } else {
                    System.out.println("Línea con formato incorrecto: " + linea);
                }
            } catch (Exception e) {
                System.out.println("Error en línea, se omite: " + linea);
            }
        }
    } catch (Exception e) {
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }

    return personas;
}
}
