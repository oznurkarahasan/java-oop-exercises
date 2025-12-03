public class Aile implements IAbone {

    double tuketimMiktari;
    double eskiBorcMiktari;
    int aboneNo;
    String ad, soyad, aboneTuru;

    public Aile(int aboneNo, String ad, String soyad, String aboneTuru, double tuketimMiktari, double eskiBorcMiktari) {
        this.tuketimMiktari = tuketimMiktari;
        this.eskiBorcMiktari = eskiBorcMiktari;
        this.aboneNo = aboneNo;
        this.ad = ad;
        this.soyad = soyad;
        this.aboneTuru = aboneTuru;
    }

    @Override
    public double faturaHesapla() {
        double toplam = 0;
        if (tuketimMiktari >= 1 && tuketimMiktari <= 10) {
            toplam = tuketimMiktari * 15;

        } else if (tuketimMiktari <= 20) {
            toplam = (tuketimMiktari - 10) * 20 + 150;
        } else {
            toplam = 350 + (tuketimMiktari - 20) * 30;
        }
        // 1220
        if (eskiBorcMiktari != 0) {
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
        return aboneNo + "\t\t" + ad + "\t" + soyad + "\t\t" + aboneTuru() + "\t\t" + faturaHesapla();
    }

    // Aile fatura hesaplama tarifesi
    // 1-10 arası her bir metreküp 15 tl
    // 11-20 arası herbir metreküp 20 tl
    // 21 ve üzeri herbir metreküp 30tl

    // örnek: 35 metreküp su tüketimi varsa
    // 1-10 arası tüketim 10 metreküp tutar=10*15=150
    // 11-20 arası tüketim 10 metreküp tutar=10*20=200
    // 21-35 arası tüketim 15 metreküp tutar= 15*30=450
    // toplam fatura= 150+200+450=800tl
    // varsa eski borç %10 zamlı olarak faturaya eklenecek
    // eğer 60 tl eski borç varsa güncel fatura=800 +60 + (60*10)/100= 866tl
}
