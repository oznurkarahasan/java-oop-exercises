public class BankaHesabi {

    String hesapSahibi;
    private double hesapAcilisMiktari; // Hesaba ilk açılışta yatırılan para miktarı

    public BankaHesabi(String hesapSahibi) {
        // hesap açılırken sadece hesap sahibi adı verilirse ilk açılıştaki para
        // hesapAcilisMiktari=0 olmalı
        // bu kısmı doldurun
        this.hesapSahibi = hesapSahibi;
    }

    public BankaHesabi(String hesapSahibi, double hesapAcilisMiktari) {
        // bu kısmı doldurun
        this.hesapSahibi = hesapSahibi;
        this.hesapAcilisMiktari = hesapAcilisMiktari;
    }

    public String getHesapSahibi() {
        // bu kısmı doldurun
        return hesapSahibi;
    }

    public void setHesapSahibi(String hesapSahibi) {
        // bu kısmı doldurun
        this.hesapSahibi = hesapSahibi;
    }

    public double getHesapAcilisMiktari() {
        // bu kısmı doldurun
        return hesapAcilisMiktari;
    }

    public void setHesapAcilisMiktari(double hesapAcilisMiktari) {
        // bu kısmı doldurun
        this.hesapAcilisMiktari = hesapAcilisMiktari;
    }

    public double kalanPara() {
        // bu kısmı doldurun
        return hesapAcilisMiktari;
    }

    public void paraYatir(double miktar) {
        // bu kısmı doldurun
        hesapAcilisMiktari += miktar;
    }

    public void paraCek(double miktar) {
        // bu kısmı doldurun
        hesapAcilisMiktari -= miktar;
    }

    public void paraGonder(BankaHesabi h, double para) {
        // bu metod herhangi bir BankaHesabi referansından farklı bir BankaHesabi
        // referansı parametre olarak verilerek çağrılır.
        // Test sınıfının içinden hesap1.paraGonder(hesap2,20000) şeklinde çağrıldığında
        // hesap1 referansıyla gösterilen hesap1'den hesap2'ye 20000 para gönderir
        // para gönderme işlemi sonunda hesap1 hesabının paraMiktarı 20000 eksilir
        // hesap2 hesabının paraMiktarı 20000 artar.
        // bu kısmı istenen işlemi yapacak şekilde doldurun
        hesapAcilisMiktari -= para;
        double yeniMiktar = h.getHesapAcilisMiktari() + para;
        h.setHesapAcilisMiktari(yeniMiktar);
    }

}
