import pokemons.*;
import ru.ifmo.se.pokemon.*;


public class battle {
    public static void main(String[] args) {
        Battle b = new Battle();
        Bellossom p1 = new Bellossom("Bellossom", 1);
        Electrike p2 = new Electrike("Electrike", 1);
        Gloom p3 = new Gloom("Gloom", 1);
        Manectric p4 = new Manectric("Manectric", 1);
        Oddish p5 = new Oddish("Oddish", 1);
        Spinda p6 = new Spinda("Spinda", 1);
        b.addFoe(p1);
        b.addAlly(p2);
        b.addFoe(p3);
        b.addAlly(p4);
        b.addFoe(p5);
        b.addAlly(p6);
        b.go();
    }
}