package gezegenpostacilari;

import java.util.ArrayList;

public class KomutFabrikasi {

    private final ArrayList<Komut> komutlar = new ArrayList<Komut>();

    public KomutFabrikasi() {
        komutlar.add(new IleriKomutu());
        komutlar.add(new SagKomutu());
        komutlar.add(new SolKomutu());
    }

    public Komut komutBul(String ad) {
        for (int i = 0; i < komutlar.size(); i++) {
            if (komutlar.get(i).getAd().equals(ad)) {
                return komutlar.get(i);
            }
        }
        return null;
    }
}
