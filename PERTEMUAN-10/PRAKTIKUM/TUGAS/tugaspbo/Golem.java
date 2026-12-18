package tugaspbo;

public class Golem extends Monster {
    public Golem(int health, int level) {
        this.health = health;
        this.level = level;
    }

    @Override
    public void heal() {
        switch (level) {
            case 1: health += health * 20 / 100; break;
            case 2: health += health * 30 / 100; break;
            case 3: health += health * 45 / 100; break;
        }
    }

    @Override
    public void damaged() {
        health -= health * 15 / 100;
    }

    @Override
    public String getMonsterInfo() {
        return "Golem Data =\n" + super.getMonsterInfo();
    }
}
