/*
 * Ad Soyad   : Reşit Berat Demir
 * Ders       : Programlama Laboratuvarı 1
 * Proje      : Proje 2 - Gezegen Postacıları
 */
package gezegenpostacilari;

import java.io.IOException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Kullanim: java Main <harita.txt> <komutlar.txt>");
            return;
        }

        Harita harita;
        ArrayList<Komut> komutlar;

        // dosyalarda hata varsa simülasyona hiç girmeden çıkıyoruz
        try {
            harita = new HaritaOkuyucu().oku(args[0]);
        } catch (DosyaHatasiException e) {
            System.out.println("HATA (" + args[0] + ") " + e.getMessage());
            return;
        } catch (IOException e) {
            System.out.println("HATA: Dosya okunamadi: " + args[0]);
            return;
        }

        try {
            komutlar = new KomutOkuyucu().oku(args[1]);
        } catch (DosyaHatasiException e) {
            System.out.println("HATA (" + args[1] + ") " + e.getMessage());
            return;
        } catch (IOException e) {
            System.out.println("HATA: Dosya okunamadi: " + args[1]);
            return;
        }

        Simulasyon simulasyon = new Simulasyon(harita, komutlar);
        simulasyon.calistir();
        simulasyon.sonucuYazdir();
    }
}
