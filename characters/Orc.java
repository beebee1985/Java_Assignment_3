package characters;

public class Orc extends Warrior {
    public Orc(String name) {
        super(name);
    }

    @Override
    public void useSpecial(Warrior target) {
        int damage = 50;
        target.addHp(-damage);
        specialCooldown = 5;
        System.out.printf("%s goes BERSERK for %d damage! (%d HP left)\n", name, damage, target.getHp());
    }
}
