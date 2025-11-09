package Personajes;

import Interfaces.IMaestroTierra;

public class Toph extends MaestroUnElemento implements IMaestroTierra {

    public Toph() {
        super("Toph Beifong", "Reino Tierra");
    }

    @Override
    public void atarcar() {
        System.out.println("Toph ataca con Tierra Control.");
    }

    @Override
    public void controlarTierra() {
        System.out.println("¡Soy la mejor maestra tierra del mundo!");
    }
}