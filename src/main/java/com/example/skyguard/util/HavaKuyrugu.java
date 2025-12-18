package com.example.skyguard.util;

import com.example.skyguard.model.HavaAraci;
import java.util.ArrayList;
import java.util.List;

// <T extends HavaAraci> DEMEK:
// "Bu liste içine her şeyi koyamazsın (String, Sayı vs. olmaz).
// Sadece 'HavaAraci' ve onun çocuklarını (Helikopter, YolcuUcagi) koyabilirsin."
// Bu sayede Tip Güvenliği (Type Safety) sağlıyoruz.

public class HavaKuyrugu<T extends HavaAraci> {

    // T tipinde (yani HavaAraci türünde) bir liste
    private List<T> kuyrukListesi = new ArrayList<>();

    // Kuyruğa araç ekleme metodu
    public void kuyrugaEkle(T arac) {
        kuyrukListesi.add(arac);
        System.out.println(arac.getKuyrukNo() + " kuyruğa eklendi.");
    }

    // Sıradaki aracı getirip listeden silen metot (FIFO: İlk giren ilk çıkar)
    public T siradakiAraciKaldir() {
        if (kuyrukListesi.isEmpty()) {
            return null;
        }
        // Listenin 0. elemanını (en baştakini) al ve sil
        return kuyrukListesi.remove(0);
    }

    // Kuyruğun dolu olup olmadığını kontrol et
    public boolean kuyrukBosMu() {
        return kuyrukListesi.isEmpty();
    }

    // Kuyruktaki araç sayısını ver
    public int bekleyenAracSayisi() {
        return kuyrukListesi.size();
    }

    // Kuyruktaki tüm araçları yazdır (Rapor için)
    public void kuyruguYazdir() {
        System.out.println("--- KALKIŞ BEKLEYENLER ---");
        for (T arac : kuyrukListesi) {
            // HavaAraci sınıfında getBilgi() gibi bir metot olduğunu varsayıyoruz
            System.out.println("- " + arac.getKuyrukNo());
        }
    }
}