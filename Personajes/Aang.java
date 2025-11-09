package Personajes;

import Interfaces.IMaestroAgua;
import Interfaces.IMaestroAire;
import Interfaces.IMaestroFuego;
import Interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAgua, IMaestroAire, IMaestroFuego, IMaestroTierra {

    private boolean estadoAvatar;

    public Aang() {
        super("Aang", "Templo Aire del este", "Feliz");
    }

    @Override
    public void controlarAgua() {

        if (estadoAvatar) {
            System.out.println("Agua Control, con todo el poder de mis vidas pasadas");
        }
        else{
            System.out.println("Agua Control");
        }

    }

    @Override
    public void controlarAire() {

        if (estadoAvatar) {
            System.out.println("Aire Control, con todo el poder de mis vidas pasadas");
        }
        else{
            System.out.println("Aire Control");
        }

    }

    @Override
    public void controlarFuego() {

        if (estadoAvatar) {
            System.out.println("Fuego Control, con todo el poder de mis vidas pasadas");
        }
        else{
            System.out.println("Fuego Control");
        }

    }

    @Override
    public void controlarTierra() {

        if (estadoAvatar) {
            System.out.println("Tierra Control, con todo el poder de mis vidas pasadas");
        }
        else {
            System.out.println("Tierra Control");
        }

    }

    public void setEstadoAvatar(boolean estadoAvatar) {
        this.estadoAvatar = estadoAvatar;
    }

    public boolean getEstadoAvatar() {
        return estadoAvatar;
    }
}
