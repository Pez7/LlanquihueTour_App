package cl.llanquihuetourapp.model;

public class Cliente extends Persona {
    /**
     * Atributo propio del cliente, servicio contratado
     */
    private String servicio;

    public Cliente(String servicio, String nombre, Rut rut, int telefono, int edad, Direccion direccion) {
        super(nombre, rut, telefono, edad, direccion);
        this.servicio = servicio;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String toString() {
       return "\n---Cliente---" +
            super.toString()+
            "\nServicio: " + servicio; 
    }
        
}
