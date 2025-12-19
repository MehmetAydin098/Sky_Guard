package com.example.skyguard.model;

import java.time.LocalDateTime;

public class YolcuUcagi extends HavaAraci {

    // Yapıcı metot
    public YolcuUcagi(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik); // Atadaki değişkenleri doldurur
    }

    // Override (Polimorfizm)
    @Override
    public String getTipAdi() {
        return "Yolcu Uçağı";
    }

    // Interface Metodu (Loglanabilir'den geliyor)
    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") işlem gördü.";
    }

    // YENİ EKLENEN KISIM: Kontrol Mantığı
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {
        // Yolcu uçakları güvenlik gereği buzlu pistte ve çok sert rüzgarda kalkamaz.
        if (havaDurumu.isPistBuzlu()) {
            System.out.println("RET: Pist buzlu!");
            return false;
        }
        if (havaDurumu.getRuzgarHizi() > 80) {
            System.out.println("RET: Rüzgar limiti aşıldı (Max 80 km/s).");
            return false;
        }
        return true;
    }

    // Interface'deki opsiyonel metotlar (Boş bırakılabilir veya doldurulabilir)
    @Override
    public void kuleyeBilgiVer(String mesaj) { System.out.println("Yolcu Pilotu: " + mesaj); }
    @Override
    public String durumRaporuVer() { return "Yolcular hazır."; }
}