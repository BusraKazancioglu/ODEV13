package org.example;

public class MaasHesaplama {

    static int gunlukUcret;
    static int prim;

    public static void setGunlukUcret(int ucret){
         gunlukUcret= ucret;
    }

    public static int primHesapla(int calisilanGun) {
        if (calisilanGun > 25) {
            prim = calisilanGun * 3000;
        } else if (calisilanGun > 20) {
            prim = calisilanGun * 2000;
        } else {
            prim = 0;
        }

        return prim;
    }

    public static int maasHesabi(int calisilanGun) {
        int maas = calisilanGun * gunlukUcret;
        return maas + prim;
    }

    public static String fazlaMesaiVarMi(int calisilanGun) {
        return calisilanGun > 20 ? "Evet" : "Hayır";
    }
}
