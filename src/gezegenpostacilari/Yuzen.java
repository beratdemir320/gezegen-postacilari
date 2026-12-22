package gezegenpostacilari;

// bizim eklediğimiz gövde, hem buzda kayıyor hem kayadan atlıyor
public class Yuzen extends Govde implements Kayabilir, Atlayabilir {

    @Override
    public String getAd() {
        return "YUZEN";
    }

    @Override
    public Kayabilir getKaymaYetenegi() {
        return this;
    }

    @Override
    public Atlayabilir getAtlamaYetenegi() {
        return this;
    }
}
