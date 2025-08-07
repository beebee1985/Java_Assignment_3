package characters;

public abstract class Warrior {
    protected String name;
    protected int hp = 100;
    protected int specialCooldown = 0;

    public Warrior(String name) {
        this.name = name;
    }

    public void attack(Warrior target) {
        int damage = (int) (Math.random() * 20 + 5);
        target.addHp(-damage);
        System.out.printf("%s hits %s for %d damage. (%d HP left)\n", name, target.name, damage, target.getHp());
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public boolean canUseSpecial() {
        return specialCooldown == 0;
    }

    public abstract void useSpecial(Warrior target);

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void addHp(int amount) {
        this.hp += amount;
    }

    public void resetCooldown() {
        specialCooldown = 0;
    }

    public void tickCooldown() {
        if (specialCooldown > 0)
            specialCooldown--;
    }
}
