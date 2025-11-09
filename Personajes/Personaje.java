package Personajes;

public class Personaje {

    protected String nombre;
    protected String nacion;
    protected String estadoAnimo;

    public Personaje(String nombre, String nacion, String estadoAnimo) {
        this.nombre = nombre;
        this.nacion = nacion;
        this.estadoAnimo = estadoAnimo;
    }

    public Personaje(String nombre, String nacion) {
        this.nombre = nombre;
        this.nacion = nacion;
        estadoAnimo="feliz";
    }

    public Personaje(){
        nacion="Tierra";
        nombre="desconocido";
        estadoAnimo="feliz";
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacion() {
        return nacion;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setNacion(String nacion){
        this.nacion = nacion;
    }

    public void presentacion(){
        System.out.println("¡Hola! Soy " + nombre + " de la " + nacion + " y estoy "+estadoAnimo+".");
    }

    public String toString(){
        return nombre+" : "+nacion;
    }

}
