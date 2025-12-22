package com.example.skyguard.model;

import com.example.skyguard.interfaces.Loglanabilir;
import com.example.skyguard.interfaces.KontrolEdilebilir;
import com.example.skyguard.exception.HataliVeriException;

public abstract class HavaAraci implements Loglanabilir, KontrolEdilebilir {

    private String kuyrukNo;
    private int agirlik;

    // [PDF GEREKSİNİMİ]: Her sınıfta en az 4 alan (field) bulunmalı.
    // [PDF GEREKSİNİMİ]: Primitive tipler (byte, int vs.) kullanılmalı.
    private int yakitKapasitesi;
    private byte personelSayisi;


    // [YENİ EKLENEN KISIM]: Reddedilme nedenini tutacak değişken.
    // 'protected' yaptık ki alt sınıflar (YolcuUcagi vb.) buna veri yazabilsin.
    protected String retNedeni = "";

    public HavaAraci(String kuyrukNo, int agirlik) {
        this.kuyrukNo = kuyrukNo;
        this.agirlik = agirlik;
        // Varsayılan değerler
        this.yakitKapasitesi = 5000;
        this.personelSayisi = 2;
    }

    // [PDF GEREKSİNİMİ]: Setter içerisinde kontrol ve Exception fırlatma.
    public void setAgirlik(int agirlik) throws HataliVeriException {
        if (agirlik < 0) {
            throw new HataliVeriException("HATA: Ağırlık negatif olamaz!");
        }
        this.agirlik = agirlik;
    }

    // [PDF GEREKSİNİMİ]: Setter içinde mantıksal kontrol (Ternary Operator ? :)
    public void setPersonelSayisi(byte personelSayisi) {
        this.personelSayisi = (personelSayisi > 0) ? personelSayisi : 1;
    }

    // Getter Metotları
    public String getKuyrukNo() { return kuyrukNo; }
    public int getAgirlik() { return agirlik; }
    public int getYakitKapasitesi() { return yakitKapasitesi; }
    public byte getPersonelSayisi() { return personelSayisi; }

    // [YENİ EKLENEN METOT]: Red nedenini Arayüze (GUI) göndermek için
    public String getRetNedeni() {
        return retNedeni;
    }

    public abstract String getTipAdi();

    @Override
    public String toString() {
        return getTipAdi() + " [" + kuyrukNo + "]";
    }
}