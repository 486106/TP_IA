package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Exercice 5 : démonstration du monde des blocs.
 * Teste plusieurs configurations (valides et invalides) contre les contraintes.
 */
public class Demo {

    public static void main(String[] args) {
        int nbBlocks = 3, nbPiles = 2;

        BlocksWorldVariables bwVars = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksWorldConstraints bwConstraints = new BlocksWorldConstraints(bwVars);
        RegularConstraints regConstraints = new RegularConstraints(bwVars);
        GrowingConstraints growConstraints = new GrowingConstraints(bwVars);

        System.out.println("=== Monde des blocs ===");
        System.out.println("Blocs : " + nbBlocks + ", Piles : " + nbPiles);
        System.out.println("Variables : " + bwVars.getVariables().size());
        System.out.println("Contraintes de base : " + bwConstraints.getConstraints().size());
        System.out.println("Contraintes régulières : " + regConstraints.getConstraints().size());
        System.out.println("Contraintes croissantes : " + growConstraints.getConstraints().size());

        // ============================================
        // Configuration 1 : valide (A sur B, C sur table)
        // ============================================
        System.out.println("\n=== Config 1 : A sur table, B sur A, C sur table ===");
        Map<Variable, Object> config1 = new HashMap<>();
        config1.put(bwVars.getOn(0), -1);   // A sur table pile 1
        config1.put(bwVars.getOn(1), 0);    // B sur A
        config1.put(bwVars.getOn(2), -2);   // C sur table pile 2
        config1.put(bwVars.getFixed(0), true);
        config1.put(bwVars.getFixed(1), false);
        config1.put(bwVars.getFixed(2), false);
        config1.put(bwVars.getFree(1), false);
        config1.put(bwVars.getFree(2), false);
        testAll("Config 1", config1, bwConstraints, regConstraints, growConstraints);

        // ============================================
        // Configuration 2 : invalide (deux blocs sur le même)
        // ============================================
        System.out.println("\n=== Config 2 : B et C sur A (INVALIDE) ===");
        Map<Variable, Object> config2 = new HashMap<>();
        config2.put(bwVars.getOn(0), -1);   // A sur table pile 1
        config2.put(bwVars.getOn(1), 0);    // B sur A
        config2.put(bwVars.getOn(2), 0);    // C sur A AUSSI (invalide !)
        config2.put(bwVars.getFixed(0), true);
        config2.put(bwVars.getFixed(1), false);
        config2.put(bwVars.getFixed(2), false);
        config2.put(bwVars.getFree(1), false);
        config2.put(bwVars.getFree(2), false);
        testAll("Config 2", config2, bwConstraints, regConstraints, growConstraints);

        // ============================================
        // Configuration 3 : invalide (fixed mal mis)
        // ============================================
        System.out.println("\n=== Config 3 : B sur A mais fixed_A = false (INVALIDE) ===");
        Map<Variable, Object> config3 = new HashMap<>();
        config3.put(bwVars.getOn(0), -1);   // A sur table pile 1
        config3.put(bwVars.getOn(1), 0);    // B sur A
        config3.put(bwVars.getOn(2), -2);   // C sur table pile 2
        config3.put(bwVars.getFixed(0), false);  // ← devrait être true
        config3.put(bwVars.getFixed(1), false);
        config3.put(bwVars.getFixed(2), false);
        config3.put(bwVars.getFree(1), false);
        config3.put(bwVars.getFree(2), false);
        testAll("Config 3", config3, bwConstraints, regConstraints, growConstraints);

        // ============================================
        // Configuration 4 : valide (pile vide)
        // ============================================
        System.out.println("\n=== Config 4 : A et B sur table, C sur A ===");
        Map<Variable, Object> config4 = new HashMap<>();
        config4.put(bwVars.getOn(0), -1);   // A sur table pile 1
        config4.put(bwVars.getOn(1), -2);   // B sur table pile 2
        config4.put(bwVars.getOn(2), 0);    // C sur A
        config4.put(bwVars.getFixed(0), true);
        config4.put(bwVars.getFixed(1), false);
        config4.put(bwVars.getFixed(2), false);
        config4.put(bwVars.getFree(1), false);
        config4.put(bwVars.getFree(2), false);
        testAll("Config 4", config4, bwConstraints, regConstraints, growConstraints);
    }

    private static void testAll(String name, Map<Variable, Object> config,
                                 BlocksWorldConstraints bwC,
                                 RegularConstraints regC,
                                 GrowingConstraints growC) {
        System.out.println("  Base          : " + test(bwC.getConstraints(), config));
        System.out.println("  Régulières    : " + test(regC.getConstraints(), config));
        System.out.println("  Croissantes   : " + test(growC.getConstraints(), config));
    }

    private static String test(Set<Constraint> constraints, Map<Variable, Object> config) {
        for (Constraint c : constraints) {
            boolean all = true;
            for (Variable v : c.getScope()) {
                if (!config.containsKey(v)) { all = false; break; }
            }
            if (all && !c.isSatisfiedBy(config)) return "❌";
        }
        return "✅";
    }
}