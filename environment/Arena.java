package environment;

import characters.Warrior;

import java.util.Random;

public abstract class Arena {
    public abstract String getName();
    public abstract void applyEffect(Warrior w);

    public static Arena randomArena() {
        return new Random().nextBoolean() ? new Jungle() : new Volcano();
    }
}
