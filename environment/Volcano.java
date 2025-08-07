package environment;

import characters.Warrior;

public class Volcano extends Arena {
    @Override
    public String getName() {
        return "Volcano";
    }

    @Override
    public void applyEffect(Warrior w) {
        System.out.println(w.getName() + " is burned by lava! -5 HP");
        w.addHp(-5);
    }
}
