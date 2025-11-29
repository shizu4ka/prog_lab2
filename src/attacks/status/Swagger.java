package attacks.status;

import ru.ifmo.se.pokemon.*;

final public class Swagger extends StatusMove {
    public Swagger() {
        super(Type.NORMAL, 0, 85);
    }
    @Override protected void applyOppEffects(Pokemon opp){
        Effect effect = new Effect().stat(Stat.ATTACK,2);
        Effect.confuse(opp);
        opp.addEffect(effect);
    }
    @Override
    protected String describe() {
        return "Использует способность Swagger";
    }
}