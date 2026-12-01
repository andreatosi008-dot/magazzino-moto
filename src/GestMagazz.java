import java.util.ArrayList;
import java.util.List;

public class GestMagazz {
    private List<Moto> storico;
    private Moto motoCorrente;
    private boolean libero;

    public GestMagazz() {
        this.storico = new ArrayList<>();
        this.motoCorrente = null;
        this.libero = true;
    }

    public synchronized void addMoto(Moto m) throws InterruptedException {
        while (!libero) {
            wait();
        }

        this.motoCorrente = m;
        this.libero = false;
        System.out.println("[CLIENTE] " + m.getProprietario() + " ha lasciato in riparazione: " + m);

        notifyAll();
    }

    public synchronized void riparaMoto() throws InterruptedException {
        while (libero) {
            wait();
        }
    }
}