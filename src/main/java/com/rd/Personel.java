package com.rd;

public class Personel {
    int id;
    String ad;
    int calisilanGun;
    final int gunlukUcret = 2000;

    Personel(int id, String ad, int calisilanGun) {
        this.id = id;
        this.ad = ad;
        this.calisilanGun = calisilanGun;
    }

    public String toString() {
        return id + " - " + ad + " | Gün: " + calisilanGun;
    }
}
