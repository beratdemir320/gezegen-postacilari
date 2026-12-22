package gezegenpostacilari;

public class IleriKomutu extends Komut {

    private final int adimSayisi;

    public IleriKomutu() {
        this.adimSayisi = 0;
    }

    public IleriKomutu(int adimSayisi) {
        this.adimSayisi = adimSayisi;
    }

    @Override
    public String getAd() {
        return "ILERI";
    }

    @Override
    public Komut olustur(String[] parcalar, int satirNo) throws DosyaHatasiException {
        if (parcalar.length != 2) {
            throw new DosyaHatasiException(satirNo, "ILERI komutu tek bir sayi almali");
        }
        int n;
        try {
            n = Integer.parseInt(parcalar[1]);
        } catch (NumberFormatException e) {
            throw new DosyaHatasiException(satirNo, "ILERI icin gecersiz sayi: " + parcalar[1]);
        }
        if (n < Sabitler.ILERI_EN_AZ || n > Sabitler.ILERI_EN_FAZLA) {
            throw new DosyaHatasiException(satirNo, "ILERI adim sayisi "
                    + Sabitler.ILERI_EN_AZ + "-" + Sabitler.ILERI_EN_FAZLA + " arasinda olmali: " + n);
        }
        return new IleriKomutu(n);
    }

    @Override
    public void uygula(Robot robot, Harita harita) {
        robot.ileriGit(adimSayisi, harita);
    }
}
