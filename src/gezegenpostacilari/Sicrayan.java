package gezegenpostacilari;

public class Sicrayan extends Govde implements Atlayabilir {

    @Override
    public String getAd() {
        return "SICRAYAN";
    }

    @Override
    public Atlayabilir getAtlamaYetenegi() {
        return this;
    }
}
