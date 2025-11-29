package attacks.special;

import ru.ifmo.se.pokemon.*;

final public class DreamEater extends SpecialMove {
    public DreamEater() {
        super(Type.PSYCHIC, 100, 100);
    }
    @Override protected double calcBaseDamage(Pokemon attacker, Pokemon defender){
        double damage = super.calcBaseDamage(attacker,defender);
        attacker.setMod(Stat.HP, (int)-((attacker.getStat(Stat.HP) - attacker.getHP())/2));
        return damage;
    }
    @Override
    protected String describe() {
        return "Использует способность Dream Eater";
    }
}