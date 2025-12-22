package com.example.skyguard.exception;

// Hava durumu uçuşa uygun değilse fırlatılır
public class RiskliHavaException extends Exception {
    public RiskliHavaException(String mesaj) {
        super(mesaj); // "Rüzgar çok şiddetli" gibi mesajı taşır
    }
}