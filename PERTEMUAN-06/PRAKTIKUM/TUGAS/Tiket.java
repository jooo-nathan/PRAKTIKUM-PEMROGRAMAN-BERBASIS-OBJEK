package TUGAS;

public class Tiket {
    protected String kodeTiket, namaPenumpang, asal, tujuan;
    protected int hargaDasar;
    
    public Tiket() {

    }

    public Tiket(String kodeTiket, String namaPenumpang, String asal, String tujuan, int hargaDasar) {
        this.kodeTiket = kodeTiket;
        this.namaPenumpang = namaPenumpang;
        this.asal = asal;
        this.tujuan = tujuan;
        this.hargaDasar = hargaDasar;
    }

    public void tampilTiket() {
        System.out.println("Kode Tiket      = " + kodeTiket);
        System.out.println("Nama Penumpang  = " + namaPenumpang);
        System.out.printf("Rute            = %s - %s\n", asal, tujuan);
        System.out.println("Harga Dasar     = " + hargaDasar);
    }

    public int getHargaDasar() {
        return hargaDasar;
    }

    public void setHargaDasar(int hargaDasar) {
        this.hargaDasar = hargaDasar;
    }
}

