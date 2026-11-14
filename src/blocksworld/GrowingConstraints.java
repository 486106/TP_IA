package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Exercice 4 : contraintes pour une configuration "croissante".
 * Un bloc ne peut être posé que sur un bloc plus petit (ou sur la table).
 * Donc si b2 est sur b1, alors b1 < b2.
 */
public class GrowingConstraints {

    private BlocksWorldVariables bwVars;
    private Set<Constraint> constraints;

    public GrowingConstraints(BlocksWorldVariables bwVars) {
        this.bwVars = bwVars;
        this.constraints = new HashSet<>();
        createConstraints();
    }

    private void createConstraints() {
        int n = bwVars.getNbBlocks();
        // Pour chaque paire (b1, b2) avec b2 ≤ b1, on interdit on_b2 = b1
        for (int b1 = 0; b1 < n; b1++) {
            for (int b2 = 0; b2 < n; b2++) {
                if (b1 == b2) continue;
                if (b2 <= b1) {
                    constraints.add(new Implication(
                            bwVars.getOn(b2), Set.of(b1),
                            bwVars.getFixed(b2), new HashSet<>() // interdit
                    ));
                }
            }
        }
    }

    public Set<Constraint> getConstraints() { return constraints; }
}