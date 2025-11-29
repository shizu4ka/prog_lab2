package attacks.special;

import ru.ifmo.se.pokemon.*;

final public class DazzlingGleam extends SpecialMove {
    public DazzlingGleam() {
        super(Type.FAIRY, 80, 100);
    }
    @Override
    protected String describe() {
        return "Использует способность Dazzling Gleam";
    }
}