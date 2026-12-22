package gezegenpostacilari;

import java.util.ArrayList;

public class Simulasyon {

    private final Harita harita;
    private final ArrayList<Komut> komutlar;

    public Simulasyon(Harita harita, ArrayList<Komut> komutlar) {
        this.harita = harita;
        this.komutlar = komutlar;
    }

    public void calistir() {
        ArrayList<Robot> robotlar = harita.getRobotlar();
        // her komutu sırayla tüm robotlara uyguluyoruz (önce 1, sonra 2...)
        for (int k = 0; k < komutlar.size(); k++) {
            Komut komut = komutlar.get(k);
            for (int r = 0; r < robotlar.size(); r++) {
                Robot robot = robotlar.get(r);
                if (robot.aktifMi()) {
                    komut.uygula(robot, harita);
                }
            }
        }
    }

    public void sonucuYazdir() {
        ArrayList<Robot> robotlar = harita.getRobotlar();
        int teslimSayisi = 0;
        int toplamEnerji = 0;
        for (int i = 0; i < robotlar.size(); i++) {
            Robot robot = robotlar.get(i);
            System.out.println(robot.bilgiSatiri());
            if (robot.teslimEttiMi()) {
                teslimSayisi++;
            }
            toplamEnerji += robot.getEnerji();
        }
        System.out.println("TESLIM " + teslimSayisi);
        System.out.println("KALAN_ENERJI " + toplamEnerji);
    }
}
