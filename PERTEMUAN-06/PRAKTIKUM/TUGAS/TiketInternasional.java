package TUGAS;

class TiketInternasional extends TiketPesawat {
    protected String nomorPaspor;
    protected int asuransi;

    public TiketInternasional() {

    }

    public TiketInternasional(TiketPesawat tiketPesawat, String nomorPaspor, int asuransi) {
        super(tiketPesawat, tiketPesawat.maskapai, tiketPesawat.beratBagasi);
        this.nomorPaspor = nomorPaspor;
        this.asuransi = asuransi;
    }

    public void tampilInternasional() {
        System.out.println("=============== Tiket Pesawat Internasional ===============");
        super.tampilPesawat();
        System.out.println("Nomor Paspor    = " + nomorPaspor);
        System.out.println("Asuransi        = " + asuransi);
        System.out.println("Total Bayar     = " + (super.hargaDasar + super.hitungBiayaBagasi() + asuransi));
    }
}

