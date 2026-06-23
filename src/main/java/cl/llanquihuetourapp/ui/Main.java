
package cl.llanquihuetourapp.ui;

import cl.llanquihuetourapp.model.Persona;
import cl.llanquihuetourapp.service.GestorPersonas;
import cl.llanquihuetourapp.util.LectorArchivo;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LectorArchivo lector = new LectorArchivo();
        ArrayList<Persona> personas = lector.cargarPersonas("resource/data.txt");
        GestorPersonas gestor = new GestorPersonas(personas);

        int opcion = 0;
        do {
            System.out.println("\n=== Registro Llanquihue Tour ===");
            System.out.println("1. Listar todas las personas");
            System.out.println("2. Listar clientes");
            System.out.println("3. Listar colaboradores");
            System.out.println("4. Buscar por ciudad");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        System.out.println("\n========== TODAS LAS PERSONAS ==========");
                        gestor.listarPersonas();
                        break;
                    case 2:
                        System.out.println("\n========== CLIENTES ==========");
                        gestor.listarClientes();
                        break;
                    case 3:
                        System.out.println("\n========== COLABORADORES ==========");
                        gestor.listarEmpleados();
                        break;
                    case 4:
                        System.out.print("Ingrese ciudad a buscar: ");
                        String ciudad = scanner.nextLine();
                        System.out.println("\n========== BÚSQUEDA POR CIUDAD: " + ciudad + " ==========");
                        gestor.buscarPorCiudad(ciudad);
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}
