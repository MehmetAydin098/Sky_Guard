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
        if (getAgirlik() > 350000) {
            this.retNedeni = "Ağırlık limiti aşıldı! (Max 350.000kg)";
            System.out.println("RET: " + this.retNedeni);
            return false;
        }
        // [YENİ]: Görüş Mesafesi Kontrolü
        if (havaDurumu.getGorusMesafesi() < 1000) {
            this.retNedeni = "Düşük görüş mesafesi (" + havaDurumu.getGorusMesafesi() + " < 1000m)";
            System.out.println("RET: " + this.retNedeni);
            return false;
        }



        if (havaDurumu.isPistBuzlu()) {
            this.retNedeni = "Pist buzlu (Güvenlik Riski)"; // <--- NOT ALDIK
            System.out.println("RET: " + this.retNedeni);
            return false;
        }
        if (havaDurumu.getRuzgarHizi() > 80) {
            this.retNedeni = "Rüzgar limiti aşıldı (" + havaDurumu.getRuzgarHizi() + " > 80 km/s)"; // <--- NOT ALDIK
            System.out.println("RET: " + this.retNedeni);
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