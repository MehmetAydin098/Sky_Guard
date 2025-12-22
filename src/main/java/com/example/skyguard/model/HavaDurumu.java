package com.example.skyguard.model;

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
     * @param ruzgarHizi Rüzgar hızı (km/s).
     * @param gorusMesafesi Görüş mesafesi (m).
     * @param yagisli Yağış var mı?
     * @param pistBuzlu Pist buzlu mu?
     */
    public HavaDurumu(int ruzgarHizi, int gorusMesafesi, boolean yagisli, boolean pistBuzlu) {
        this.ruzgarHizi = ruzgarHizi;
        this.gorusMesafesi = gorusMesafesi;
        this.yagisli = yagisli;
        this.pistBuzlu = pistBuzlu;
    }

    /**
     * Constructor Overloading: Hızlı test için sadece rüzgar hızı ile nesne oluşturur.
     * Diğer değerler varsayılan olarak (Görüş: 10km, Yağış: Yok, Buz: Yok) atanır.
     * @param ruzgarHizi Rüzgar hızı (km/s).
     */
    public HavaDurumu(int ruzgarHizi) {
        this(ruzgarHizi, 10000, false, false);
    }

    // --- Erişim (Getter) Metotları ---

    public int getRuzgarHizi() { return ruzgarHizi; }
    public int getGorusMesafesi() { return gorusMesafesi; }
    public boolean isYagisli() { return yagisli; }
    public boolean isPistBuzlu() { return pistBuzlu; }

    // --- Değiştirme (Setter) Metotları ve Validasyon ---

    /**
     * Rüzgar hızını günceller. Negatif değer girilirse 0 olarak düzeltilir.
     * @param ruzgarHizi Yeni rüzgar hızı.
     */
    public void setRuzgarHizi(int ruzgarHizi) {
        if (ruzgarHizi < 0) {
            System.out.println("Hata: Rüzgar hızı 0'dan küçük olamaz!");
            this.ruzgarHizi = 0;
        } else {
            this.ruzgarHizi = ruzgarHizi;
        }
    }

    public void setGorusMesafesi(int gorusMesafesi) {
        if (gorusMesafesi < 0) {
            System.out.println("Hata: Görüş mesafesi negatif olamaz.");
            this.gorusMesafesi = 0;
        } else {
            this.gorusMesafesi = gorusMesafesi;
        }
    }

    public void setYagisli(boolean yagisli) {
        if (this.ruzgarHizi == 0 && yagisli) {
            System.out.println("Bilgi: Rüzgarsız havada yağış kaydı girildi.");
        }
        this.yagisli = yagisli;
    }
}