package com.example.skyguard.model;

import java.time.LocalDateTime;

public class KargoUcagi extends HavaAraci {

    public KargoUcagi(String kuyrukNo, int agirlik) {
        super(kuyrukNo, agirlik);
    }

    @Override
    public String getTipAdi() {
        return "Kargo Uçağı";
    }

    @Override
    public String logOlustur() {
        return LocalDateTime.now() + " - " + getTipAdi() + " (" + getKuyrukNo() + ") yük boşaltma alanına yönlendirildi.";
    }
}