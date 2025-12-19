package com.example.skyguard.util;

import java.util.LinkedList;
import java.util.Queue;

//  Generic Sınıf Tanımı (<T>)
// Bu sınıf, içine ne atarsan (T) onu sıraya dizer.
public class HavaKuyrugu<T> {

    // Java'nın hazır kuyruk yapısını kullanıyoruz
    private Queue<T> kuyruk = new LinkedList<>();

    // Kuyruğa eleman ekleme
    public void ekle(T eleman) {
        kuyruk.add(eleman);
        System.out.println("Kuyruğa eklendi. Sırada bekleyen sayısı: " + kuyruk.size());
    }

    // Kuyruktan eleman alma (İlk giren ilk çıkar)
    public T siradakiniGetir() {
        return kuyruk.poll(); // Kuyruk boşsa null döner
    }

    // Kuyruk boş mu kontrolü
    public boolean bosMu() {
        return kuyruk.isEmpty();
    }
}
    // Genel amacımız havada 4 uçak var ama tek pist varsa burda sıraya alma işlemi yapıyoruz .