package com.rd;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class MuhasebeDepartmaniTest {

    private MuhasebeDepartmani muhasebeDepartmani;

    @BeforeClass
    public void setUp() {
        muhasebeDepartmani = new MuhasebeDepartmani();
    }


    @Test
    @Parameters({"id", "ad", "calisilanGun", "beklenenMaas"})
    public void maasHesaplama_KonfigurasyondanGelenDegerlerleTest(int id,
                                                                  String ad,
                                                                  int calisilanGun,
                                                                  int beklenenMaas) {

        Personel p = new Personel(id, ad, calisilanGun);

        int gercekMaas = muhasebeDepartmani.maasHesapla(p);


        Assert.assertEquals(
                gercekMaas,
                beklenenMaas,
                "Hesaplanan maaş beklenen maaştan farklı! (Konfigürasyon testi)"
        );
    }


    @DataProvider(name = "maasVerileri")
    public Object[][] maasVerileri() {


        return new Object[][]{

                {1, "Ali",    18, 36000},


                {2, "Ayşe",   22, 46000},


                {3, "Mehmet", 25, 55000},


                {4, "Zeynep", 27, 65000}
        };
    }


    @Test(dataProvider = "maasVerileri")
    public void maasHesaplama_DataProviderIleTest(int id,
                                                  String ad,
                                                  int calisilanGun,
                                                  int beklenenMaas) {

        Personel p = new Personel(id, ad, calisilanGun);

        int gercekMaas = muhasebeDepartmani.maasHesapla(p);

        Assert.assertEquals(
                gercekMaas,
                beklenenMaas,
                "Hesaplanan maaş beklenen değerden farklı! (DataProvider testi)"
        );
    }
}
