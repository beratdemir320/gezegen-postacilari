package gezegenpostacilari;

import java.util.ArrayList;

public class ZeminFabrikasi {

    private final ArrayList<Zemin> zeminler = new ArrayList<Zemin>();
    private final Zemin duzZemin = new DuzZemin();

    // yeni bir zemin eklenirse buraya bir satır eklemek yetiyor
    public ZeminFabrikasi() {
        zeminler.add(duzZemin);
        zeminler.add(new TozFirtinasi());
        zeminler.add(new KraterliKaya());
        zeminler.add(new MetanGolu());
        zeminler.add(new BuzKabugu());
        zeminler.add(new Engel());
        zeminler.add(new TeslimRampasi());
        zeminler.add(new Lav()); // bizim zemin
    }

    public Zemin zeminBul(char sembol) {
        for (int i = 0; i < zeminler.size(); i++) {
            if (zeminler.get(i).getSembol() == sembol) {
                return zeminler.get(i);
            }
        }
        return null;
    }

    public Zemin getDuzZemin() {
        return duzZemin;
    }
}
