package com.example.skyguard.model;
import java.time.LocalDateTime;

public class Helikopter extends HavaAraci {

    public Helikopter(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik); // Verileri üst sınıfa (HavaAraci) gönder
    }

    @Override
    public String getTipAdi() {
        return "Helikopter";
    }

    // Helikoptere Özel Kalkış Kontrolü
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {
        // 1. Ağırlık Kontrolü
        if (getAgirlik() > 15000) {
            this.retNedeni = "Ağırlık limiti aşıldı! (Max 15.000kg)";
            return false;
        }
        // 2. Görüş Mesafesi (Sisli havada kalkamaz)
        if (havaDurumu.getGorusMesafesi() < 500) {
            this.retNedeni = "Görüş mesafesi yetersiz (< 500m)";
            return false;
        }
        // 3. Rüzgar Limiti
        if (havaDurumu.getRuzgarHizi() > 60) {
            this.retNedeni = "Rüzgar çok şiddetli (> 60 km/s)";
            return false;
        }
        if (havaDurumu.isYagisli()) {
            setRetNedeni("Yağışlı havada görüş kaybı riski var.");
            return false; // İzin yok
        }
        return true; // Her şey yolunda
    }

    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " sıraya alındı.";
    }

    // Interface zorunluluğu (Kullanılmıyor ama durmalı)
    public void kuleyeBilgiVer(String mesaj) {}
    public String durumRaporuVer() { return ""; }
}