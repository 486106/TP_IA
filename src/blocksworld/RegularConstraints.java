package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Exercice 3 : contraintes pour une configuration "régulière".
 * On limite les écarts autorisés entre un bloc et celui sur lequel il est posé.
 * 
 * Interprétation : l'écart (b2 - b1) doit appartenir à un ensemble E donné.
 * Ce n'est pas une régularité stricte par pile (écart constant), mais une
 * approximation binaire qui évite les écarts trop grands et les cycles courts.
 */
public class RegularConstraints {

    private BlocksWorldVariables bwVars;
    private Set<Constraint> constraints;
    // Écarts autorisés (positifs et négatifs)
    private static final Set<Integer> ALLOWED_DIFFS = Set.of(-4, -3, -2, -1, 1, 2, 3, 4);

    public RegularConstraints(BlocksWorldVariables bwVars) {
        this.bwVars = bwVars;
        this.constraints = new HashSet<>();
        createConstraints();
    }

    private void createConstraints() {
        int n = bwVars.getNbBlocks();
        // Pour chaque paire (b1, b2) avec b2 - b1 ∉ E, on interdit on_b2 = b1
        for (int b1 = 0; b1 < n; b1++) {
            for (int b2 = 0; b2 < n; b2++) {
                if (b1 == b2) continue;
                int diff = b2 - b1;
                if (!ALLOWED_DIFFS.contains(diff)) {
                    // Interdire on_b2 = b1
                    // Implication : (on_b2 = b1) ⇒ (fixed_b2 = false ∧ fixed_b2 = true) = faux
                    constraints.add(new Implication(
                            bwVars.getOn(b2), Set.of(b1),
                            bwVars.getFixed(b2), new HashSet<>() // conclusion vide = toujours faux
                    ));
                }
            }
        }
    }

    public Set<Constraint> getConstraints() { return constraints; }
}