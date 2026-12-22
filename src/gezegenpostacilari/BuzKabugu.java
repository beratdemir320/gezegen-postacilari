package gezegenpostacilari;

public class BuzKabugu extends Zemin {

    @Override
    public char getSembol() {
        return 'I';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        if (govde.getUcmaYetenegi() != null) {
            return AdimSonucu.gecildi(Sabitler.BUZ_UCAN_MALIYET, hedefX, hedefY);
        }

        if (govde.getKaymaYetenegi() != null) {
            // kızaklı buzun sonuna kadar kayıyor, bu tek adım sayılıyor
            int x = hedefX;
            int y = hedefY;
            boolean kaymayaDevam = true;
            while (kaymayaDevam) {
                int sonrakiX = x + yon.getDx();
                int sonrakiY = y + yon.getDy();
                if (harita.icindeMi(sonrakiX, sonrakiY)
                        && !harita.robotVarMi(sonrakiX, sonrakiY)
                        && harita.zeminAl(sonrakiX, sonrakiY).kaygandirMi()) {
                    x = sonrakiX;
                    y = sonrakiY;
                } else {
                    kaymayaDevam = false;
                }
            }
            // buzun hemen sonunda rampa varsa kayma orada bitiyor, kayma + teslim ödeniyor
            int sonX = x + yon.getDx();
            int sonY = y + yon.getDy();
            if (harita.icindeMi(sonX, sonY) && !harita.robotVarMi(sonX, sonY)) {
                AdimSonucu son = harita.zeminAl(sonX, sonY).adimHesapla(govde, harita, sonX, sonY, yon);
                if (son.isTeslim()) {
                    return AdimSonucu.teslimEdildi(Sabitler.BUZ_KAYMA_MALIYET + son.getMaliyet(), sonX, sonY);
                }
            }
            return AdimSonucu.gecildi(Sabitler.BUZ_KAYMA_MALIYET, x, y);
        }

        return AdimSonucu.gecildi(Sabitler.BUZ_MALIYET, hedefX, hedefY);
    }

    @Override
    public boolean kaygandirMi() {
        return true;
    }
}
