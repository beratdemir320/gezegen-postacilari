package gezegenpostacilari;

import java.util.ArrayList;

public class Harita {

    private final int genislik;
    private final int yukseklik;
    private final Zemin[][] zeminler;
    private final ArrayList<Robot> robotlar = new ArrayList<Robot>();

    public Harita(int genislik, int yukseklik, Zemin[][] zeminler) {
        this.genislik = genislik;
        this.yukseklik = yukseklik;
        this.zeminler = zeminler;
    }

    public void robotEkle(Robot robot) {
        robotlar.add(robot);
    }

    public boolean icindeMi(int x, int y) {
        return x >= 0 && x < genislik && y >= 0 && y < yukseklik;
    }

    public Zemin zeminAl(int x, int y) {
        return zeminler[y][x];
    }

    public boolean robotVarMi(int x, int y) {
        for (int i = 0; i < robotlar.size(); i++) {
            Robot r = robotlar.get(i);
            if (r.haritadaMi() && r.konumdaMi(x, y)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Robot> getRobotlar() {
        return robotlar;
    }

    public int getGenislik() {
        return genislik;
    }

    public int getYukseklik() {
        return yukseklik;
    }
}
