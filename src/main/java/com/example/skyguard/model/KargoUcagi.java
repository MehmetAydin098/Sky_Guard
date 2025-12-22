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

    // Kargo Uçağına Özel Kalkış Kontrolü
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {
        // Çok ağır olduğu için pist buzluysa kalkamaz
        if (havaDurumu.isPistBuzlu()) {
            this.retNedeni = "Pist buzlu (Kayma riski)";
            return false;
        }
        // Ağırlık limiti çok daha yüksek (500 ton)
        if (getAgirlik() > 500000) {
            this.retNedeni = "Ağırlık limiti aşıldı!";
            return false;
        }
        // Uzun piste ihtiyaç duyar
        if (pistUzunlugu < 2000) {
            this.retNedeni = "Pist kısa (Min 2000m gerekli)";
            return false;
        }
        return true;
    }

    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - Ağır tonajlı kargo uçağı sıraya alındı.";
    }

    public void kuleyeBilgiVer(String mesaj) {}
    public String durumRaporuVer() { return ""; }
}