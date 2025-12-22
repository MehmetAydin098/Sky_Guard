package com.example.skyguard.interfaces;

import com.example.skyguard.model.HavaDurumu;

/**
 * Hava araçlarının kule tarafından denetlenebilmesi için gereken
 * temel yetenekleri ve kuralları tanımlayan arayüz (Interface).
 * Bu arayüzü uygulayan (implement) tüm sınıflar, aşağıdaki metotları
 * kendi iç işleyişlerine göre tanımlamak zorundadır.
 */
public interface KontrolEdilebilir {

    /**
     * Aracın mevcut hava ve pist koşullarında kalkış yapıp yapamayacağını denetler.
     * @param havaDurumu Anlık meteorolojik veriler.
     * @param pistUzunlugu Pistin metre cinsinden uzunluğu.
     * @return Kalkış güvenliyse true, riskliyse false döner.
     */
    boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu);

    /**
     * Aracın o anki operasyonel durumunu (Hazır, Bakımda, Arızalı vb.) bildirir.
     * @return Durum mesajı.
     */
    String durumRaporuVer();

    /**
     * Hava trafik kontrol kulesine tek yönlü bilgi mesajı gönderir.
     * @param mesaj İletilecek metin.
     */
    void kuleyeBilgiVer(String mesaj);
}