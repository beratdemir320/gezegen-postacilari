package gezegenpostacilari;

public class TozFirtinasi extends Zemin {

    @Override
    public char getSembol() {
        return 'T';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        // havalı robot burada savruluyor, olduğu yerde kalıyor
        if (govde.getUcmaYetenegi() != null) {
            return AdimSonucu.savruldu(Sabitler.TOZ_UCAN_MALIYET);
        }
        return AdimSonucu.gecildi(Sabitler.TOZ_MALIYET, hedefX, hedefY);
    }
}
