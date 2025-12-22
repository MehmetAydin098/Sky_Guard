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
        if (getAgirlik() > 500000) {
            this.retNedeni = "Ağırlık limiti aşıldı! (Max 500.000kg)";
            System.out.println("RET: " + this.retNedeni);
            return false;
        }
        // [YENİ]: Görüş Mesafesi Kontrolü
        if (havaDurumu.getGorusMesafesi() < 800) {
            this.retNedeni = "Düşük görüş mesafesi (" + havaDurumu.getGorusMesafesi() + " < 800m)";
            System.out.println("RET: " + this.retNedeni);
            return false;
        }
        if (havaDurumu.isPistBuzlu()) {
            this.retNedeni = "Pist buzlu (Ağır tonaj riski)";
            return false;
        }
        if (havaDurumu.getRuzgarHizi() > 100) {
            this.retNedeni = "Rüzgar limiti aşıldı (" + havaDurumu.getRuzgarHizi() + " > 100 km/s)";
            return false;
        }
        if (pistUzunlugu < 2000) {
            this.retNedeni = "Pist yetersiz";
            return false;
        }
        return true;
    }
    // --- [PDF GEREKSİNİMİ]: Interface Metotlarının Override Edilmesi ---

    @Override
    public String durumRaporuVer() {
        // Her sınıf için buradaki ismi değiştirebilirsin (Helikopter için "Helikopter" yaz)
        return "Durum: " + getKuyrukNo() + " uçuşa hazır.";
    }

    @Override
    public void kuleyeBilgiVer(String mesaj) {
        System.out.println("KULEYE MESAJ [" + getKuyrukNo() + "]: " + mesaj);
    }
}