package characters;

public class Elf extends Warrior {
    public Elf(String name) {
        super(name);
    }

    @Override
    public void useSpecial(Warrior target) {
        int total = 0;
        for (int i = 0; i < 2; i++) {
            int dmg = (int) (Math.random() * 15 + 5);
            target.addHp(-dmg);
            total += dmg;
        }
        specialCooldown = 5;
        System.out.printf("%s performs a DOUBLE SHOT for %d damage! (%d HP left)\n", name, total, target.getHp());
    }
}
