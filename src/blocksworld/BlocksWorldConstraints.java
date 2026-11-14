package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Exercice 2 : contraintes de base du monde des blocs.
 * 1. on_b ≠ on_b'  (deux blocs ne peuvent pas être au même endroit)
 * 2. (on_b = b') ⇒ fixed_b' = true  (si b est sur b', b' est indéplaçable)
 * 3. (on_b = -p) ⇒ free_p = false   (si b est dans p, p n'est pas libre)
 */
public class BlocksWorldConstraints {

    private BlocksWorldVariables bwVars;
    private Set<Constraint> constraints;

    public BlocksWorldConstraints(BlocksWorldVariables bwVars) {
        this.bwVars = bwVars;
        this.constraints = new HashSet<>();
        createConstraints();
    }

    private void createConstraints() {
        int n = bwVars.getNbBlocks();
        int m = bwVars.getNbPiles();

        // Contrainte 1 : on_b ≠ on_b'
        for (int b1 = 0; b1 < n; b1++)
            for (int b2 = b1 + 1; b2 < n; b2++)
                constraints.add(new DifferenceConstraint(bwVars.getOn(b1), bwVars.getOn(b2)));

        // Contrainte 2 : (on_b = b') ⇒ fixed_b' = true
        for (int b = 0; b < n; b++)
            for (int b2 = 0; b2 < n; b2++)
                if (b != b2)
                    constraints.add(new Implication(
                            bwVars.getOn(b), Set.of(b2),
                            bwVars.getFixed(b2), Set.of(true)));

        // Contrainte 3 : (on_b = -p) ⇒ free_p = false
        for (int b = 0; b < n; b++)
            for (int p = 1; p <= m; p++)
                constraints.add(new Implication(
                        bwVars.getOn(b), Set.of(-p),
                        bwVars.getFree(p), Set.of(false)));
    }

    public Set<Constraint> getConstraints() { return constraints; }
    public BlocksWorldVariables getBwVars() { return bwVars; }
}