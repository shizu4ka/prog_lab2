package pokemons;

import attacks.special.Overheat;


final public class Manectric extends Electrike {
    public Manectric(String name,int lvl){
        super(name,lvl);
        setStats(70,75,60,105,60,105);
        addMove(new Overheat());
    }
}
