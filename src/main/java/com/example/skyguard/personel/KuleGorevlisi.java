package com.example.skyguard.personel;

/**
 * Kule görevlisi işlemlerini yöneten sınıf.
 * Personel sınıfından miras (inheritance) alır.
 */
public class KuleGorevlisi extends Personel {

    private String vardiyaSaati; // Örn: "08:00 - 16:00"
    private int yetkiSeviyesi;   // 1: Standart, 2: Yönetici

    /**
     * Kule görevlisini oluşturur ve temel bilgileri üst sınıfa iletir.
     */
    public KuleGorevlisi(String ad, String soyad, int id, String vardiyaSaati, int yetkiSeviyesi) {
        super(ad, soyad, id); // Personel sınıfının yapıcı metodunu çağırır
        this.vardiyaSaati = vardiyaSaati;
        this.yetkiSeviyesi = yetkiSeviyesi;
    }

    // Personel sınıfındaki abstract metodu burada somutlaştırıyoruz
    @Override
    public String gorevTanimiGetir() {
        return "Hava Trafik Kontrolörü (Kule) - Seviye: " + yetkiSeviyesi;
    }

    // Görevlinin yönetici yetkisine (Seviye 2+) sahip olup olmadığını denetler
    public boolean isYonetici() {
        return this.yetkiSeviyesi >= 2;
    }

    public String getVardiyaSaati() {
        return vardiyaSaati;
    }
}