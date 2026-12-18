public class Laptop {
    private String merk;
    private Printer printerDefault;

    public Laptop(String merk) {
        this.merk = merk;
    }
    
    public void cetakDokumen(Printer printer, String namaFile) {
        System.out.println(merk + " mengirim dokumen ke printer...");
        printer.cetak(namaFile);
    }

    public void setPrinter(Printer printer) {
        this.printerDefault = printer;
    }
}

