import java.io.*;

public class Abone {

    public static void main(String[] args) throws IOException {

        try {
            File fileR = new File("src/tuketim.txt");
            File fileW = new File("src/tuketimRaporu.txt");
            FileReader fr = new FileReader(fileR);
            FileWriter fw = new FileWriter(fileW);
            BufferedReader br = new BufferedReader(fr);
            BufferedWriter br2 = new BufferedWriter(fw);
            String str;

            int i = 0;
            double toplamFaturaAile = 0, toplamFaturaEmekli = 0, toplamFaturaOgrenci = 0, toplamFaturaTicarethane = 0;
            int aile = 0, ogrenci = 0, emekli = 0, ticarethane = 0;
            int borcAile = 0, borcOgrenci = 0, borcEmekli = 0, borcTicarethane = 0;
            double maxAile = 0, maxOgrenci = 0, maxEmekli = 0, maxTicarethane = 0;
            String strA = "", strO = "", strE = "", strT = "";
            int aboneSayisi = 0;
            br.readLine();
            while ((str = br.readLine()) != null) {
                aboneSayisi++;
            }
            IAbone[] abone = new IAbone[aboneSayisi];

            br.close();
            fr = new FileReader(fileR);
            br = new BufferedReader(fr);
            br.readLine();

            while ((str = br.readLine()) != null) {

                if (str.split(" ").length < 6) {
                    System.out.println(str); // eksik bilgi içeren satırlar için
                    continue;
                }

                double tuketimMiktari = Double.parseDouble(str.split(" ")[4]);
                double eskiBorcMiktari;
                int aboneNo = Integer.parseInt(str.split(" ")[0]);
                String ad = str.split(" ")[1];
                String soyad = str.split(" ")[2];
                String aboneTuru = str.split(" ")[3];

                if (str.split(" ")[5].equals("YOK")) {
                    eskiBorcMiktari = 0;
                } else {
                    eskiBorcMiktari = Double.parseDouble(str.split(" ")[5]);
                }

                if (aboneTuru.equals("Aile")) {
                    abone[i] = new Aile(aboneNo, ad, soyad, aboneTuru, tuketimMiktari, eskiBorcMiktari);
                    aile++;
                    toplamFaturaAile += abone[i].faturaHesapla();
                    if (abone[i].eskiBorcMiktari() > 0) {
                        borcAile++;
                    }
                    if (abone[i].faturaHesapla() > maxAile) {
                        maxAile = abone[i].faturaHesapla();
                        strA = abone[i].toString();// EN YUKSEK FATURA
                    }
                    // br2.write(abone[i].toString() + "\n");
                    i++;
                }

                else if (aboneTuru.equals("Emekli")) {
                    abone[i] = new Emekli(aboneNo, ad, soyad, aboneTuru, tuketimMiktari, eskiBorcMiktari);
                    emekli++;
                    toplamFaturaEmekli += abone[i].faturaHesapla();
                    if (abone[i].eskiBorcMiktari() > 0) {
                        borcEmekli++;
                    }
                    if (abone[i].faturaHesapla() > maxEmekli) {
                        maxEmekli = abone[i].faturaHesapla();
                        strE = abone[i].toString();// EN YUKSEK FATURA
                    }
                    // br2.write(abone[i].toString() + "\n");
                    i++;
                } else if (aboneTuru.equals("Öğrenci")) {
                    abone[i] = new Ogrenci(aboneNo, ad, soyad, aboneTuru, tuketimMiktari, eskiBorcMiktari);
                    ogrenci++;
                    toplamFaturaOgrenci += abone[i].faturaHesapla();
                    if (abone[i].eskiBorcMiktari() > 0) {
                        borcOgrenci++;
                    }
                    if (abone[i].faturaHesapla() > maxOgrenci) {
                        maxOgrenci = abone[i].faturaHesapla();
                        strO = abone[i].toString();// EN YUKSEK FATURA
                    }
                    // br2.write(abone[i].toString() + "\n");
                    i++;
                } else if (aboneTuru.equals("Ticarethane")) {
                    abone[i] = new Ticarethane(aboneNo, ad, soyad, aboneTuru, tuketimMiktari, eskiBorcMiktari);
                    ticarethane++;
                    toplamFaturaTicarethane += abone[i].faturaHesapla();
                    if (abone[i].eskiBorcMiktari() > 0) {
                        borcTicarethane++;
                    }
                    if (abone[i].faturaHesapla() > maxTicarethane) {
                        maxTicarethane = abone[i].faturaHesapla();
                        strT = abone[i].toString();// EN YUKSEK FATURA
                    }
                    // br2.write(abone[i].toString() + "\n");
                    i++;
                }

            }
            br2.write("FATURA İSTATİSTİKLERİ\n\n1- TOPLAM FATURA TUTARI:  ");
            br2.write(String.valueOf(
                    toplamFaturaAile + toplamFaturaTicarethane + toplamFaturaOgrenci + toplamFaturaEmekli) + " TL\n\n");
            br2.write(
                    "2- ABONE SAYILARI\n" + "AİLE\t\t:" + aile + "\nÖĞRENCİ\t\t:" + ogrenci + "\nEMEKLİ\t\t:" + emekli +
                            "\nTİCARETHANE\t:" + ticarethane);
            br2.write("\n\n3- ABONE TÜRLERİNE GÖRE TOPLAM FATURA TUTARLARI\n" +
                    "AİLE\t\t:" + toplamFaturaAile + "\nÖĞRENCİ\t\t:" + toplamFaturaOgrenci +
                    "\nEMEKLİ\t\t:" + toplamFaturaEmekli + "\nTİCARETHANE\t:" + toplamFaturaTicarethane);
            br2.write("\n\n4- ABONE TÜRLERİNE GÖRE GEÇMİŞ DÖNEMDEN BORCU OLAN ABONE SAYILARI\n" +
                    "AİLE\t\t:" + borcAile + "\nÖĞRENCİ\t\t:" + borcOgrenci +
                    "\nEMEKLİ\t\t:" + borcEmekli + "\nTİCARETHANE\t:" + borcTicarethane);
            br2.write("\n\n5- ABONE TÜRLERİNE GÖRE EN YÜKSEK FATURA ÖDEYEN ABONE BİLGİLERİ\n");

            br2.write("ABONE NO\tADI\t\tSOYADI\t\tABONE TÜRÜ\tFATURA TUTARI\n" +
                    strA + "\n" + strO + "\n" + strE + "\n" + strT);
            br.close();
            br2.close();

        } catch (IOException e) {

            e.printStackTrace();

        }

    }
}