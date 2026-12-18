public class KartuPrinter {

    private String model;

    public KartuPrinter(String model) {
        this.model = model;
    }

    public void cetakKartu(Membership m) {

        if (model == "Membership" | model == "Basic" | model == "Premium") {
            
            System.out.println("Kartu [" + m.getJenis() + "] " + m.kode + " " + m.namaMember + " | " + m.bulan + " bulan | " +
            "Trainer: " + (m.getTrainer() == "Membership" ? m.getTrainer().getNama() : "-") + " | Iuran: " + m.hitungIuran());
        }
    }
}