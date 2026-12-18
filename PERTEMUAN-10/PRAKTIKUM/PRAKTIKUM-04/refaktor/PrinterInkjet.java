public class PrinterInkjet extends Printer {
    @Override
    public void cetak() {
        System.out.println("Mencetak dengan printer inkjet, tinta: Tinta Cair");
        System.out.println("Ukuran kertas: " + getUkuranKertas());
    }
}
