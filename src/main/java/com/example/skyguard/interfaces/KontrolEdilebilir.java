package com.example.skyguard.interfaces;

import com.example.skyguard.model.HavaDurumu;

public interface KontrolEdilebilir {

    boolean kalkisIzniKontrol(HavaDurumu havaDurumu, double pistUzunlugu);

    String durumRaporuVer();

    // --- EKSİK OLAN SATIR BU, BUNU EKLEMEZSEN HATA VERİR ---
    void kuleyeBilgiVer(String mesaj);
}