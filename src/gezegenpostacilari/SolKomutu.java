package gezegenpostacilari;

public class SolKomutu extends Komut {

    @Override
    public String getAd() {
        return "SOL";
    }

    @Override
    public Komut olustur(String[] parcalar, int satirNo) throws DosyaHatasiException {
        if (parcalar.length != 1) {
            throw new DosyaHatasiException(satirNo, "SOL komutu parametre almaz");
        }
        return new SolKomutu();
    }

    @Override
    public void uygula(Robot robot, Harita harita) {
        robot.solaDon();
    }
}
