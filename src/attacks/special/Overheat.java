package attacks.special;

import ru.ifmo.se.pokemon.*;

final public class Overheat extends SpecialMove {
    public Overheat() {
        super(Type.FIRE, 130, 90);
    }
    @Override protected void applySelfEffects(Pokemon atk){
        Effect effect = new Effect().stat(Stat.SPECIAL_ATTACK,-1);
        atk.addEffect(effect);
    }
    @Override
    protected String describe() {
        return "Использует способность Overheat";
    }
}