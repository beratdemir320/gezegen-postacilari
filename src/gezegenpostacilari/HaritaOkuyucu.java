package gezegenpostacilari;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class HaritaOkuyucu {

    private static final int DIZI_BOYUTU = Sabitler.ROBOT_EN_BUYUK_NO + 1;

    private final ZeminFabrikasi zeminFabrikasi = new ZeminFabrikasi();
    private final GovdeFabrikasi govdeFabrikasi = new GovdeFabrikasi();

    private int genislik = -1;
    private int yukseklik = -1;
    private int enerji = -1;
    private Govde[] robotGovdeleri = new Govde[DIZI_BOYUTU];
    private int[] robotTanimSatiri = new int[DIZI_BOYUTU];
    private int[] robotX = new int[DIZI_BOYUTU];
    private int[] robotY = new int[DIZI_BOYUTU];
    private boolean[] haritadaGoruldu = new boolean[DIZI_BOYUTU];
    private Zemin[][] zeminler;
    private boolean haritaBasladi = false;
    private int okunanHaritaSatiri = 0;

    public Harita oku(String dosyaYolu) throws IOException, DosyaHatasiException {
        BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaYolu));
        int satirNo = 0;
        try {
            String satir = okuyucu.readLine();
            while (satir != null) {
                satirNo++;
                String temiz = satir.trim();
                if (temiz.length() > 0 && !temiz.startsWith("#")) {
                    if (haritaBasladi) {
                        haritaSatiriIsle(temiz, satirNo);
                    } else {
                        baslikSatiriIsle(temiz, satirNo);
                    }
                }
                satir = okuyucu.readLine();
            }
        } finally {
            okuyucu.close();
        }

        sonKontroller(satirNo);
        return haritaOlustur();
    }

    private void baslikSatiriIsle(String satir, int satirNo) throws DosyaHatasiException {
        String[] parcalar = satir.split("\\s+");
        String anahtar = parcalar[0];

        if (anahtar.equals("BOYUT")) {
            if (genislik != -1) {
                throw new DosyaHatasiException(satirNo, "BOYUT ikinci kez tanimlanmis");
            }
            parcaSayisiKontrol(parcalar, 3, satirNo, "BOYUT g y");
            genislik = sayiOku(parcalar[1], satirNo);
            yukseklik = sayiOku(parcalar[2], satirNo);
            if (genislik <= 0 || yukseklik <= 0) {
                throw new DosyaHatasiException(satirNo, "Harita boyutu pozitif olmali");
            }
        } else if (anahtar.equals("ENERJI")) {
            if (enerji != -1) {
                throw new DosyaHatasiException(satirNo, "ENERJI ikinci kez tanimlanmis");
            }
            parcaSayisiKontrol(parcalar, 2, satirNo, "ENERJI e");
            enerji = sayiOku(parcalar[1], satirNo);
            if (enerji < 0) {
                throw new DosyaHatasiException(satirNo, "Enerji negatif olamaz");
            }
        } else if (anahtar.equals("ROBOT")) {
            robotSatiriIsle(parcalar, satirNo);
        } else if (anahtar.equals("HARITA")) {
            parcaSayisiKontrol(parcalar, 1, satirNo, "HARITA");
            if (genislik == -1) {
                throw new DosyaHatasiException(satirNo, "HARITA'dan once BOYUT tanimlanmali");
            }
            if (enerji == -1) {
                throw new DosyaHatasiException(satirNo, "HARITA'dan once ENERJI tanimlanmali");
            }
            zeminler = new Zemin[yukseklik][genislik];
            haritaBasladi = true;
        } else {
            throw new DosyaHatasiException(satirNo, "Bilinmeyen satir: " + satir);
        }
    }

    private void robotSatiriIsle(String[] parcalar, int satirNo) throws DosyaHatasiException {
        parcaSayisiKontrol(parcalar, 3, satirNo, "ROBOT n GOVDE");
        int no = sayiOku(parcalar[1], satirNo);
        if (no < Sabitler.ROBOT_EN_KUCUK_NO || no > Sabitler.ROBOT_EN_BUYUK_NO) {
            throw new DosyaHatasiException(satirNo, "Robot numarasi "
                    + Sabitler.ROBOT_EN_KUCUK_NO + "-" + Sabitler.ROBOT_EN_BUYUK_NO + " arasinda olmali: " + no);
        }
        if (robotGovdeleri[no] != null) {
            throw new DosyaHatasiException(satirNo, no + " numarali robot ikinci kez tanimlanmis");
        }
        Govde govde = govdeFabrikasi.govdeBul(parcalar[2]);
        if (govde == null) {
            throw new DosyaHatasiException(satirNo, "Bilinmeyen govde: " + parcalar[2]);
        }
        robotGovdeleri[no] = govde;
        robotTanimSatiri[no] = satirNo;
    }

    private void haritaSatiriIsle(String satir, int satirNo) throws DosyaHatasiException {
        if (okunanHaritaSatiri >= yukseklik) {
            throw new DosyaHatasiException(satirNo, "Harita " + yukseklik + " satirdan fazla");
        }
        if (satir.length() != genislik) {
            throw new DosyaHatasiException(satirNo, "Harita satiri " + genislik
                    + " karakter olmali, " + satir.length() + " karakter var");
        }

        int y = okunanHaritaSatiri;
        for (int x = 0; x < satir.length(); x++) {
            char c = satir.charAt(x);
            if (c >= '1' && c <= '9') {
                robotKonumuKaydet(c - '0', x, y, satirNo);
                zeminler[y][x] = zeminFabrikasi.getDuzZemin();
            } else {
                Zemin zemin = zeminFabrikasi.zeminBul(c);
                if (zemin == null) {
                    throw new DosyaHatasiException(satirNo, "Harita disi karakter: '" + c + "' (sutun " + x + ")");
                }
                zeminler[y][x] = zemin;
            }
        }
        okunanHaritaSatiri++;
    }

    private void robotKonumuKaydet(int no, int x, int y, int satirNo) throws DosyaHatasiException {
        if (robotGovdeleri[no] == null) {
            throw new DosyaHatasiException(satirNo, no + " numarali robot ROBOT satirinda tanimlanmamis");
        }
        if (haritadaGoruldu[no]) {
            throw new DosyaHatasiException(satirNo, "Haritada ikinci bir " + no + " var");
        }
        haritadaGoruldu[no] = true;
        robotX[no] = x;
        robotY[no] = y;
    }

    private void sonKontroller(int sonSatirNo) throws DosyaHatasiException {
        if (!haritaBasladi) {
            throw new DosyaHatasiException(sonSatirNo, "HARITA satiri bulunamadi");
        }
        if (okunanHaritaSatiri < yukseklik) {
            throw new DosyaHatasiException(sonSatirNo, "Harita eksik: " + yukseklik
                    + " satir bekleniyordu, " + okunanHaritaSatiri + " satir okundu");
        }
        for (int no = Sabitler.ROBOT_EN_KUCUK_NO; no <= Sabitler.ROBOT_EN_BUYUK_NO; no++) {
            if (robotGovdeleri[no] != null && !haritadaGoruldu[no]) {
                throw new DosyaHatasiException(robotTanimSatiri[no], no + " numarali robot haritada yok");
            }
        }
    }

    private Harita haritaOlustur() {
        Harita harita = new Harita(genislik, yukseklik, zeminler);
        for (int no = Sabitler.ROBOT_EN_KUCUK_NO; no <= Sabitler.ROBOT_EN_BUYUK_NO; no++) {
            if (robotGovdeleri[no] != null) {
                harita.robotEkle(new Robot(no, robotGovdeleri[no], robotX[no], robotY[no], enerji));
            }
        }
        return harita;
    }

    private void parcaSayisiKontrol(String[] parcalar, int beklenen, int satirNo, String bicim)
            throws DosyaHatasiException {
        if (parcalar.length != beklenen) {
            throw new DosyaHatasiException(satirNo, "Hatali bicim, beklenen: " + bicim);
        }
    }

    private int sayiOku(String metin, int satirNo) throws DosyaHatasiException {
        try {
            return Integer.parseInt(metin);
        } catch (NumberFormatException e) {
            throw new DosyaHatasiException(satirNo, "Sayi bekleniyordu: " + metin);
        }
    }
}
