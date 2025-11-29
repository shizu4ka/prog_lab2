package attacks.physical;

import ru.ifmo.se.pokemon.*;


public class LeafBlade extends PhysicalMove {
    public LeafBlade() {
        super(Type.GRASS, 90, 100);
    }

    @Override protected double calcCriticalHit(Pokemon attacker, Pokemon defender) {
        return(1d/8d);
    }

    @Override
    protected String describe() {
        return "Использует способность Leaf Blade";
    }
}

