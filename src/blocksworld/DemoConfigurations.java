package blocksworld;

import java.util.*;
import modelling.*;

/**
 * Exercice 5 : démonstration de quelques configurations du monde des blocs.
 * Teste si elles satisfont les contraintes de base, régulières et croissantes.
 */
public class DemoConfigurations {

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

        // Config 1 : A sur table pile 1, B sur A, C sur table pile 2  (valide de base)
        Map<Variable, Object> c1 = new HashMap<>();
        c1.put(bwVars.getOn(0), -1);
        c1.put(bwVars.getOn(1), 0);
        c1.put(bwVars.getOn(2), -2);
        c1.put(bwVars.getFixed(0), true);
        c1.put(bwVars.getFixed(1), false);
        c1.put(bwVars.getFixed(2), false);
        c1.put(bwVars.getFree(1), false);
        c1.put(bwVars.getFree(2), false);
        afficher("Config 1 (B sur A, C sur table pile 2)", c1, bwVars,
                bwConstraints, regConstraints, growConstraints);

        // Config 2 : B et C sur A  (invalide : contrainte 1)
        Map<Variable, Object> c2 = new HashMap<>(c1);
        c2.put(bwVars.getOn(2), 0);
        afficher("Config 2 (B et C sur A)", c2, bwVars,
                bwConstraints, regConstraints, growConstraints);

        // Config 3 : B sur A mais fixed_A = false  (invalide : contrainte 2)
        Map<Variable, Object> c3 = new HashMap<>(c1);
        c3.put(bwVars.getFixed(0), false);
        afficher("Config 3 (B sur A mais fixed_A = false)", c3, bwVars,
                bwConstraints, regConstraints, growConstraints);

        // Config 4 : B sur C (b2=1 sur b1=2 → b2 < b1)  (invalide : croissante)
        Map<Variable, Object> c4 = new HashMap<>(c1);
        c4.put(bwVars.getOn(1), 2);
        c4.put(bwVars.getFixed(2), true);
        c4.put(bwVars.getFixed(0), false);
        afficher("Config 4 (B sur C, décroissant)", c4, bwVars,
                bwConstraints, regConstraints, growConstraints);
    }

    private static void afficher(String nom, Map<Variable, Object> config,
                                  BlocksWorldVariables bwVars,
                                  BlocksWorldConstraints bwC,
                                  RegularConstraints regC,
                                  GrowingConstraints growC) {
        System.out.println("\n=== " + nom + " ===");
        for (int b = 0; b < bwVars.getNbBlocks(); b++) {
            Object v = config.get(bwVars.getOn(b));
            String loc = (v instanceof Integer && (Integer) v < 0)
                    ? "table pile " + (-(Integer) v)
                    : "sur bloc " + v;
            System.out.println("  Bloc " + b + " : " + loc);
        }
        System.out.println("  Base          : " + test(bwC.getConstraints(), config));
        System.out.println("  Régulières    : " + test(regC.getConstraints(), config));
        System.out.println("  Croissantes   : " + test(growC.getConstraints(), config));
    }

    private static String test(Set<Constraint> cs, Map<Variable, Object> config) {
        for (Constraint c : cs) {
            boolean all = true;
            for (Variable v : c.getScope()) {
                if (!config.containsKey(v)) { all = false; break; }
            }
            if (all && !c.isSatisfiedBy(config)) return "echec";
        }
        return "validez";
    }
}