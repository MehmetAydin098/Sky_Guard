package com.example.skyguard.model;

import com.example.skyguard.exception.HataliVeriException;

/**
 * Uçuş güvenliğini etkileyen anlık meteorolojik verileri temsil eden sınıf.
 * Rüzgar, görüş mesafesi ve pist durumu gibi kritik parametreleri kapsüller.
 */
public class HavaDurumu {

    private int ruzgarHizi;       // km/saat cinsinden
    private int gorusMesafesi;    // metre cinsinden
    private boolean yagisli;      // Yağış durumu (Kar/Yağmur)
    private boolean pistBuzlu;    // Pist yüzey durumu

    /**
     * Tüm hava durumu parametreleri ile nesne oluşturur.
     */
    public HavaDurumu(int ruzgarHizi, int gorusMesafesi, boolean yagisli, boolean pistBuzlu) throws HataliVeriException {
        //Doğrudan eşitlemek yerine Setter çağırıyoruz ki kontrol yapılsın.
        setRuzgarHizi(ruzgarHizi);
        this.gorusMesafesi = gorusMesafesi;
        this.yagisli = yagisli;
        this.pistBuzlu = pistBuzlu;
    }

    /**
     * Constructor Overloading: Hızlı test için sadece rüzgar hızı ile nesne oluşturur.
     * Diğer değerler varsayılan olarak (Görüş: 10km, Yağış: Yok, Buz: Yok) atanır.
     */
    public HavaDurumu(int ruzgarHizi) throws HataliVeriException {
        this(ruzgarHizi, 10000, false, false);
    }

    // --- Erişim (Getter) Metotları ---

    public int getRuzgarHizi() { return ruzgarHizi; }
    public int getGorusMesafesi() { return gorusMesafesi; }
    public boolean isYagisli() { return yagisli; }
    public boolean isPistBuzlu() { return pistBuzlu; }

    // --- Değiştirme (Setter) Metotları ve Validasyon ---

    /**
     * Rüzgar hızını günceller.
     * Eğer negatif değer girilirse fırlatılır.
     */
    public void setRuzgarHizi(int ruzgarHizi) throws HataliVeriException {
        // Rüzgar hızı 0 dan düşük olunca HATA fırlatıyoruz!
        if (ruzgarHizi < 0) {
            throw new HataliVeriException("Hata: Rüzgar hızı 0'dan küçük olamaz! (Girilen: " + ruzgarHizi + ")");
        }
        this.ruzgarHizi = ruzgarHizi;
    }
}