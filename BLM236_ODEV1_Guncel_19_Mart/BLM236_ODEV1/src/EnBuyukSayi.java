public class EnBuyukSayi {

    public int s1, s2, s3, s4;

    // Bu sınıf kendine parametre olarak verilen 2, 3 ya da 4 sayıyı alıp bu
    // sayıları yanyana bir araya getirerek bu sayılarla oluşturulabilecek en büyük
    // sayıyı bulur.
    // 2 Sayı verildiğinde
    // 10,11 sayıları verildiğinde bu 2 sayıyı yanyana getirerek oluşturulabilecek
    // en büyük sayı 11+10=1110
    // 50,6 sayıları verildiğinde bu 2 sayıyı yanyana getirerek oluşturulabilecek en
    // büyük sayı 6+50=650
    // 76,7509 sayıları verildiğinde bu 2 sayıyı yanyana getirerek oluşturulabilecek
    // en büyük sayı 76+7509=767509
    // 3 sayı verildiğinde
    // 85,456,782 sayıları verildiğinde bu 3 sayıyı yanyana getirerek
    // oluşturulabilecek en büyük sayı 85+782+456=85782456
    // 55,550,5268 sayıları verildiğinde bu 3 sayıyı yanyana getirerek
    // oluşturulabilecek en büyük sayı 55+550+5268+550=555505268
    // 101,11,1 sayıları verildiğinde bu 3 sayıyı kullanarak yazılabilecek en büyük
    // sayı 1+11+101=111101
    // 4 sayı verildiğinde
    // 23,89,9,91 sayıları verildiğinde bu 4 sayıyı yanyana getirerek
    // oluşturulabilecek en büyük sayı 9+91+89+23=9918923
    // 9,91,909,918 sayıları verildiğinde bu 4 sayıyı yanyana getirerek
    // oluşturulabilecek en büyük sayı 9+91+909+918=991909918
    // 55,505,5,550 sayıları verildiğinde bu 4 sayıyı yanyana getirerek
    // oluşturulabilecek en büyük sayı 5+55+550+505=555550505

    // parametre olarak verilecek sayılar 0 dan büyük olacak.
    // 2,3, yada 4 sayı verildiğinde verilen sayıların tamamının basamak sayıları
    // toplamı en fazla 9 olarak verileceğini kabul edin
    // 76,7509 sayıları verilirse 76-2 basamaklı, 7509-4 basamaklı bu 2 sayıda
    // bulunan toplam basamak sayısı 2+4=6
    // 55,505,5,550 sayıları verilirse 55-2 basamaklı, 505- 3 basamaklı, 5-1
    // basamaklı, 550-3 basamaklı bu 4 sayıda bulunan toplam basamak sayısı
    // 2+3+1+3=9

    public EnBuyukSayi(int s1, int s2) {
        // bu kısmı doldurun
        this.s1 = s1;
        this.s2 = s2;
    }

    public EnBuyukSayi(int s1, int s2, int s3) {
        // bu kısmı doldurun
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    public EnBuyukSayi(int s1, int s2, int s3, int s4) {
        // bu kısmı doldurun
        this(s1, s2);
        this.s3 = s3;
        this.s4 = s4;
    }

    public int olusturulanEnbuyukSayi() {
        // algoritma: verilen sayılardan en büyük basamağa sahip olanı bul. diğer
        // sayıların son basamağını
        // en büyük basamağa ulaşana kadar sonuna ekle. sırala. sıralanmış dizide
        // eklenmiş olan basamakları sil.
        // ör: 21, 642, 96, 1247, 8 => 2111, 6422, 9666, 1247, 8888 =>
        // 9666,8888,6422,2111, 1247 => 96, 8, 642, 21, 1247
        int enBuyuk = 0, temp, basamak, temp2, yeni, i;

        int dizi[] = new int[5];
        int tempDizi[] = new int[5];

        dizi[0] = s1;
        dizi[1] = s2;
        dizi[2] = s3;
        dizi[3] = s4;

        for (i = 0; i < 4; i++) {
            temp = dizi[i];

            int count = 0; // en büyük basamak sayısını bul
            while (temp != 0) {
                count++;
                temp /= 10;
            }
            if (count > enBuyuk) {
                enBuyuk = count;
            }

        }
        // en büyük basamak sayısı kadar genişlet 67, 670, 6, 666 => 677 670 666 666
        // 3, 304, 350, 36 => 333, 304, 350, 366
        for (i = 0; i < 4; i++) {
            yeni = dizi[i];

            temp2 = yeni;
            int count = 0;

            while (temp2 > 0) {// son basamagı bulma
                temp2 /= 10;
                count++;
            }
            int kalan = yeni % 10;// son basamağı buldu, en basamak sayısı kadar son basamağı eklicek

            for (int j = count; j < enBuyuk; j++) {
                yeni = (yeni * 10) + kalan;

            }
            tempDizi[i] = yeni;
        }
        // büyükten küçüğe sıralama
        for (int k = 0; k < 4; k++) {
            for (int m = 0; m < 4; m++) {
                if (tempDizi[m] < tempDizi[m + 1]) {

                    int temp3 = tempDizi[m];
                    tempDizi[m] = tempDizi[m + 1];
                    tempDizi[m + 1] = temp3;
                }
            }
        }
        // eklenen basamakları silme ve orjinal dizisine sıralı biçimde atama
        int orjinal[] = new int[4];

        for (int m = 0; m < 4; m++) {

            for (i = 0; i < 4; i++) {

                if (tempDizi[m] == dizi[i]) {
                    orjinal[m] = dizi[i];
                    dizi[i] = -1;
                    tempDizi[m] = -1;
                    break;
                }
            }

            while (tempDizi[m] > 0) {

                tempDizi[m] /= 10;

                for (i = 0; i < 4; i++) {

                    if (tempDizi[m] == dizi[i]) {
                        orjinal[m] = dizi[i];
                        dizi[i] = -1;
                        tempDizi[m] = -1;
                        break;
                    }
                }

            }
        }
        // s3 ve s4 kontrolü sıfırları silmek için
        int son = 4;
        if (s3 == 0) {
            son -= 2;
        } else if (s4 == 0) {
            son -= 1;
        }
        // dizideki sayıları aynı sırada int değere aktarıp gönderme
        int sonuc = 0;
        for (i = 0; i < son; i++) {
            basamak = 0;
            temp = orjinal[i];
            while (temp > 0) {
                basamak++;
                temp /= 10;
            }

            sonuc = (sonuc * (int) Math.pow(10, basamak)) + orjinal[i];
        }

        return sonuc;
    }

}
