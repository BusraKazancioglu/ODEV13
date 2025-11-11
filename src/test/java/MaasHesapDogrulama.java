import org.example.MaasHesaplama;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//Ödev 13 ile gelen geliştirme class ı

public class MaasHesapDogrulama {

    @Test(dataProvider = "maasVerileri")
    public void dogrulaMaasHesap(int gun, int ucret, int beklenenPrim, int beklenenMaas, String beklenenFazlaMesai) {


        MaasHesaplama.setGunlukUcret(ucret);

        int actualPrim = MaasHesaplama.primHesapla(gun);
        int actualMaas = MaasHesaplama.maasHesabi(gun);
        String actualFazlaMesai = MaasHesaplama.fazlaMesaiVarMi(gun);

        System.out.println("Gün: " + gun + " -------Verilen Günlük Ücret: " + ucret + " -------Beklenen Prim: " + actualPrim + " ------Beklenen Maas: " + actualMaas +
                " --------Beklenen Fazla Mesai Durumu: " + beklenenFazlaMesai);

        Assert.assertEquals(actualPrim, beklenenPrim, "Hatalı Prim Hesabı");
        Assert.assertEquals(actualMaas, beklenenMaas, "Hatalı Maaş Hesabı");
        Assert.assertEquals(actualFazlaMesai, beklenenFazlaMesai, "Hatalı Fazla Mesai Durumu");
    }

    @DataProvider(name = "maasVerileri")
    public Object[][] maasVerileri(){
        return new Object[][]{
                {10, 1000, 0, 10000, "Hayır"},
                {26, 1000, 4000, 1500, "Hayır"},
                {26,1000,78000,1000,"Hayır"},
                {26 ,1000, 78000, 104000, "Hayır"}
        };
        }
     }

