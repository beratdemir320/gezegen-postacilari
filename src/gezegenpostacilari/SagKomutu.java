package gezegenpostacilari;

public class SagKomutu extends Komut {

    @Override
    public String getAd() {
        return "SAG";
    }

    @Override
    public Komut olustur(String[] parcalar, int satirNo) throws DosyaHatasiException {
        if (parcalar.length != 1) {
            throw new DosyaHatasiException(satirNo, "SAG komutu parametre almaz");
        }
        return new SagKomutu();
    }

    @Override
    public void uygula(Robot robot, Harita harita) {
        robot.sagaDon();
    }
}
