package com.example.skyguard.model;

public class HavaDurumu {
    // [cite: 32] Tüm değişkenler private (Kapsülleme Kuralı).
    // Dışarıdan kimse kafasına göre 'hava.ruzgarHizi = -500' diyemesin diye.
    private int ruzgarHizi;       // km/saat
    private int gorusMesafesi;    // metre
    private boolean yagisli;      // true: Yağış var, false: Yok
    private boolean pistBuzlu;    // true: Pist kaygan

    // [cite: 35] Constructor Overloading (Aşırı Yükleme) - Seçenek 1: Tam Veri
    public HavaDurumu(int ruzgarHizi, int gorusMesafesi, boolean yagisli, boolean pistBuzlu) {
        this.ruzgarHizi = ruzgarHizi;
        this.gorusMesafesi = gorusMesafesi;
        this.yagisli = yagisli;
        this.pistBuzlu = pistBuzlu;
    }

    // [cite: 35] Constructor Overloading - Seçenek 2: Sadece Rüzgar (Hızlı test için)
    public HavaDurumu(int ruzgarHizi) {
        this(ruzgarHizi, 10000, false, false); // Diğerlerini varsayılan yaptık
    }

    // [cite: 34] Getter Metotları (Veriyi okumak için)
    public int getRuzgarHizi() { return ruzgarHizi; }
    public int getGorusMesafesi() { return gorusMesafesi; }
    public boolean isYagisli() { return yagisli; }     // boolean get yerine 'is' kullanılır
    public boolean isPistBuzlu() { return pistBuzlu; }

    // [cite: 36, 38] Setter Metodu ve Kontrol
    public void setRuzgarHizi(int ruzgarHizi) {
        //  Aralık kontrolü: Mantıksız veri girişini engelliyoruz.
        if (ruzgarHizi < 0) {
            System.out.println("Hata: Rüzgar hızı 0'dan küçük olamaz!");
            this.ruzgarHizi = 0; // Hatalıysa 0 yap
        } else {
            this.ruzgarHizi = ruzgarHizi;
        }
    }
    // [PDF EKSİK GİDERİLDİ]: 4. Setter Validasyonu
    public void setGorusMesafesi(int gorusMesafesi) {
        if (gorusMesafesi < 0) {
            System.out.println("Hata: Görüş mesafesi negatif olamaz.");
            this.gorusMesafesi = 0;
        } else {
            this.gorusMesafesi = gorusMesafesi;
        }
    }

    // [PDF EKSİK GİDERİLDİ]: 5. Setter Validasyonu
    public void setYagisli(boolean yagisli) {
        // Basit bir lojik kontrol (Örn: Rüzgar 0 iken fırtına olamaz gibi)
        if (this.ruzgarHizi == 0 && yagisli) {
            System.out.println("Bilgi: Rüzgarsız havada yağış kaydı girildi.");
        }
        this.yagisli = yagisli;
    }




}