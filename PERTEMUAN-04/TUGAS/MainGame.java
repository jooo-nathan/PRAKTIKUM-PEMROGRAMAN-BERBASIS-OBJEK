public class MainGame {
    public static void main(String[] args) {
        // Dibuat di luar Player
        Weapon pedang = new Weapon("Excalibur", 50); 
        
        // Player dibuat bersama dengan Weapon (Aggregation)
        // dan HealthBar otomatis terbuat (Composition)
        Player hero = new Player("Arthur", pedang); 

        hero.serang();

        // Object Potion dibuat sementara untuk dipakai (Dependency)
        Potion redPotion = new Potion("Red Potion", 30);
        hero.pakaiPotion(redPotion);
    }
}