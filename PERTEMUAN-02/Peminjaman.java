public class Peminjaman {
    String id, namaMember, namaGame;
    int harga;

    public void tampilDataPeminjaman() {
        System.out.println("ID Pembayaran   : " + this.id);
        System.out.println("Nama Member     : " + this.namaMember);
        System.out.println("Nama Game       : " + this.namaGame);
    }

    public void tampilHargaBayar(int lamaSewa, int harga) {
        int res = lamaSewa * harga;
        harga = res;
        System.out.println("Total harga bayar adalah " + harga);
    }
}

