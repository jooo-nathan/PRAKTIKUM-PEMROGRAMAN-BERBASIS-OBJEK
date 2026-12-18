public class PrinterLaser extends Printer {
    public PrinterLaser() {
        this.ukuranKertas = "F4";
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak dengan printer laser, tinta: Toner Bubuk");
        System.out.println("Ukuran kertas: " + getUkuranKertas());
    }
}
