package GudangKargoEkspedisi;

public class Kontainer {
    private String nomorResi, namaPemilik;
    private float kapasitasMaksimal, beratMuatanSaatIni; //dalam kg

    Kontainer(String nomorResi, String namaPemilik, float kapasitasMaksimal) {
        this.nomorResi = nomorResi;
        this.namaPemilik = namaPemilik;
        this.kapasitasMaksimal = kapasitasMaksimal;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public float getKapasitasMaksimal() {
        return kapasitasMaksimal;
    }

    public float getBeratMuatanSaatIni() {
        return beratMuatanSaatIni;
    }

    public void tambahMuatan(float jumlahMuatan) {
        if (this.beratMuatanSaatIni + jumlahMuatan > this.kapasitasMaksimal) {
            System.out.println("\nMaaf, berat muatan melebihi kapasitas maksimal kontainer.\n");
        }
        else {
            this.beratMuatanSaatIni += jumlahMuatan;
            System.out.printf("Muatan telah ditambahkan sebesar %.1f kg, sehingga menjadi %.1f kg.\n", jumlahMuatan, beratMuatanSaatIni);
        }
    }

    public void turunkanMuatan(float jumlahMuatan) {
        if (this.beratMuatanSaatIni == 0) {
            System.out.println("\nTidak ada muatan yang dapat diturunkan, muatan sudah habis.\n");
        }
        else if (this.beratMuatanSaatIni - jumlahMuatan < 0) {
            System.out.println("\nTidak dapat menurunkan muatan sejumlah yang diinginkan.\n");
            System.out.printf("Hanya dapat menurunkan muatan sebesar %.2f.\n\n", this.beratMuatanSaatIni);
        }
        else {
            if (jumlahMuatan > (0.5 * this.beratMuatanSaatIni)) {
                System.out.println("Maaf, demi keselamatan, pembongkaran muatan satu kali jalan tidak boleh melebihi 50% dari muatan saat ini!");
            }
            else {
                this.beratMuatanSaatIni -= jumlahMuatan;
                System.out.printf("Muatan telah diturunkan sebesar %.1f kg, sehingga menjadi %.1f kg.\n", jumlahMuatan, beratMuatanSaatIni);

            }
        }
    }

    public void cekStatusMuatan() {
        System.out.println("\nJumlah muatan saat ini      : " + beratMuatanSaatIni + " kg");
        System.out.println("Kapasitas aksimal muatan    : " + kapasitasMaksimal + " kg\n");
    }
}

