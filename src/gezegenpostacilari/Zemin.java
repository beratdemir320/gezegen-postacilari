package gezegenpostacilari;

public abstract class Zemin {

    public abstract char getSembol();

    public abstract AdimSonucu adimHesapla(Govde govde, Harita harita,
            int hedefX, int hedefY, Yon yon);

    public boolean inisYapilabilirMi() {
        return true;
    }

    public boolean kaygandirMi() {
        return false;
    }
}
