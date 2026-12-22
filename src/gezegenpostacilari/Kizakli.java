package gezegenpostacilari;

public class Kizakli extends Govde implements Kayabilir {

    @Override
    public String getAd() {
        return "KIZAKLI";
    }

    @Override
    public Kayabilir getKaymaYetenegi() {
        return this;
    }
}
