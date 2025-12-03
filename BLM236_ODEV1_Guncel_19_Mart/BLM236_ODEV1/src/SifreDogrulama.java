public class SifreDogrulama {

    public String s1;
    //Gerekli yapıcı metodları yazın
    //sifreDogrula() adında verilen metodun içini doldurun
    // bu sınıfta bulunan sifreDoğrula() metodu bir şifrenin önceden belirlenen kurallara uyup uymadığını test eder.
    // Bir şifre şağıdaki kurallara uymalıdır
    // 1- En az 8 en fazla 10 haneli harf rakam ve özel karakterlerden oluşmalıdır.
    // 2- İngiliz alfabesinde bulunan tüm harfler 0-9 arası rakamlar ve {,},[,],%,&,/,(,),=,?,+ gibi 12 adet özel karakterden oluşmalıdır.
    // her şifrede
    // 1-en az bir büyük harf,
    // 2-en az bir küçük harf
    // 3- en az bir özel karakter
    // 4- en az bir rakam; bulunmalıdır.
    // her şifre aşağıdaki kurallara sahip olmalıdır.
    // 1- ardışık olarak artan şekilde peşpeşe en fazla 2 rakam olabilir
    //  abQ567(bc -Geçerli değil 567 ardışık 3 rakam
    //  a5b6Q7(bc -Geçerli 5,6,7 rakamları var ancak yanyana değil.
    // 2- ardışık olarak artan şekilde en fazla 2 harf yanyana gelebilir, ardışık 2 den fazla büyük küçük harf yanyana gelebilir
    // abc267+Kl  - Geçerli değil abc ardışık harfler
    // KLMx12][1?  - Geçerli değil KLM ardışık harfler
    // ?DEfg%543 - Geçerli şifre DEfg ardışık ancak en fazla 2 harf büyük 2 harf küçük
    // 3- bir şifrede aynı harf, aynı sayı ya da aynı özel karakter en fazla 2 kere tekrarlanabilir
    // a1Klm1?198 Geçerli değil 1 rakamı 3 kere geçiyor
    // pQra6a8a}  Geçerli değil a harfi 3 kere geçiyor.
    // Saçma3445? Geçerli değil ç harfi kullanılmış.
    // Nazmi_67? Geçerli değil "_" karakteri kullanılabilecek özel karakterler arasında değil
    // Ai2001? Geçerli değil 8 karakterden az,  7 karakter uzunluğunda
    // Hi12jk?p%75 Geçerli değil 11 karakter uzunluğuncda
    // Ceyhun1988 Geçerli değil, özel karakter yok
    // Verilen bir şifre kurallara uyuyorsa  true uymuyorsa false döndüren sifreDogrula() metodunu yazın

    public SifreDogrulama(String s1){

        this.s1 = s1;
    }

    public boolean sifreDogrula(){
        // Bu kısmı doldurunuz
        if (s1.length() < 8 || s1.length() > 10) {
            return false;
        }
        String sembol = "{}[]%&/()=?+";
        String harf = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String rakam = "0123456789";

        boolean flagLower = false;
        boolean flagUpper = false;
        boolean flagDigit = false;
        boolean flagSembol = false;

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);

            if (harf.indexOf(ch) == -1 && rakam.indexOf(ch) == -1 && sembol.indexOf(ch) == -1) {//yanlıs karakter tespiti
                return false;
            }
            if (Character.isDigit(ch)) { //en az bir harf, bir rakam bir özel karakter
                flagDigit = true;
            } else if (Character.isUpperCase(ch)) {
                flagUpper = true;
            } else if (Character.isLowerCase(ch)) {
                flagLower = true;
            } else if (sembol.indexOf(ch) != -1) {
                flagSembol = true;
            }

        }
        if (!flagSembol || !flagLower || !flagUpper || !flagDigit) {
            return false;
        }
        // ardışık olarak artan şekilde peşpeşe en fazla 2 rakam olabilir abQ567(bc
        for (int i = 0; i < s1.length() - 2; i++) {

            if (Character.isDigit(s1.charAt(i)) && Character.isDigit(s1.charAt(i + 1))
                    && Character.isDigit(s1.charAt(i + 2))) {
                int ilkSayi = Character.getNumericValue(s1.charAt(i));
                int ikinciSayi = Character.getNumericValue(s1.charAt(i + 1));
                int ucuncuSayi = Character.getNumericValue(s1.charAt(i + 2));
                if (ikinciSayi == ilkSayi + 1 && ucuncuSayi == ilkSayi + 2) {
                    return false;
                }
            }

        }
        // ardışık olarak artan şekilde en fazla 2 harf yanyana gelebilir, ardışık 2 den
        // fazla büyük küçük harf yanyana gelebilir
        for (int i = 0; i < s1.length() - 2; i++) {
            if (Character.isLetter(s1.charAt(i)) && Character.isLetter(s1.charAt(i + 1))
                    && Character.isLetter(s1.charAt(i + 2))) {
                char ilkHarf = s1.charAt(i);
                if ((Character.isUpperCase(ilkHarf) && Character.isUpperCase(s1.charAt(i + 1))
                        && Character.isUpperCase(s1.charAt(i + 2))) ||
                        (Character.isLowerCase(ilkHarf) && Character.isLowerCase(s1.charAt(i + 1))
                                && Character.isLowerCase(s1.charAt(i + 2)))) {
                    if (s1.charAt(i + 1) == ilkHarf + 1 && s1.charAt(i + 2) == ilkHarf + 2) {
                        return false;
                    }
                }
            }
        }
        // bir şifrede aynı harf, aynı sayı ya da aynı özel karakter en fazla 2 kere
        // tekrarlanabilir
        for (int i = 0; i < s1.length(); i++) {
            int count = 1;
            for (int j = i + 1; j < s1.length(); j++) {
                if (s1.charAt(i) == s1.charAt(j)) {
                    count++;
                }
            }
            if (count > 2) {
                return false;
            }

        }
        return true;
    }
}
