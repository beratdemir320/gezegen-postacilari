package gezegenpostacilari;

public class MetanGolu extends Zemin {

    @Override
    public char getSembol() {
        return '~';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        if (govde.getUcmaYetenegi() != null) {
            return AdimSonucu.gecildi(Sabitler.GOL_UCAN_MALIYET, hedefX, hedefY);
        }
        return AdimSonucu.engellendi();
    }

    @Override
    public boolean inisYapilabilirMi() {
        return false;
    }
}
