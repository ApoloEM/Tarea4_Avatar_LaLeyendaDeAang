package Personajes;

import Interfaces.IEstratega;

public class Sokka extends Personaje implements IEstratega {

    private boolean tengoBoomerang;

    public Sokka(){
        super("Sokka", "Tribu Agua del Sur");
        tengoBoomerang = true;
    }

    public void setTengoBoomerang(boolean tengoBoomerang){
        this.tengoBoomerang = tengoBoomerang;
    }

    public boolean getTengoBoomerang(){
        return tengoBoomerang;
    }

    @Override
    public String toString(){
        return "Yo soy " + nombre +" de la "+ nacion + " y estoy " +estadoAnimo;
    }

    @Override
    public void planearBatalla() {
        System.out.println("Soy Sokka. ¡Escuchen! Este es mi plan...");
    }
}