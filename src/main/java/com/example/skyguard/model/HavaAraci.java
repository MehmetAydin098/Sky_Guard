package com.example.skyguard.model;

import com.example.skyguard.interfaces.Loglanabilir;
import com.example.skyguard.interfaces.KontrolEdilebilir;
import com.example.skyguard.exception.HataliVeriException;

public abstract class HavaAraci implements Loglanabilir, KontrolEdilebilir {

    private String kuyrukNo;
    private int agirlik;

    // Alt sınıflar (Helikopter vb.) ret nedenini buraya yazabilsin diye 'protected' yaptık
    protected String retNedeni = "";

    // Kurucu Metot (Constructor)
    public HavaAraci(String kuyrukNo, int agirlik) {
        this.kuyrukNo = kuyrukNo;
        this.agirlik = agirlik;
    }

    // Ağırlığı güncellerken kontrol yapıyoruz (Negatif olamaz!)
    public void setAgirlik(int agirlik) throws HataliVeriException {
        if (agirlik < 0) {
            throw new HataliVeriException("HATA: Ağırlık negatif olamaz!");
        }
        this.agirlik = agirlik;
    }

    // Ortak Getter Metotları
    public String getKuyrukNo() { return kuyrukNo; }
    public int getAgirlik() { return agirlik; }

    // Neden reddedildiğini öğrenmek için
    public String getRetNedeni() { return retNedeni; }

    // Bu metodu her araç kendi içinde DOLDURMAK ZORUNDA (Abstract)
    public abstract String getTipAdi();

    @Override
    public String toString() {
        return getTipAdi() + " [" + kuyrukNo + "]";
    }
}