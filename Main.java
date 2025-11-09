import Personajes.Aang;
import Personajes.Katara;
import Personajes.Personaje;
import Personajes.Sokka;

public class Main {
    public static void main(String[] args) {

        Sokka sokka = new Sokka();
        sokka.presentacion();
        System.out.println(sokka);

        Personaje personaje = new Sokka();
        System.out.println(personaje);

        Katara katara = new Katara();
        katara.presentacion();
        katara.controlarAgua();

        Aang aang = new Aang();
        aang.presentacion();
        aang.controlarAgua();
        aang.controlarAire();
        aang.setEstadoAvatar(true);
        aang.controlarFuego();
        aang.controlarTierra();

    }
}