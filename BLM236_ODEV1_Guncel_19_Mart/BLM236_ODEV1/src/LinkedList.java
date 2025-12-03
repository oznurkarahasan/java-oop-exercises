public class LinkedList {

    // bağlı listedeki key değerlerini 0'dan büyük olarak verileceğini kabul edin
    Node head;
    Node temp;

    public LinkedList() {
        head = null;
    }

    public void add(Node p) {
        // bu metod kendine parametre olarak verilen p düğümünü liste boş ise bağlı
        // listenin başına, boş değilse bağlı listenin sonuna ekler
        // bu kısmı istenen işlemi yapacak şekilde doldurun
        if (head == null) {
            head = p;
        } else {
            temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = p;
            p.next = null;
        }
    }

    public void add(Node p1, Node p2) {
        // bu metod kendine parametre olarak verilen p1 düğümünü listenin başına p2
        // düğümünü listenin sonuna ekler
        // bu kısmı istenen işlemi yapacak şekilde doldurun
        p1.next = head;
        head = p1;

        temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = p2;
        p2.next = null;

    }

    public int enCokTekrarEdenKey() {
        // bu metod listede en çok tekrar eden key değerini döndürür eğer tekrar eden
        // key değerleri eşit sayıda olursa büyük olan key değerini döndürür
        // örnek: key değeri 5, 3 kere tekrar etmiş olsun, key değeri 8, 3 kere tekrar
        // etmiş olsun bu durumda 8 değeri döndürülür.
        // bu kısmı istenen işlemi yapacak şekilde doldurun
        if (head == null) {
            return 0;
        }
        int max = 0;
        int number = head.key;
        temp = head;

        while (temp != null) {
            int count = 0;
            int repeatNumber = temp.key;

            Node temp2 = head;
            while (temp2 != null) {
                if (temp2.key == repeatNumber) {
                    count++;
                }

                temp2 = temp2.next;
            }
            if (count > max || (count == max && number < repeatNumber)) {
                max = count;
                number = repeatNumber;
            }
            temp = temp.next;

        }

        return number;
    }

    public int get(int s) {
        // bu metod parametre olarak verilen s'deki düğüm içindeki key değerini
        // döndürür.
        // listenin en başındaki düğümün sırasının 1 olduğunu kabul edin
        // s parametresi listedeki düğüm sayısından büyükse -1 döndürün.
        // bu kısmı istenen işlemi yapacak şekilde doldurun
        int listElemanSayisi = 0;
        temp = head;

        while (temp != null) {
            temp = temp.next;
            listElemanSayisi++;
        }

        temp = head;
        if (s <= listElemanSayisi && s > 0) {
            if (s == 1) {
                return temp.key;
            } else {
                for (int i = 1; i < s; i++) {
                    temp = temp.next;

                }
            }

            return temp.key;
        }
        return -1;
    }

    public int siraveKeyCarpTopla() {
        // bu metod listedeki Nodların sıraları ile Nodların içinde bulunan key
        // değerlerini çarpıp bu çarpımlardan elde edilen sayıların toplamını döndürür
        // listenin en başındaki düğümün sırasının 1 olduğunu kabul edin
        // düğümlerdeki key değerleri 2->5->7->3->2->null olduğunda key değerleri Nod
        // sırası ile çarpıldığında 2*1+5*2+7*3+3*4+2*5=55 değeri bulunur metod 55
        // değerini döndürmelidir.
        // yukarıda gösterilen örnekteki gibi değer döndüren metodu yazın
        if (head != null) {
            temp = head;
            int sum = 0;
            for (int i = 1; temp != null; i++) {
                sum += (i * temp.key);
                temp = temp.next;
            }
            return sum;
        }
        return -1;
    }

    public void remove(int s) {
        // bu metod s parametresi ile verilen key değerine sahip son düğümü listeden
        // siler.
        // bu kısmı istenen işlemi yapacak şekilde doldurun.
        temp = head;
        for (int i = 0; i < s - 2; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }

    public int ikiListeninKesisimindekiSayilarinToplami(LinkedList l) {
        // bu metod herhangi bir LinkedList referansından farklı bir LinkedList
        // referansı parametre olarak verilerek çağrılır.
        // Test sınıfının içinden l1.ikiListeninKesisimindekiSayilarinToplami(l2)
        // şeklinde çağrıldığında l1 ve l2 listelerinde ortak olarak
        // bulunan key değerlerinin toplamını döndürür, eğer kesişimde ortak eleman
        // yoksa 0 döndürür.
        // bu kısmı istenen işlemi yapacak şekilde doldurun

        temp = head;

        int sum1 = 0;
        while (temp != null) {

            int sayi = temp.key;
            Node temp2 = l.head;

            while (temp2 != null) {
                if (sayi == temp2.key) {
                    sum1 += sayi;
                }
                temp2 = temp2.next;
            }
            temp = temp.next;

        }
        if (sum1 == 0) {
            return 0;
        } else {
            return sum1;
        }
    }
}
