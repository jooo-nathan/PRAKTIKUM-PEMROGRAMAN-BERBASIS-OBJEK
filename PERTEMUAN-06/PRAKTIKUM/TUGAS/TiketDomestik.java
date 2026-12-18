package TUGAS;

class TiketDomestik extends TiketPesawat{
    protected int pajakBandara;

    public TiketDomestik() {

    }

    public TiketDomestik(TiketPesawat tiketPesawat, int pajakBandara) {
        super(tiketPesawat, tiketPesawat.maskapai, tiketPesawat.beratBagasi);
        this.pajakBandara = pajakBandara;
    }

    public void tampilDomestik() {
        System.out.println("=============== Tiket Pesawat Domestik ===============");
        super.tampilPesawat();
        System.out.println("Pajak Bandara   = " + pajakBandara);
        System.out.println("Total Bayar     = " + (super.hargaDasar + super.hitungBiayaBagasi() + pajakBandara));
    }
}

