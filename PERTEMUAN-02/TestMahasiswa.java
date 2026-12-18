package PERTEMUAN_02;

public class TestMahasiswa {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();

        mhs1.nim = 101;
        mhs1.nama = "Lestari";
        mhs1.alamat = "Jl. Vinolia No 1A";
        mhs1.kelas = "1A";
        mhs1.tampilBiodata();

        Mahasiswa mhs2 = new Mahasiswa();
        Mahasiswa mhs3 = new Mahasiswa();

        mhs2.nim = 102;
        mhs2.nama = "Neji";
        mhs2.alamat = "Jl. Kunai No 12X";
        mhs2.kelas = "4P";
        mhs2.tampilBiodata();

        mhs3.nim = 103;
        mhs3.nama = "Shikamaru";
        mhs3.alamat = "Jl. Sharingan No 99Z";
        mhs3.kelas = "2L";
        mhs3.tampilBiodata();
        
    }
}
