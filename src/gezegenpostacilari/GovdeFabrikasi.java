package gezegenpostacilari;

import java.util.ArrayList;

public class GovdeFabrikasi {

    private final ArrayList<Govde> govdeler = new ArrayList<Govde>();

    public GovdeFabrikasi() {
        govdeler.add(new Paletli());
        govdeler.add(new Sicrayan());
        govdeler.add(new Havali());
        govdeler.add(new Kizakli());
        govdeler.add(new Yuzen()); // bizim gövde
    }

    public Govde govdeBul(String ad) {
        for (int i = 0; i < govdeler.size(); i++) {
            if (govdeler.get(i).getAd().equals(ad)) {
                return govdeler.get(i);
            }
        }
        return null;
    }
}
