package com.example.skyguard.model;

import java.time.LocalDateTime;

public class KargoUcagi extends HavaAraci {

    public KargoUcagi(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik);
    }

    @Override
    public String getTipAdi() {
        return "Kargo Uçağı";
    }

    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") yük boşaltma alanına yönlendirildi.";
    }

    // YENİ EKLENEN KISIM: Kontrol Mantığı
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {
        // 1. Kural: Pist buzluysa Kargo uçağı ASLA kalkamaz (Kayma riski).
        if (havaDurumu.isPistBuzlu()) {
            System.out.println("RET: Pist buzlu, ağır tonajlı uçak kalkamaz.");
            return false;
        }

        // 2. Kural: Rüzgar limiti (Kargo uçakları 100 km/s'ye kadar dayanır).
        if (havaDurumu.getRuzgarHizi() > 100) {
            System.out.println("RET: Rüzgar çok şiddetli.");
            return false;
        }

        // 3. Kural: Pist uzunluğu (En az 2000m lazım).
        if (pistUzunlugu < 2000) {
            System.out.println("RET: Pist yetersiz.");
            return false;
        }

        return true; // Her şey yolundaysa izin ver.
    }

    @Override
    public void kuleyeBilgiVer(String mesaj) { System.out.println("Kargo Pilotu: " + mesaj); }
    @Override
    public String durumRaporuVer() { return "Yükleme tamamlandı."; }
}