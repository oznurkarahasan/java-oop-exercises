import java.io.*;

public class Seyehat {
    public static void main(String[] args) {
        try {
            File fileR = new File("src/seyehat.txt");
            File fileW = new File("src/seyehatRaporu.txt");
            FileReader fr = new FileReader(fileR);
            FileWriter fw = new FileWriter(fileW);
            BufferedReader br = new BufferedReader(fr);
            BufferedWriter br2 = new BufferedWriter(fw);
            String str;
            String[][] matrix = new String[9][9];

            for (int i = 0; i < 11; i++) {
                br.readLine();
            }//SEHİRLERİN TANITILDIĞI KISMI ATLA
            matrix[0][0] = " ";
            matrix[0][1] = "ANKARA";
            matrix[0][2] = "İSTANBUL";
            matrix[0][3] = "BURSA";
            matrix[0][4] = "İZMİR";
            matrix[0][5] = "ANTALYA";
            matrix[0][6] = "KONYA";
            matrix[0][7] = "VAN";
            matrix[0][8] = "ZONGULDAK";
            //SEHİRLERİ MATRİSE YERLEŞTİR
            matrix[1][0] = "ANKARA";
            matrix[2][0] = "İSTANBUL";
            matrix[3][0] = "BURSA";
            matrix[4][0] = "İZMİR";
            matrix[5][0] = "ANTALYA";
            matrix[6][0] = "KONYA";
            matrix[7][0] = "VAN";
            matrix[8][0] = "ZONGULDAK";

            int i = 1; //İKİNCİ SATIRDAN BASLA
            while ((str = br.readLine()) != null && i < 9) {
                str = str.replace("\t", " ");
                String[] numbers = str.trim().split("\\s+");
                for (int j = 1; j <= numbers.length && j < 9; j++) {
                    try {
                        matrix[i][j] = numbers[j];
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
                i++;
            }
            br.readLine();
            int kisisayisi = 0;
            while ((str = br.readLine()) != null) {
                kisisayisi++;
            }
            br.close();
            fr = new FileReader(fileR);
            br = new BufferedReader(fr);
            for (int k = 0; k < 21; k++) {
                br.readLine();
            }
            br2.write("ADI \tSOYADI \tNEREDEN     NEREYE \t\tHIZ \tMESAFE\tSÜRE\n");
            while((str = br.readLine()) != null){
                if(str.split(" ").length<5){
                    System.out.println(str); //eksik bilgi içeren satırlar için
                    continue;
                }
                String ad = str.split(" ")[0];//ALİ
                String soyad = str.split(" ")[1];//AYDIN
                String nereden = str.split(" ")[2];//İSTANBUL
                String nereye = str.split(" ")[3];//VAN
                //int hiz = Integer.parseInt(str.split(" ")[4]);//100
                String hiz = str.split(" ")[4];
                String mesafe= null;
                int m,k;
                int saat=0,dakika=0;
                boolean flag1 = false, flag2=false;
                for(k = 1 ; k<9 ; k++){
                    if(nereden.equals(matrix[0][k])){
                        flag1 = true;
                        break;
                    }

                }
                for(m = 1 ; m<9 ; m++){
                    if(nereye.equals(matrix[m][0])) {
                        flag2 = true;
                        break;
                    }
                }
                if(flag1  && flag2 ){
                    mesafe = matrix[m][k];
                }

                if (mesafe != null && hiz != null) {
                    int mesafeDegeri = Integer.parseInt(mesafe);
                    int hizDegeri = Integer.parseInt(hiz);

                    int sure = (int)((mesafeDegeri / (double)hizDegeri) * 60);//dk;
                    saat = sure/60;
                    dakika = sure%60;

                }
                br2.write(ad + " \t" +soyad+"\t" + nereden+"\t\t"+nereye +"\t" + hiz +"\t\t" + mesafe +"\t\t" +
                        saat +" Saat "+ dakika+" Dakika\n" );
            }
            br.close();
            br2.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
