package attacks.physical;

import ru.ifmo.se.pokemon.*;

final public class Facade extends PhysicalMove {
    public Facade() {
        super(Type.NORMAL, 70, 100);
    }

    @Override protected double calcBaseDamage(Pokemon attacker, Pokemon defender){
        double damage = super.calcBaseDamage(attacker,defender);
        if(attacker.getCondition() == Status.BURN ||
        attacker.getCondition() == Status.POISON||
        attacker.getCondition() == Status.PARALYZE){
            damage = damage*2;
            System.out.println("Facade наносит двойной урон из-за статуса!");
        }
        return damage;
    }
//some code
    @Override
    protected String describe() {
        return "Использует способность Facade";
    }
}