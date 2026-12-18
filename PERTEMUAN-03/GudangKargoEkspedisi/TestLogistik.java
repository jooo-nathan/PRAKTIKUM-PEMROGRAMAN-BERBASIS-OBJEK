package GudangKargoEkspedisi;
import java.util.Scanner;

public class TestLogistik {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.println("\nKontainer");
        System.out.print("Masukkan nomor resi : ");
        String nomorResi = sc.nextLine();

        System.out.print("Masukkan nama pemilik : ");
        String namaPemilik = sc.nextLine();

        System.out.print("Masukkan kapasitas maksimal kontainer : ");
        float kapasitasMaksimal = sc.nextFloat();

        Kontainer kontainer = new Kontainer(nomorResi, namaPemilik, kapasitasMaksimal);
        float jumlahMuatan;

        do {
            System.out.println("\n=== Daftar menu ===");
            System.out.println("1. Tambah muatan");
            System.out.println("2. Turunkan muatan");
            System.out.println("3. Cek status muatan");
            System.out.println("0. Keluar");

            System.out.print("\nPilih : " );
            int option = sc.nextInt();

            if (option == 0) {
                System.out.println("\nSampai jumpa di lain waktu.\n");
                break;
            }
            else if (option == 1) {
                System.out.print("\nJumlah muatan yang ditambahkan : ");
                jumlahMuatan = sc.nextFloat();

                kontainer.tambahMuatan(jumlahMuatan);
            }
            else if (option == 2) {
                System.out.print("\nJumlah muatan yang diturunkan : ");
                jumlahMuatan = sc.nextFloat();

                kontainer.turunkanMuatan(jumlahMuatan);
            }
            else if (option == 3) {
                kontainer.cekStatusMuatan();
            }
            else {
                System.out.println("\nPilihan tidak valid. Ulangi pilihan!\n");
            }
        } while (true);

        /*
        Kontainer kontainerAlfa = new Kontainer("REQ-9988", "PT. Maju Bersama", 5000);
        
        System.out.println("Nama Pemilik Kontainer : " + kontainerAlfa.getNamaPemilik());
        System.out.println("Kapasitas Maksimal : " + kontainerAlfa.getKapasitasMaksimal());
        
        System.out.println("\nMemasukkan muatan baru seberat 6.000 kg...");
        kontainerAlfa.tambahMuatan(6000);
        System.out.println("Berat muatan saat ini : " + kontainerAlfa.getBeratMuatanSaatIni());
        
        System.out.println("\nMemasukkan muatan baru seberat 4.000 kg...");
        kontainerAlfa.tambahMuatan(4000);
        System.out.println("Berat muatan saat ini : " + kontainerAlfa.getBeratMuatanSaatIni());
        
        System.out.println("\nMembongkar muat/menurutkan barang seberat 500 kg...");
        kontainerAlfa.turunkanMuatan(500);
        System.out.println("Berat muatan saat ini : " + kontainerAlfa.getBeratMuatanSaatIni());
        
        System.out.println("\nMembongkar muat/menurutkan barang seberat 1.500 kg...");
        kontainerAlfa.turunkanMuatan(1500);
        System.out.println("Berat muatan saat ini : " + kontainerAlfa.getBeratMuatanSaatIni());
        */
    }
}

