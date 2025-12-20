package com.example.skyguard.personel;

// [cite: 46] Abstract (Soyut) sınıf. Tek başına 'new Personel()' diyemezsin.
public abstract class Personel {
    // [cite: 21] Değişken tipleri (String, int)
    private String ad;
    private String soyad;
    private int personelID;

    // Yapıcı Metot
    public Personel(String ad, String soyad, int personelID) {
        this.ad = ad;
        this.soyad = soyad;
        this.personelID = personelID;
    }
    // [PDF EKSİK GİDERİLDİ]: Constructor Overloading (2. Sınıf Örneği)
    // Sadece İsim Soyisim ile personel oluşturma (ID otomatik 0 atanır)
    public Personel(String ad, String soyad) {
        this(ad, soyad, 0); // Diğer constructor'ı çağırır
    }

    // [cite: 47] Abstract Metot: Gövdesi yok.
    // Alt sınıflar (KuleGorevlisi) bu metodu kendine göre DOLDURMAK ZORUNDA.
    public abstract String gorevTanimiGetir();

    // Somut Metot: Tüm personellerde aynı çalışır
    public String getTamAd() {
        return ad + " " + soyad; // String birleştirme [cite: 29]
    }

    public int getPersonelID() { return personelID; }
}