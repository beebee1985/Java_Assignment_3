package characters;

public class Paladin extends Warrior {
    public Paladin(String name) {
        super(name);
    }

    @Override
    public void useSpecial(Warrior target) {
        int damage = 25;
        int heal = 15;
        target.addHp(-damage);
        addHp(heal);
        specialCooldown = 5;
        System.out.printf("%s smites %s for %d and heals %d HP!\n", name, target.name, damage, heal);
    }
}
