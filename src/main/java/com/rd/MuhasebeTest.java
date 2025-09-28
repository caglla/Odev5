package com.rd;
import java.util.List;

public class MuhasebeTest {
    public static void main (String [] args) {
        MuhasebeDepartmani muh = new MuhasebeDepartmani();

        muh.personelEkle(new Personel(1456, "Ebru", 365));
        muh.personelEkle(new Personel(8562, "Mustafa", 22));
        muh.personelEkle(new Personel(4563, "Ragnar", 25));
        muh.personelEkle(new Personel(9874, "Cagla", 5));
        muh.personelEkle(new Personel(5465, "Mehmet", 29));

        System.out.println("\n" + muh.ad + "- Personel ID - Adı | Personel Maaş Listesi");
        List<Personel> liste = muh.personelleriGetir();
        for (Personel p : liste) {
            int maas = muh.maasHesapla(p);
            System.out.println(p + " | Maaş (TL): " + maas);
        }

    }
}
