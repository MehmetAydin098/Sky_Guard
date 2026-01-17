package com.example.skyguard.util;

import com.example.skyguard.model.HavaAraci;
import java.util.ArrayList;
import java.util.List;

/**
 * Hava araçlarının kalkış sırasını yöneten Jenerik (Generic) sınıf.
 * <T> Listenin tutacağı veri tipi (Sadece HavaAraci ve alt sınıfları olabilir).
 */
// [Generic Class]: <T extends HavaAraci> ifadesi "Bounded Type" (Sınırlı Tip) parametresidir.
// Bu listeye String veya Integer eklenemez, sadece Uçak/Helikopter eklenebilir (Type Safety).
public class HavaKuyrugu<T extends HavaAraci> {

    // T tipinde nesneleri tutan dinamik liste (ArrayList)
    private List<T> kuyrukListesi = new ArrayList<>();

    // Kuyruğun sonuna araç ekler
    public void kuyrugaEkle(T arac) {
        kuyrukListesi.add(arac);
        System.out.println(arac.getKuyrukNo() + " kuyruğa eklendi.");
    }

    // [FIFO - First In First Out]: İlk giren ilk çıkar mantığı.
    // Listenin başındaki (0. indeks) aracı getirir ve listeden siler.
    public T siradakiAraciKaldir() {
        if (kuyrukListesi.isEmpty()) {
            return null;
        }
        return kuyrukListesi.remove(0);
    }

    // Kuyruk boş mu kontrolü
    public boolean kuyrukBosMu() {
        return kuyrukListesi.isEmpty();
    }

    // Sırada bekleyen araç sayısı
    public int bekleyenAracSayisi() {
        return kuyrukListesi.size();
    }

    // Konsola liste dökümü yapar
    public void kuyruguYazdir() {
        System.out.println("--- KALKIŞ BEKLEYENLER ---");
        for (T arac : kuyrukListesi) {
            System.out.println("- " + arac.getKuyrukNo());
        }
    }

    // Listede belirli bir kuyruk numarasına sahip uçak var mı diye arar
    public boolean kuyruktaVarMi(String kuyrukNo) {
        for (T arac : kuyrukListesi) {
            if (arac.getKuyrukNo().equals(kuyrukNo)) {
                return true;
            }
        }
        return false;
    }
}