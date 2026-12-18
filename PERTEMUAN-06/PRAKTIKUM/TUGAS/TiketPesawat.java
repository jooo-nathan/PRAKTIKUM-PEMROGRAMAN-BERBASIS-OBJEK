package TUGAS;

public class TiketPesawat extends Tiket{
    protected String maskapai;
    protected int beratBagasi;

    public TiketPesawat() {

    }

    public TiketPesawat(Tiket tiket, String maskapai, int beratBagasi) {
        super(tiket.kodeTiket, tiket.namaPenumpang, tiket.asal, tiket.tujuan, tiket.hargaDasar);
        this.maskapai = maskapai;
        this.beratBagasi = beratBagasi;
    }

    public int hitungBiayaBagasi() {
        int beratMaksFree = 20;

        if (beratBagasi > 20) {
            return (beratBagasi - beratMaksFree) * 50000;
        }
        else {
            return 0;
        }
    }

    public void tampilPesawat() {
        super.tampilTiket();
        System.out.println("Maskapai        = " + maskapai);
        System.out.println("Berat Bagasi    = " + beratBagasi + " kg");
        System.out.println("Biaya Bagasi    = " + hitungBiayaBagasi());
    
    }
}



