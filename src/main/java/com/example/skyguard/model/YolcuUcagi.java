package com.example.skyguard.model;

import java.time.LocalDateTime;

// YolcuUcagi, HavaAraci sınıfının tüm özelliklerini (Kuyruk No, Ağırlık vb.) miras alır.
// "extends" kelimesi ile bu bağlantıyı kuruyoruz.
public class YolcuUcagi extends HavaAraci {

    // --- KURUCU METOT (Constructor) ---
    public YolcuUcagi(String kuyrukNo, int agirlik) {
        // 'super' komutu ile gelen verileri üst sınıfa (HavaAraci) gönderiyoruz.
        // Çünkü değişkenler (field) orada tanımlı.
        super(kuyrukNo, agirlik);
    }

    // --- POLİMORFİZM (Override) BÖLÜMÜ ---

    // Her araç kendi tipini söyler. Burada "Yolcu Uçağı" olarak değiştiriyoruz.
    @Override
    public String getTipAdi() {
        return "Yolcu Uçağı";
    }

    // Loglama işlemi için interface metodunu dolduruyoruz.
    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") pist başına geçti.";
    }

    // --- EN ÖNEMLİ KISIM: KALKIŞ KONTROL MANTIĞI ---
    // Yolcu uçakları için güvenlik kuralları (Override edilmiş metot)
    @Override
    public boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu) {

        // 1. AĞIRLIK KONTROLÜ: Yolcu uçakları kargo uçaklarından daha hafiftir.
        // Limit: 350.000 kg
        if (getAgirlik() > 350000) {
            this.retNedeni = "Maksimum yolcu uçağı ağırlığı aşıldı! (Max 350 ton)";
            return false; // İzin yok
        }

        // 2. GÖRÜŞ MESAFESİ: Yolcu güvenliği için en az 1000m görüş gerekir.
        if (havaDurumu.getGorusMesafesi() < 1000) {
            this.retNedeni = "Görüş mesafesi yolcu uçuşu için riskli (< 1000m)";
            return false;
        }

        // 3. PİST DURUMU: Buzlu pistte yolcu uçağı kalkamaz (Kayma riski).
        if (havaDurumu.isPistBuzlu()) {
            this.retNedeni = "Pist buzlu! Yolcu güvenliği için kalkış iptal.";
            return false;
        }

        // 4. RÜZGAR KONTROLÜ: 80 km/s üzeri rüzgarda kalkış yasak.
        if (havaDurumu.getRuzgarHizi() > 80) {
            this.retNedeni = "Şiddetli rüzgar (" + havaDurumu.getRuzgarHizi() + " > 80 km/s)";
            return false;
        }

        // Eğer hiçbir "if" bloğuna girmediyse her şey yolundadır.
        return true;
    }

    // --- INTERFACE ZORUNLU METOTLARI ---

    @Override
    public String durumRaporuVer() {
        return "Yolcular kemerlerini bağladı, kalkış bekleniyor.";
    }

    @Override
    public void kuleyeBilgiVer(String mesaj) {
        // Kule ile pilot arasındaki iletişimi simüle eder
        System.out.println("Pilot (TK-1923): " + mesaj);
    }
}