public class Utama {
    public static void main(String[] args) {
        // Dynamic method dispatch: reference bertipe Manusia, objek bertipe subclass
        Manusia m1 = new Manusia();
        Manusia m2 = new Dosen();
        Manusia m3 = new Mahasiswa();

        System.out.println("=== Manusia ===");
        m1.bernafas();
        m1.makan();

        System.out.println("\n=== Dosen ===");
        m2.bernafas();   // dari Manusia (diwarisi)
        m2.makan();      // versi Dosen (overriding)

        System.out.println("\n=== Mahasiswa ===");
        m3.bernafas();   // dari Manusia (diwarisi)
        m3.makan();      // versi Mahasiswa (overriding)

        // Method khusus subclass (lembur/tidur) tidak bisa dipanggil lewat
        // reference Manusia, jadi perlu casting:
        System.out.println("\n=== Method khusus subclass ===");
        ((Dosen) m2).lembur();
        ((Mahasiswa) m3).tidur();
    }
}