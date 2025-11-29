package attacks.special;

import ru.ifmo.se.pokemon.*;

final public class IcyWind extends SpecialMove {
    public IcyWind() {
        super(Type.ICE, 55, 95);
    }
    @Override protected void applyOppEffects(Pokemon opp){
        Effect effect = new Effect().stat(Stat.SPEED,-1);
        opp.addEffect(effect);
    }
    @Override
    protected String describe() {
        return "Использует способность Icy Wind";
    }

}