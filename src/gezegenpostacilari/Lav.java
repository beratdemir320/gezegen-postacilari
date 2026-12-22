package gezegenpostacilari;

// bizim eklediğimiz zemin, haritada L harfiyle gösteriliyor
public class Lav extends Zemin {

    @Override
    public char getSembol() {
        return 'L';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        if (govde.getUcmaYetenegi() != null) {
            return AdimSonucu.gecildi(Sabitler.LAV_UCAN_MALIYET, hedefX, hedefY);
        }
        return AdimSonucu.gecildi(Sabitler.LAV_MALIYET, hedefX, hedefY);
    }

    @Override
    public boolean inisYapilabilirMi() {
        return false;
    }
}
