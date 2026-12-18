public class Membership {
    protected String kode;
    protected String namaMember;
    protected int bulan;
    private PersonalTrainer trainer;

    public Membership(String kode, String namaMember, int bulan) {
        this.kode = kode;
        this.namaMember = namaMember;
        this.bulan = bulan;
    }

    public void setTrainer(PersonalTrainer trainer) {
        this.trainer = trainer;
    }

    public PersonalTrainer getTrainer() {
        return trainer;
    }

    public void perpanjang() {
        bulan += 1;
    }

    public void perpanjang(int tambahan) {
        bulan += tambahan;
    }

    public int hitungIuran() {
        return (200000 * bulan);
    }

    public String getJenis() {
        return "Membership";
    }
}
