public abstract class Printer {
    protected String ukuranKertas = "A4";

    public String getUkuranKertas() {
        return ukuranKertas;
    }

    public abstract void cetak(); // method polimorfik
}
