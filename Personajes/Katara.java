package Personajes;

import Interfaces.IMaestroAgua;

public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara() {
        super("Katara", "Tribu Agua del Sur");
    }

    @Override
    public void atarcar() {
        System.out.println("Yo soy Katara y te ataco");
    }

    @Override
    public void controlarAgua() {
        atarcar();
        System.out.println("Yo controlo el agua");
    }
}
