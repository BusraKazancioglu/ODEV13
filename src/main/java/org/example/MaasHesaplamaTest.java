package org.example;

        public class MaasHesaplamaTest {
            public static void main(String[] args) {

                MaasHesaplama.gunlukUcret = 1000; // Günlük ücret belirleme

                // Farklı personelleri test edelim
                int gun1 = 28;
                int gun2 = 22;
                int gun3 = 15;

                System.out.println("---- Maaş Hesaplama ----");

                // 1. personel
                MaasHesaplama.primHesapla(gun1);
                System.out.println("28 gün çalışan kişinin maaşı: " + MaasHesaplama.maasHesabi(gun1));
                System.out.println("Fazla mesai var mı?: " + MaasHesaplama.fazlaMesaiVarMi(gun1));

                System.out.println("-----------------------");

                // 2. personel
                MaasHesaplama.primHesapla(gun2);
                System.out.println("22 gün çalışan kişinin maaşı: " + MaasHesaplama.maasHesabi(gun2));
                System.out.println("Fazla mesai var mı?: " + MaasHesaplama.fazlaMesaiVarMi(gun2));

                System.out.println("-----------------------");

                // 3. personel
                MaasHesaplama.primHesapla(gun3);
                System.out.println("15 gün çalışan kişinin maaşı: " + MaasHesaplama.maasHesabi(gun3));
                System.out.println("Fazla mesai var mı?: " + MaasHesaplama.fazlaMesaiVarMi(gun3));
            }
        }