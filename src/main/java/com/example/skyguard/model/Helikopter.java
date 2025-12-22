package com.example.skyguard.model;

import java.time.LocalDateTime;

public class Helikopter extends HavaAraci {

    public Helikopter(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik);
    }

    @Override
    public String getTipAdi() {
        return "Helikopter";
    }

    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") dikey iniş/kalkış yaptı.";
    }

    // YENİ EKLENEN KISIM: Kontrol Mantığı
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {
        if (getAgirlik() > 15000) {
            this.retNedeni = "Ağırlık limiti aşıldı! (Max 15.000kg)";
            System.out.println("RET: " + this.retNedeni);
            return false;
        }
        // [YENİ]: Görüş Mesafesi Kontrolü
        if (havaDurumu.getGorusMesafesi() < 500) {
            this.retNedeni = "Düşük görüş (Sisli hava) (" + havaDurumu.getGorusMesafesi() + " < 500m)";
            System.out.println("RET: " + this.retNedeni);
            return false;
        }
        if (havaDurumu.getRuzgarHizi() > 60) {
            this.retNedeni = "Şiddetli rüzgar (" + havaDurumu.getRuzgarHizi() + " > 60 km/s)";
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