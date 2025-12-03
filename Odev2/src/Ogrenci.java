public class Ogrenci implements IAbone{

    double tuketimMiktari;
    double eskiBorcMiktari;
    int aboneNo;
    String ad,soyad, aboneTuru;

    public Ogrenci(int aboneNo, String ad, String soyad, String aboneTuru,double tuketimMiktari, double eskiBorcMiktari) {
        this.tuketimMiktari = tuketimMiktari;
        this.eskiBorcMiktari = eskiBorcMiktari;
        this.ad = ad;
        this.aboneNo = aboneNo;
        this.soyad = soyad;
        this.aboneTuru = aboneTuru;
        
    }

    @Override
    public double faturaHesapla() {
        double toplam= 0;

        if(tuketimMiktari>=6 && tuketimMiktari<=10){
            toplam = (tuketimMiktari-5)*10;

        }
        else if(tuketimMiktari<= 20){
            toplam = (tuketimMiktari-10) * 15 + 50;
        }
        else{
            toplam = 200 + (tuketimMiktari-20) * 20;
        }

        if(eskiBorcMiktari != 0){
            toplam = toplam + eskiBorcMiktari * 1.1;
        }
        return toplam;
    }

    @Override
    public double eskiBorcMiktari() {

        return eskiBorcMiktari;
    }

    @Override
    public String aboneTuru() {

        return aboneTuru;
    }

    public String toString() {
        return aboneNo + "\t\t" + ad + "\t" + soyad +"\t\t" + aboneTuru() + "\t\t" + faturaHesapla();
    }
    // Öğrenci fatura hesaplama tarifesi
    //ilk 5 metreküp ücretsiz
    // 6-10 arası her bir metreküp 10 tl
    //11-20 arası herbir metreküp 15 tl
    //21 ve üzeri herbir metreküp 20tl


    // örnek: 36 metreküp su tüketimi varsa
    // 5 metreküp ücretsiz tüketim 5 metreküp  tutar=5*0=0
    // 6-10 arası tüketim 5 metreküp  tutar=5*10=50
    // 11-20 arası tüketim 10 metreküp  tutar=10*15=150
    // 21-36 arası tüketim 16 metreküp  tutar= 16*20=320
    //toplam fatura= 50+150+320=550tl
    //varsa eski borç %10 zamlı olarak faturaya eklenecek
    //eğer 60 tl eski borç varsa güncel fatura= 550 +60 + (60*10)/100= 616tl



}
