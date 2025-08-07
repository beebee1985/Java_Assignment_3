package characters;

public class Human extends Warrior {
    public Human(String name) {
        super(name);
    }

    @Override
    public void useSpecial(Warrior target) {
        int heal = 30;
        addHp(heal);
        specialCooldown = 5;
        System.out.printf("%s uses HEAL and restores %d HP! (%d total)\n", name, heal, getHp());
    }
}
