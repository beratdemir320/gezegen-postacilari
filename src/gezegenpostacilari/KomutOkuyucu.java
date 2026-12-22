package gezegenpostacilari;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class KomutOkuyucu {

    private final KomutFabrikasi fabrika = new KomutFabrikasi();

    public ArrayList<Komut> oku(String dosyaYolu) throws IOException, DosyaHatasiException {
        ArrayList<Komut> komutlar = new ArrayList<Komut>();
        BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaYolu));
        int satirNo = 0;
        try {
            String satir = okuyucu.readLine();
            while (satir != null) {
                satirNo++;
                String temiz = aciklamayiSil(satir).trim();
                if (temiz.length() > 0) {
                    String[] parcalar = temiz.split("\\s+");
                    Komut ornek = fabrika.komutBul(parcalar[0]);
                    if (ornek == null) {
                        throw new DosyaHatasiException(satirNo, "Bilinmeyen komut: " + parcalar[0]);
                    }
                    komutlar.add(ornek.olustur(parcalar, satirNo));
                }
                satir = okuyucu.readLine();
            }
        } finally {
            okuyucu.close();
        }
        return komutlar;
    }

    private String aciklamayiSil(String satir) {
        int indeks = satir.indexOf('#');
        if (indeks >= 0) {
            return satir.substring(0, indeks);
        }
        return satir;
    }
}
