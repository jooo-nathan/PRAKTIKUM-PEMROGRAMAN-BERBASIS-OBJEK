public class Gym {
    private String nama;
    private Loker[] daftarLoker;
    private Manajer manajer;
    int currentLoker = 0;

    public Gym(String nama, int jumlahLoker) {
        this.nama = nama;
        this.daftarLoker = new Loker[jumlahLoker];
        
        // for (int i = 0; i < jumlahLoker; i++) {
        //     this.daftarLoker[i] = new Loker();
        // }
    }

    public void setManajer(Manajer manajer) {
        this.manajer = manajer;
    }

    public void sewaLoker(Membership ms) {
        daftarLoker[currentLoker] = new Loker();

        daftarLoker[currentLoker].sewa(ms);
        currentLoker += 1;
    }

    public void sewaLoker(Membership ms, int nomor) {
        daftarLoker[nomor].sewa(ms);
    }

    public void tampilInfo(Membership ms) {
        KartuPrinter kp = new KartuPrinter(ms.getJenis());
    }
}
