package pokemons;

import attacks.physical.WildCharge;
import attacks.status.Swagger;
import attacks.status.ThunderWave;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Electrike extends Pokemon {
    public Electrike(String name, int lvl){
        super(name,lvl);
        setStats(40, 45, 40, 65,40,65);
        setType(Type.ELECTRIC);
        setMove(new Swagger(),new WildCharge(), new ThunderWave());
    }
}
