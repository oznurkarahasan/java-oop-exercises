public class Ticarethane implements IAbone{

    double tuketimMiktari;
    double eskiBorcMiktari;
    int aboneNo;
    String ad,soyad, aboneTuru;

    public Ticarethane(int aboneNo, String ad, String soyad, String aboneTuru,double tuketimMiktari, double eskiBorcMiktari) {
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
        if(tuketimMiktari <= 50 && tuketimMiktari>=1){
            toplam = tuketimMiktari*20;
        }
        else if(tuketimMiktari<=100){
            toplam = (tuketimMiktari-50) * 30 + 1000;
        }
        else if(tuketimMiktari<=200){
            toplam = (tuketimMiktari-100) * 50 + 2500;
        }
        else{
            toplam = 7500 + (tuketimMiktari-200) * 75;
        }

        if(eskiBorcMiktari != 0){
            toplam = toplam + eskiBorcMiktari * 1.1 ;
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

    // Ticarethane fatura hesaplama tarifesi
    // 1-50 arası her bir metreküp 20 tl
    //51-100 arası herbir metreküp 30 tl
    //101-200 arası herbir metreküp 50 tl
    //201 ve üzeri  herbir metreküp 75 tl

    // örnek: 350 metreküp su tüketimi varsa
    // 1-50 arası tüketim 50 metreküp  tutar=50*20=1000
    // 51-100 arası tüketim 50 metreküp  tutar=50*30=1500
    // 101-200 arası tüketim 100 metreküp  tutar= 100*50=5000
    // 201-350 arası tüketim 150 metreküp  tutar= 150*75=11250
    //toplam fatura= 1000+1500+5000+11250=18750tl
    //varsa eski borç %10 zamlı olarak faturaya eklenecek
    //eğer 200 tl eski borç varsa güncel fatura= 18750 +200 + (200*10)/100= 18970tl
}
