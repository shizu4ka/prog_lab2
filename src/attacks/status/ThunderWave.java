package attacks.status;

import ru.ifmo.se.pokemon.*;

final public class ThunderWave extends StatusMove {
    public ThunderWave() {
        super(Type.ELECTRIC, 0, 90);
    }
    @Override protected void applyOppEffects(Pokemon opp){
        Effect.paralyze(opp);
    }
    @Override
    protected String describe() {
        return "Использует способность Thunder Wave";
    }
}