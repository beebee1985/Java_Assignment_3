package environment;

import characters.Warrior;

public class Jungle extends Arena {
    @Override
    public String getName() {
        return "Jungle";
    }

    @Override
    public void applyEffect(Warrior w) {
        System.out.println(w.getName() + " gains calmness from the Jungle. +5 HP");
        w.addHp(5);
    }
}
