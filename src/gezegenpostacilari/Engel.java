package gezegenpostacilari;

public class Engel extends Zemin {

    @Override
    public char getSembol() {
        return 'X';
    }

    @Override
    public AdimSonucu adimHesapla(Govde govde, Harita harita, int hedefX, int hedefY, Yon yon) {
        return AdimSonucu.engellendi();
    }

    @Override
    public boolean inisYapilabilirMi() {
        return false;
    }
}
