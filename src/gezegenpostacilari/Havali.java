package gezegenpostacilari;

public class Havali extends Govde implements Ucabilir {

    @Override
    public String getAd() {
        return "HAVALI";
    }

    @Override
    public Ucabilir getUcmaYetenegi() {
        return this;
    }
}
