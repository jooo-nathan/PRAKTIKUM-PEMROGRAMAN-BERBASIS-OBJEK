package tugaspbo;

public class Tower {
    public void doAttack(Damageable d) {
        d.damaged(); // Dynamic Method Dispatch
    }
}
