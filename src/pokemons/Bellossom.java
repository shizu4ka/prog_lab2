package pokemons;

import attacks.physical.LeafBlade;

final public class Bellossom extends Oddish{
    public Bellossom(String name,int lvl){
        super(name,lvl);
        setStats(75,80,95,90,100,50);
        addMove(new LeafBlade());
    }
}
