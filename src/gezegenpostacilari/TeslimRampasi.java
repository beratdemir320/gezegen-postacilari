package gezegenpostacilari;

public class TeslimRampasi extends Zemin {

    @Override
    public char getSembol() {
        return 'H';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        return AdimSonucu.teslimEdildi(Sabitler.TESLIM_MALIYET, hedefX, hedefY);
    }
}
