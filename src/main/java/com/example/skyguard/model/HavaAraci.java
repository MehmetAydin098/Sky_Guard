package com.example.skyguard.model;

import com.example.skyguard.interfaces.Loglanabilir;
import com.example.skyguard.interfaces.KontrolEdilebilir;

// Hem Loglanabilir hem de KontrolEdilebilir (Çoklu Interface Implementasyonu)
public abstract class HavaAraci implements Loglanabilir, KontrolEdilebilir {

    private String kuyrukNo;
    private int agirlik;

    // Encapsulation (Kapsülleme)
    public HavaAraci(String kuyrukNo, int agirlik) {
        this.kuyrukNo = kuyrukNo;
        this.agirlik = agirlik;
    }

    // Getter Metotları
    public String getKuyrukNo() {
        return kuyrukNo;
    }

    public int getAgirlik() {
        return agirlik;
    }

    // Abstract Metot
    // Bunu her alt sınıf (Yolcu, Kargo, Helikopter) kendine göre doldurmak zorunda
    public abstract String getTipAdi();

    // GUI'deki Log ekranında nesne referansı yerine güzel yazı çıksın diye
    @Override
    public String toString() {
        return getTipAdi() + " [" + kuyrukNo + "]";
    }
}