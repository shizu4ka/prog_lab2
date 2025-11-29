package attacks.special;

import ru.ifmo.se.pokemon.*;

final public class Absorb extends SpecialMove {
    public Absorb() {
        super(Type.GRASS,20, 100);
    }

    @Override protected double calcBaseDamage(Pokemon attacker, Pokemon defender){
        double damage = super.calcBaseDamage(attacker,defender);
        attacker.setMod(Stat.HP, (int)-((attacker.getStat(Stat.HP) - attacker.getHP())/2));
        return damage;
    }
    @Override
    protected String describe() {
        return "Использует способность Absorb";
    }
    //some code
}