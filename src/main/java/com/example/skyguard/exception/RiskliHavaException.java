package com.example.skyguard.exception;

// Java'nın standart 'Exception' sınıfından miras alıyoruz.
// Böylece sistem bunu resmi bir hata türü olarak tanıyor.
public class RiskliHavaException extends Exception {

    // Hata mesajını (Örn: "Pist buzlu!") alıp üst sınıfa ileten yapıcı metot
    public RiskliHavaException(String mesaj) {
        super(mesaj);
    }
}