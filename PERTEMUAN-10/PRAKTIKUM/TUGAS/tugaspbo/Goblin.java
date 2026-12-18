package tugaspbo;

public class Goblin extends Monster {
    public Goblin(int health, int level) {
        this.health = health;
        this.level = level;
    }

    @Override
    public void heal() {
        switch (level) {
            case 1: health += health * 15 / 100; break;
            case 2: health += health * 25 / 100; break;
            case 3: health += health * 35 / 100; break;
        }
    }

    @Override
    public void damaged() {
        health -= health * 25 / 100;
    }

    @Override
    public String getMonsterInfo() {
        return "Goblin Data =\n" + super.getMonsterInfo();
    }
}
