package cl.llanquihuetourapp.service;

import cl.llanquihuetourapp.model.Cliente;
import cl.llanquihuetourapp.model.Empleado;
import cl.llanquihuetourapp.model.Persona;
import java.util.ArrayList;

public class GestorPersonas {

    private ArrayList<Persona> personas;

    public GestorPersonas(ArrayList<Persona> personas) {
        this.personas = personas;
    }

    public void listarPersonas() {
        if (personas.isEmpty()) {
            System.out.println("No hay personas cargadas.");
        } else {
            for (Persona p : personas) {
                System.out.println(p);
                System.out.println();
            }
        }
    }

    public void listarClientes() {
        boolean encontrado = false;
        for (Persona p : personas) {
            if (p instanceof Cliente) {
                System.out.println(p);
                System.out.println();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron clientes.");
        }
    }

    public void listarEmpleados() {
        boolean encontrado = false;
        for (Persona p : personas) {
            if (p instanceof Empleado) {
                System.out.println(p);
                System.out.println();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron empleados.");
        }
    }

    public void buscarPorCiudad(String ciudadBuscada) {
        boolean encontrado = false;
        for (Persona p : personas) {
            if (p.getDireccion().getCiudad().equalsIgnoreCase(ciudadBuscada)) {
                System.out.println(p);
                System.out.println();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron personas en la ciudad: " + ciudadBuscada);
        }
    }
}