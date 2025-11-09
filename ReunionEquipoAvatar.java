import Personajes.*;
import Interfaces.*;
import java.util.ArrayList;
import java.util.List;

public class ReunionEquipoAvatar {

    public static void main(String[] args) {

        List<Personaje> equipoAvatar = new ArrayList<>();

        equipoAvatar.add(new Aang());
        equipoAvatar.add(new Katara());
        equipoAvatar.add(new Sokka());
        equipoAvatar.add(new Toph());
        equipoAvatar.add(new Zuko());
        equipoAvatar.add(new Iroh());

        System.out.println("=== Reunión del Equipo Avatar ===");

        for (Personaje p : equipoAvatar) {
            System.out.println("---");

            p.presentacion();

            if (p instanceof IMaestroAgua) {
                ((IMaestroAgua) p).controlarAgua();
            }
            if (p instanceof IMaestroTierra) {
                ((IMaestroTierra) p).controlarTierra();
            }
            if (p instanceof IMaestroFuego) {
                ((IMaestroFuego) p).controlarFuego();
            }
            if (p instanceof IMaestroAire) {
                ((IMaestroAire) p).controlarAire();
            }
            
            if (p instanceof IEstratega) {
                ((IEstratega) p).planearBatalla();
            }
            if (p instanceof ISabio) {
                ((ISabio) p).darConsejoFilosofico();
            }
        }
        System.out.println("---");
    }
}