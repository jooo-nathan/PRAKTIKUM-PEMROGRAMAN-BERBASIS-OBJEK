package TUGAS;

public class TestTiket {
    public static void main(String[] args) {
        Tiket t1 = new Tiket();
        t1.kodeTiket = "KA-001";
        t1.namaPenumpang = "Andi";
        t1.asal = "Malang";
        t1.tujuan = "Jakarta";
        t1.hargaDasar = 350000;

        TiketKereta tk = new TiketKereta(t1, 3, "12A");
        tk.tampilKereta();

        Tiket t2 = new Tiket("GA-102", "Sinta", "Surabaya", "Despasar", 900000);
        TiketPesawat tp1 = new TiketPesawat(t2, "Garuda Indonesia", 25);
        TiketDomestik td = new TiketDomestik(tp1, 75000);
        td.tampilDomestik();

        Tiket t3 = new Tiket("SQ-205", "Budi", "Jakarta", "Singapura", 2500000);
        TiketPesawat tp2 = new TiketPesawat(t3, "Singapore Airlines", 20);
        TiketInternasional ti = new TiketInternasional(tp2, "C1234567", 150000);
        ti.tampilInternasional();
    }
}

