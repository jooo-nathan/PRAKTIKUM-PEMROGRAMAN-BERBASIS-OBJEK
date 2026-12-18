package PERTEMUAN_02;

public class Karyawan {
    
    int id;
    String nama, jabatan;
    char jk;
    double gaji;
    
    public void tampilData() {
        System.out.println("ID              : " + id);
        System.out.println("Nama            : " + nama);
        System.out.println("Jabatan         : " + jabatan);
        System.out.println("Jenis kelamin   : " + jk);
    }

    public void tampilGaji(int id) {
        System.out.println("\nGaji dari " + this.nama + " adalah " + this.gaji + "\n");
    }

    public static void main(String[] args) {
        Karyawan karyawan1 = new Karyawan();

        karyawan1.id = 001;
        karyawan1.nama = "Jojo";
        karyawan1.jabatan = "Manager";
        karyawan1.jk = 'L';
        karyawan1.gaji = 1_999_999_999;

        karyawan1.tampilData();
        karyawan1.tampilGaji(karyawan1.id);

    }
}
