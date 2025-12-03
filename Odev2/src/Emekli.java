public class Emekli implements IAbone {

    double tuketimMiktari;
    double eskiBorcMiktari;
    int aboneNo;
    String ad, soyad, aboneTuru;

    public Emekli(int aboneNo, String ad, String soyad, String aboneTuru, double tuketimMiktari,
            double eskiBorcMiktari) {
        this.tuketimMiktari = tuketimMiktari;
        this.eskiBorcMiktari = eskiBorcMiktari;
        this.ad = ad;
        this.aboneNo = aboneNo;
        this.soyad = soyad;
        this.aboneTuru = aboneTuru;
    }

    @Override
    public double faturaHesapla() {
        double toplam = 0;
        if (tuketimMiktari >= 1 && tuketimMiktari <= 10) {
            toplam = tuketimMiktari * 10;

        } else if (tuketimMiktari <= 20) {
            toplam = (tuketimMiktari - 10) * 15 + 100;
        } else {
            toplam = 250 + (tuketimMiktari - 20) * 20;
        }

        if (eskiBorcMiktari != 0) {
            toplam = toplam + eskiBorcMiktari * 1.1;
        }
        return toplam;
    }// 28 180 410

    @Override
    public double eskiBorcMiktari() {

        return eskiBorcMiktari;
    }

    @Override
    public String aboneTuru() {
        return aboneTuru;
    }

    public String toString() {
        return aboneNo + "\t\t" + ad + "\t" + soyad + "\t\t" + aboneTuru() + "\t\t" + faturaHesapla();
    }
    // Emekli fatura hesaplama tarifesi
    // 1-10 arası her bir metreküp 10 tl
    // 11-20 arası herbir metreküp 15 tl
    // 21 ve üzeri herbir metreküp 20tl

    // örnek: 28 metreküp su tüketimi varsa
    // 1-10 arası tüketim 10 metreküp tutar=10*10=100
    // 11-20 arası tüketim 10 metreküp tutar=10*15=150
    // 21-28 arası tüketim 8 metreküp tutar= 8*20=160
    // toplam fatura= 100+150+160=410tl
    // varsa eski borç %10 zamlı olarak faturaya eklenecek
    // eğer 60 tl eski borç varsa güncel fatura= 410 +60 + (60*10)/100= 476tl
}
