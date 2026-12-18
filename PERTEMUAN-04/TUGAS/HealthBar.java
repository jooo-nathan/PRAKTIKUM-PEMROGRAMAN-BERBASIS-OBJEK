public class HealthBar {
    private int hp;

    public HealthBar(int hpAwal) {
        this.hp = hpAwal;
    }

    public void tambahHp(int jumlah) {
        this.hp += jumlah;
        System.out.println("HP bertambah " + jumlah + ". HP sekarang: " + hp);
    }
}