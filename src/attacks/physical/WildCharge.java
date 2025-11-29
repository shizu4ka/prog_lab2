package attacks.physical;

import ru.ifmo.se.pokemon.*;

final public class WildCharge extends PhysicalMove {
    public WildCharge() {
        super(Type.ELECTRIC, 90, 100);
    }

    @Override protected void applySelfDamage(Pokemon attack, double damage){
    int selfdamage = (int) damage/4;
    attack.setMod(Stat.HP,selfdamage);
    }

     @Override protected String describe() {
        return "Использует способность Wild Charge и получает самоурон";
    }
}