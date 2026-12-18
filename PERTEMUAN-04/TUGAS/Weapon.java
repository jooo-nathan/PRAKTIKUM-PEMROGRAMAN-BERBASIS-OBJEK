public class Weapon {
    private String nama;
    private int damage;

    public Weapon(String nama, int damage) {
        this.nama = nama;
        this.damage = damage;
    }

    public String getNama() {
        return nama;
    }

    public int getDamage() {
        return damage;
    }
}