package attacks.status;

import ru.ifmo.se.pokemon.*;

final public class TeeterDance extends StatusMove {
    public TeeterDance() {
        super(Type.NORMAL, 0, 100);
    }
    @Override protected void applyOppEffects(Pokemon opp){
        Effect.confuse(opp);
    }
    @Override
    protected String describe() {
        return "Использует способность Teeter Dance";
    }
}