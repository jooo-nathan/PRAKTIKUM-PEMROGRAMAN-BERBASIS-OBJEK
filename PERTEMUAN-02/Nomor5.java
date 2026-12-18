public class Nomor5 {
    public static void main(String[] args) {
        int[] angka = {1, 2 ,3};

        System.out.println("Awal Program");

        try {
            System.out.println(angka[3]);
        }
        catch (Exception e) {
            System.out.println("Index tidak ditemukan");
        }
        
        System.out.println("Akhir Program");
    }
}

