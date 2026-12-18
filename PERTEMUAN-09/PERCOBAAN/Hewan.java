public abstract class Hewan {
    protected String nama;
    protected int umur;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void tambahUmur() {
        umur++;
        System.out.println(nama + " berumur " + umur + " tahun");
    }

    public abstract void bergerak();
}
