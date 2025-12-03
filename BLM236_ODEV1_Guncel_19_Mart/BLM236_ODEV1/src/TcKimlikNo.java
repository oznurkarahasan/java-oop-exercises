public class TcKimlikNo {

    public String tc;
    //TcKimlikNo sınıfının içini doldurun
    //Gerekli yapıcı metodları yazın
    //dogrula() adında verilen metodu tamamlayın
    // bu sınıfta bulunan doğrula() metodu Tckimlik numaralarını doğrular
    // Bir TC Kimlik numarası aşağıdaki kurallara uymalıdır
    // 1- TC kimlik no 11 haneli rakamlardan oluşur.
    // 2- İlk rakam sıfır (0) olamaz.
    // 3- 1, 3, 5, 7 ve 9. hanelerin toplamının 7 katı ile 2, 4, 6 ve 8. hanelerin toplamı çıkartılır, sonucun 10’a bölümünden kalanı 10. haneyi verir.
    // 4- İlk 10 hanenin toplamının 10’a bölümünden kalan, son haneyi verir.
    // Buna göre  nesne oluşturma aşamasında verilen String ifadenin geçerli bir TC kimlik olup olmadığını tespit eden
    // eğer TC Kimlik numarası ise true, değilse false döndüren dogrula() metodunu yazın

    TcKimlikNo (String tc){

        this.tc = tc;
    }

    public boolean dogrula() {
        //11 hane mi?
        if (tc.length() != 11) {
            return false;
        }//rakamlardan mı oluşuyo?
        for (int i = 0; i < tc.length(); i++) {
            if (!Character.isDigit(tc.charAt(i)))
                return false;
        }
        if (tc.charAt(0) == '0') { //ilk rakam sıfır olamaz
            return false;
        }
        int tekSayiToplam = 0;
        for (int i = 0; i < 9; i += 2) { //3. soru
            int tekSayi = Character.getNumericValue(tc.charAt(i));
            tekSayiToplam += tekSayi;

        }
        int ciftSayiToplam = 0;
        for (int i = 1; i < 9; i += 2) {
            int ciftSayi = Character.getNumericValue(tc.charAt(i));
            ciftSayiToplam += ciftSayi;

        }
        if (((tekSayiToplam * 7) - ciftSayiToplam) % 10 != tc.charAt(9) - '0') {
            return false;
        }
        int ilk10KarakterToplami = 0;
        for (int i = 0; i < 10; i++) {  //4. soru
            int sayi = Character.getNumericValue(tc.charAt(i));
            ilk10KarakterToplami += sayi;

        }
        if (ilk10KarakterToplami % 10 != tc.charAt(10) - '0') {
            return false;
        }
        return true;
    }


}
