package gezegenpostacilari;

public abstract class Komut {

    public abstract String getAd();

    public abstract Komut olustur(String[] parcalar, int satirNo) throws DosyaHatasiException;

    public abstract void uygula(Robot robot, Harita harita);
}
