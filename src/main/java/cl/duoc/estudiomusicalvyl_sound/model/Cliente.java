package cl.duoc.estudiomusicalvyl_sound.model;

public class Cliente {
    private String rut;
    private String nombre;
    private String telefono;

    public Cliente() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Cliente(String nombre, String rut, String telefono) {
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;

    }

    @Override
    public String toString() {
        return "Cliente{" +

                " rut='" + rut + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
