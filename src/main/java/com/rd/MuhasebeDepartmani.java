package com.rd;

import java.util.ArrayList;
import java.util.List;

 public class MuhasebeDepartmani {
    String ad = "Muhasebe";
    private final List<Personel> personeller = new ArrayList<>();

    public void personelEkle(Personel p) {
        personeller.add(p);
        System.out.println(p.ad + " departmana katıldı: " + ad);
    }

    public List<Personel> personelleriGetir() {
        return personeller;
    }

int maasHesapla(Personel p) {
    int gun = p.calisilanGun;
    if (gun < 0) throw new IllegalArgumentException("Çalışılan gün - olamaz");

    int taban = gun * p.gunlukUcret;

    int prim;
    if (gun > 25) {
        prim = 5 * 1000 + (gun -25) * 3000;
    } else if (gun > 20) {
        prim = (gun - 20) * 1000;
    } else {
        prim = 0;
    }

        return taban + prim;
    }
}