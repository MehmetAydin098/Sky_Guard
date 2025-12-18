package com.example.skyguard.personel;

// [cite: 41, 43] Kalıtım: Personel sınıfının tüm özelliklerini miras alır.
public class KuleGorevlisi extends Personel {

    private String vardiyaSaati; // Örn: "08:00 - 16:00"
    private int yetkiSeviyesi;   // 1: Standart, 2: Yönetici

    // Yapıcı Metot
    public KuleGorevlisi(String ad, String soyad, int id, String vardiyaSaati, int yetkiSeviyesi) {
        super(ad, soyad, id); // [cite: 57] 'super' ile üst sınıfın (Personel) yapıcı metoduna veri yollarız.
        this.vardiyaSaati = vardiyaSaati;
        this.yetkiSeviyesi = yetkiSeviyesi;
    }

    // [cite: 54] Override (Polimorfizm): Üst sınıftaki soyut metodu somutlaştırıyoruz.
    @Override
    public String gorevTanimiGetir() {
        return "Hava Trafik Kontrolörü (Kule) - Seviye: " + yetkiSeviyesi;
    }

    // Görevliye özel metot: Yetki kontrolü
    // [cite: 28] Karşılaştırma operatörü (>=) kullanımı.
    public boolean isYonetici() {
        return this.yetkiSeviyesi >= 2;
    }

    // Getter
    public String getVardiyaSaati() { return vardiyaSaati; }
}