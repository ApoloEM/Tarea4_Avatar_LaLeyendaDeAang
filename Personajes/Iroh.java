package Personajes;

import Interfaces.IMaestroFuego;
import Interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements IMaestroFuego, ISabio {

    public Iroh() {
        super("Iroh", "Nación del Fuego");
    }

    @Override
    public void atarcar() {
        System.out.println("Iroh ataca con su aliento de fuego.");
    }

    @Override
    public void controlarFuego() {
        System.out.println("El fuego es vida, no solo destrucción.");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("El orgullo no es lo opuesto a la vergüenza, sino su fuente.");
    }
}