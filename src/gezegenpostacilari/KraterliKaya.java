package gezegenpostacilari;

public class KraterliKaya extends Zemin {

    @Override
    public char getSembol() {
        return 'K';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        if (govde.getUcmaYetenegi() != null) {
            return AdimSonucu.gecildi(Sabitler.KAYA_UCAN_MALIYET, hedefX, hedefY);
        }

        if (govde.getAtlamaYetenegi() != null) {
            // sıçrayan kayanın arkasına atlıyor, oraya inemiyorsa önünde kalıyor
            int inisX = hedefX + yon.getDx();
            int inisY = hedefY + yon.getDy();
            if (harita.icindeMi(inisX, inisY)
                    && !harita.robotVarMi(inisX, inisY)
                    && harita.zeminAl(inisX, inisY).inisYapilabilirMi()) {
                // rampaya inerse atlama + teslim maliyeti birlikte ödeniyor (forumdaki cevap)
                AdimSonucu inis = harita.zeminAl(inisX, inisY).adimHesapla(govde, harita, inisX, inisY, yon);
                if (inis.isTeslim()) {
                    return AdimSonucu.teslimEdildi(Sabitler.KAYA_ATLAMA_MALIYET + inis.getMaliyet(), inisX, inisY);
                }
                return AdimSonucu.gecildi(Sabitler.KAYA_ATLAMA_MALIYET, inisX, inisY);
            }
            return AdimSonucu.engellendi();
        }

        return AdimSonucu.gecildi(Sabitler.KAYA_MALIYET, hedefX, hedefY);
    }

    @Override
    public boolean inisYapilabilirMi() {
        return false;
    }
}
