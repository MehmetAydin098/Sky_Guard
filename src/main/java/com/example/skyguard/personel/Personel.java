package com.example.skyguard.personel;

/**
 * Havalimanı çalışanları için ortak özellikleri barındıran temel sınıf.
 */
// [Abstract Class]: Bu sınıf soyuttur, tek başına 'new' ile üretilemez. Sadece miras alınabilir.
public abstract class Personel {

    // [Encapsulation]: Veriler 'private' yapılarak dışarıdan doğrudan erişime kapatıldı.
    private String ad;
    private String soyad;
    private int personelID;

    // [Constructor]: Nesne oluşturulurken çalışan ve ilk değerleri atayan yapıcı metot.
    public Personel(String ad, String soyad, int personelID) {
        this.ad = ad;
        this.soyad = soyad;
        this.personelID = personelID;
    }

    // [Constructor Overloading]: Aynı isimli metodun farklı parametrelerle tekrar yazılması.
    // Eğer ID girilmezse, diğer constructor'ı çağırarak ID'yi otomatik 0 yapar.
    public Personel(String ad, String soyad) {
        this(ad, soyad, 0);
    }

    // [Abstract Method]: Gövdesi yoktur (süslü parantez yok).
    // Kural: Bu sınıfı miras alan herkes, bu metodu kendi içinde yazmak (Override etmek) ZORUNDADIR.
    public abstract String gorevTanimiGetir();

    // --- Getter Metotları ---
    // Private olan değişkenleri dışarıya güvenli bir şekilde okutmak için açılan kapılar.

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getTamAd() {
        return ad + " " + soyad;
    }

    public int getPersonelID() {
        return personelID;
    }
}