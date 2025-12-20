package com.example.skyguard.exception;

// [PDF Gereksinimi]: 2. Özel Exception Sınıfı
public class HataliVeriException extends Exception {
    public HataliVeriException(String mesaj) {
        super(mesaj);
    }
}