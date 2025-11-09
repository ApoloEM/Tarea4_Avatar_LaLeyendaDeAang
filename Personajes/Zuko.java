package Personajes;

import Interfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {

    public Zuko() {
        super("Zuko", "Nación del Fuego");
    }

    @Override
    public void atarcar() {
        System.out.println("Zuko ataca con sus espadas y Fuego Control.");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Fuego Control... ¡Honor!");
    }
}