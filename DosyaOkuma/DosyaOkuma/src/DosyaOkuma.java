import java.io.*;

public class DosyaOkuma {
    public static void main(String[] args) throws IOException {
       try {
            File fileR =new File("src/notlar.txt");
            File fileW =new File("src/ortalamalar.txt");
            FileReader fr=new FileReader(fileR);
            FileWriter fw=new FileWriter(fileW);
            BufferedReader br = new BufferedReader(fr);
            BufferedWriter br2 = new BufferedWriter(fw);
            String str;
            while ((str = br.readLine()) != null){
               //Bu kısmı doldurunuz
                // notlar.txt dosyasında bulunan öğrenci notlarını vize notunun %40'ı ve final notunun %60'ı
                //alınarak ortalama hesaplayınız ve ortalamalar.txt dosyasına yazdırınız.
            }
            br.close();
            br2.close();

        } catch (IOException e) {

            e.printStackTrace();

        }


}}
