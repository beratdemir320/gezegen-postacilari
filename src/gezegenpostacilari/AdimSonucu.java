package gezegenpostacilari;

// zemin robota ne olacağını bununla söylüyor, robotun değerlerini kendisi değiştirmiyor
public class AdimSonucu {

    private final boolean gecilebilir;
    private final int maliyet;
    private final boolean konumDegisir;
    private final int varisX;
    private final int varisY;
    private final boolean devamEdilebilir;
    private final boolean teslim;

    private AdimSonucu(boolean gecilebilir, int maliyet, boolean konumDegisir,
            int varisX, int varisY, boolean devamEdilebilir, boolean teslim) {
        this.gecilebilir = gecilebilir;
        this.maliyet = maliyet;
        this.konumDegisir = konumDegisir;
        this.varisX = varisX;
        this.varisY = varisY;
        this.devamEdilebilir = devamEdilebilir;
        this.teslim = teslim;
    }

    public static AdimSonucu engellendi() {
        return new AdimSonucu(false, 0, false, 0, 0, false, false);
    }

    public static AdimSonucu gecildi(int maliyet, int x, int y) {
        return new AdimSonucu(true, maliyet, true, x, y, true, false);
    }

    public static AdimSonucu savruldu(int maliyet) {
        return new AdimSonucu(true, maliyet, false, 0, 0, false, false);
    }

    public static AdimSonucu teslimEdildi(int maliyet, int x, int y) {
        return new AdimSonucu(true, maliyet, true, x, y, false, true);
    }

    public boolean isGecilebilir() {
        return gecilebilir;
    }

    public int getMaliyet() {
        return maliyet;
    }

    public boolean isKonumDegisir() {
        return konumDegisir;
    }

    public int getVarisX() {
        return varisX;
    }

    public int getVarisY() {
        return varisY;
    }

    public boolean isDevamEdilebilir() {
        return devamEdilebilir;
    }

    public boolean isTeslim() {
        return teslim;
    }
}
