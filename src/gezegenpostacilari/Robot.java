package gezegenpostacilari;

public class Robot {

    private final int numara;
    private final Govde govde;
    private int x;
    private int y;
    private Yon yon;
    private int enerji;
    private Durum durum;

    public Robot(int numara, Govde govde, int x, int y, int baslangicEnerjisi) {
        this.numara = numara;
        this.govde = govde;
        this.x = x;
        this.y = y;
        this.yon = Yon.DOGU;
        this.enerji = baslangicEnerjisi;
        this.durum = Durum.AKTIF;
    }

    public void sagaDon() {
        yon = yon.sagdakiYon();
    }

    public void solaDon() {
        yon = yon.soldakiYon();
    }

    // adım adım ilerliyor, her adımda gideceği zemine ne olacağını soruyor
    public void ileriGit(int adimSayisi, Harita harita) {
        int atilanAdim = 0;
        boolean devam = true;

        while (devam && atilanAdim < adimSayisi) {
            int hedefX = x + yon.getDx();
            int hedefY = y + yon.getDy();

            if (!harita.icindeMi(hedefX, hedefY) || harita.robotVarMi(hedefX, hedefY)) {
                devam = false;
            } else {
                Zemin hedefZemin = harita.zeminAl(hedefX, hedefY);
                AdimSonucu sonuc = hedefZemin.adimHesapla(govde, harita, hedefX, hedefY, yon);
                devam = adimiUygula(sonuc);
            }
            atilanAdim++;
        }
    }

    private boolean adimiUygula(AdimSonucu sonuc) {
        if (!sonuc.isGecilebilir()) {
            return false;
        }

        // enerjisi yetmiyorsa o adımı atamıyor
        if (enerji < sonuc.getMaliyet()) {
            durum = Durum.ENERJISIZ;
            return false;
        }

        enerji = enerji - sonuc.getMaliyet();

        if (sonuc.isKonumDegisir()) {
            x = sonuc.getVarisX();
            y = sonuc.getVarisY();
        }

        if (sonuc.isTeslim()) {
            durum = Durum.TESLIM;
            return false;
        }

        return sonuc.isDevamEdilebilir();
    }

    public boolean aktifMi() {
        return durum == Durum.AKTIF;
    }

    public boolean haritadaMi() {
        return durum != Durum.TESLIM;
    }

    public boolean teslimEttiMi() {
        return durum == Durum.TESLIM;
    }

    public boolean konumdaMi(int kx, int ky) {
        return x == kx && y == ky;
    }

    public int getNumara() {
        return numara;
    }

    public int getEnerji() {
        return enerji;
    }

    public String bilgiSatiri() {
        return "ROBOT " + numara + " " + govde.getAd()
                + " KONUM " + x + " " + y
                + " YON " + yon.getHarf()
                + " ENERJI " + enerji
                + " DURUM " + durum;
    }
}
