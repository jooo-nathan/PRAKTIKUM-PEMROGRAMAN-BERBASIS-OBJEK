public class Komputer {
    protected String merk;
    protected int kapasitasMemory;
    protected double kecepatanCPU;

    public Komputer(String merk, int memory, double cpu) {
        this.merk = merk;
        this.kapasitasMemory = memory;
        this.kecepatanCPU = cpu;
    }

    public void showInfo() {
        System.out.println("Merk                : " + this.merk);
        System.out.println("Kapasitas Memory    : " + this.kapasitasMemory);
        System.out.println("Kecepatam CPU       : " + this.kecepatanCPU);
    }

    public void nyalakanKomputer() {

    }


}
