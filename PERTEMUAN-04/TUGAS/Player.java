public class Player {
    private String nama;
    
    // 1. Aggregation: Disimpan sebagai atribut
    private Weapon senjata; 
    
    // 2. Composition: Disimpan sebagai atribut
    private HealthBar hpBar; 

    // Constructor Player
    public Player(String nama, Weapon senjata) {
        this.nama = nama;
        this.senjata = senjata; // Aggregation (diterima dari luar)
        
        // Composition: 'new' dipanggil LANGSUNG di dalam Player
        this.hpBar = new HealthBar(100); 
    }

    public void serang() {
        System.out.println(nama + " menyerang menggunakan " +
        senjata.getNama() + " (Damage: " + senjata.getDamage() + ")");
    }

    // 3. Dependency: Potion hanya dipinjam sebagai parameter method
    public void pakaiPotion(Potion potion) {
        System.out.println(nama + " meminum potion...");
        hpBar.tambahHp(potion.getHealAmount());
    }
}