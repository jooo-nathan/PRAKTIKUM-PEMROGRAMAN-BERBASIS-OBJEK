public class Barang1 {
    String kode, namaBarang;
    int hargaDasar;
    float diskon;

    public int hitungHargaJual() {
        int hargaJual = (int) (this.hargaDasar - (this.diskon * this.hargaDasar));

        return hargaJual;
    }

    public void tampilData() {
        System.out.println("Kode barang : " + this.kode);
        System.out.println("Nama barang : " + this.namaBarang);
        System.out.println("Harga dasar : " + this.hargaDasar);
        System.out.println("Diskon      : " + this.diskon);
        System.out.println("Harga jual  : " + hitungHargaJual());
    }
}

