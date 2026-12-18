public class MainPercobaan5 {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("avanza");
        mobil.tampilkanInfo();

        mobil = null;
        System.out.println(mobil.getMesin().getTipe());

    }
}

