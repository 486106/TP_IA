package cp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import modelling.Variable;

/**
 * Heuristique qui ordonne les valeurs de manière aléatoire.
 */
public class RandomValueHeuristic implements ValueHeuristic {

    private Random random;

    /**
     * Construit l'heuristique avec un générateur aléatoire.
     *
     * @param random le générateur aléatoire
     */
    public RandomValueHeuristic(Random random) {
        this.random = random;
    }

    @Override
    public List<Object> ordering(Variable variable, Set<Object> domain) {
        List<Object> values = new ArrayList<>(domain);
        Collections.shuffle(values, random);
        return values;
    }
}