package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Exercice 3 : contraintes pour une configuration "régulière".
 * (On simplifie en interdisant on_b = b' si b' > b.)
 */
public class RegularConstraints {

    private BlocksWorldVariables bwVars;
    private Set<Constraint> constraints;

    public RegularConstraints(BlocksWorldVariables bwVars) {
        this.bwVars = bwVars;
        this.constraints = new HashSet<>();
        createConstraints();
    }

    private void createConstraints() {
        int n = bwVars.getNbBlocks();
        for (int b = 0; b < n; b++)
            for (int b2 = b + 1; b2 < n; b2++)
                constraints.add(new Implication(bwVars.getOn(b), Set.of(b2), bwVars.getFixed(b), new HashSet<>()));
    }

    public Set<Constraint> getConstraints() { return constraints; }
}
