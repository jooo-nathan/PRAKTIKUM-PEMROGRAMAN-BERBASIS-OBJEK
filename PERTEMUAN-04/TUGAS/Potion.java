public class Potion {
    private String jenis;
    private int healAmount;

    public Potion(String jenis, int healAmount) {
        this.jenis = jenis;
        this.healAmount = healAmount;
    }

    public int getHealAmount() {
        return healAmount;
    }
}