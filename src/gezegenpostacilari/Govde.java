package gezegenpostacilari;

public abstract class Govde {

    public abstract String getAd();

    // yeteneği olmayan gövde null döndürüyor, olan gövde kendini döndürüyor
    public Ucabilir getUcmaYetenegi() {
        return null;
    }

    public Atlayabilir getAtlamaYetenegi() {
        return null;
    }

    public Kayabilir getKaymaYetenegi() {
        return null;
    }
}
