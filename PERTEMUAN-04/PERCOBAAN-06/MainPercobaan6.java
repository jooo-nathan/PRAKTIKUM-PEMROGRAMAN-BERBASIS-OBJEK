public class MainPercobaan6 {
    public static void main(String[] args) {
        Laptop laptop = new Laptop("Thinkpad");
        Printer printer = new Printer("Epson L310");
        laptop.cetakDokumen(printer, "Laporan.pdf");

        laptop.cetakDokumen(printer, "Laporan1.pdf");

    }
}

