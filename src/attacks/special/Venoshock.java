package attacks.special;

import ru.ifmo.se.pokemon.*;

final public class Venoshock extends SpecialMove {
    public Venoshock() {
        super(Type.POISON, 65, 100);
    }
    @Override protected double calcBaseDamage(Pokemon attacker, Pokemon defender){
        double damage = super.calcBaseDamage(attacker,defender);
        if(attacker.getCondition() == Status.POISON){
            damage = damage*2;
            System.out.println("Venoshock наносит двойной урон из-за статуса!");
        }
        return damage;
    }
    @Override protected String describe() {
        return "Использует способность Venoshock";
    }
}