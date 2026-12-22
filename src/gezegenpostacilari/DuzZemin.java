package gezegenpostacilari;

public class DuzZemin extends Zemin {

    @Override
    public char getSembol() {
        return '.';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        return AdimSonucu.gecildi(Sabitler.DUZ_MALIYET, hedefX, hedefY);
    }
}
