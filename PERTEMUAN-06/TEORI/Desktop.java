public class Desktop extends Komputer {
    protected String printer;

    public Desktop(String merk, int memory, double cpu, String printer) {
        this.printer = printer;
        super(merk, memory, cpu);
    }
    
    @Override 
    public void showInfo() {
        super.showInfo();
        System.out.println("Printer         : " + this.printer);
    }


}
