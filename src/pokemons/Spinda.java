package pokemons;
import attacks.physical.Facade;
import attacks.special.DreamEater;
import attacks.special.IcyWind;
import attacks.status.TeeterDance;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

final public class Spinda extends Pokemon {
    public Spinda(String name, int lvl){
        super(name,lvl);
        setStats(60, 60, 60, 60, 60, 60);
        setType(Type.NORMAL);
        setMove(new Facade(), new DreamEater(), new TeeterDance(), new IcyWind());
    }
}