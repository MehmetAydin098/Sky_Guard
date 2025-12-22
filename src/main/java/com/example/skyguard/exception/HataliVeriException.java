package com.example.skyguard.exception;

// Veri girişinde mantık hatası olursa (Örn: Negatif ağırlık) fırlatılır
public class HataliVeriException extends Exception {
    public HataliVeriException(String mesaj) {
        super(mesaj); // Hata mesajını üst sınıfa iletir
    }
}