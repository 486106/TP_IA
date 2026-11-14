package blocksworld;

import java.util.*;
import modelling.*;
import cp.*;

/**
 * Exercices 9 et 10 : résolution CSP du monde des blocs.
 * 
 * Ex 9 : contraintes régulières
 * Ex 10 : contraintes croissantes, puis régulières + croissantes
 */
public class DemoCSP {

    public static void main(String[] args) {
        int nbBlocks = 3, nbPiles = 2;

        BlocksWorldVariables bwVars = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksWorldConstraints bwC = new BlocksWorldConstraints(bwVars);
        RegularConstraints regC = new RegularConstraints(bwVars);
        GrowingConstraints growC = new GrowingConstraints(bwVars);

        System.out.println("=== CSP : Monde des blocs ===");
        System.out.println("Blocs : " + nbBlocks + ", Piles : " + nbPiles);
        System.out.println("Variables : " + bwVars.getVariables().size());
        System.out.println("Contraintes de base : " + bwC.getConstraints().size());

        // ============================================
        // Exercice 9 : régulières
        // ============================================
        System.out.println("\n=== Exercice 9 : Configuration régulière ===");
        Set<Constraint> regAll = new HashSet<>(bwC.getConstraints());
        regAll.addAll(regC.getConstraints());
        testSolvers(regAll, bwVars);

        // ============================================
        // Exercice 10 : croissantes
        // ============================================
        System.out.println("\n=== Exercice 10 : Configuration croissante ===");
        Set<Constraint> growAll = new HashSet<>(bwC.getConstraints());
        growAll.addAll(growC.getConstraints());
        testSolvers(growAll, bwVars);

        // ============================================
        // Exercice 10 (suite) : régulières + croissantes
        // ============================================
        System.out.println("\n=== Exercice 10 : Régulière ET croissante ===");
        Set<Constraint> regGrowAll = new HashSet<>(bwC.getConstraints());
        regGrowAll.addAll(regC.getConstraints());
        regGrowAll.addAll(growC.getConstraints());
        testSolvers(regGrowAll, bwVars);
    }

    private static void testSolvers(Set<Constraint> constraints, BlocksWorldVariables bwVars) {
        // 1. BacktrackSolver
        long start = System.nanoTime();
        Solver backtrack = new BacktrackSolver(bwVars.getVariables(), constraints);
        Map<Variable, Object> sol1 = backtrack.solve();
        long end = System.nanoTime();
        printResult("BacktrackSolver", sol1, (end - start) / 1_000_000.0);

        // 2. MACSolver
        start = System.nanoTime();
        Solver mac = new MACSolver(bwVars.getVariables(), constraints);
        Map<Variable, Object> sol2 = mac.solve();
        end = System.nanoTime();
        printResult("MACSolver", sol2, (end - start) / 1_000_000.0);

        // 3. HeuristicMACSolver
        VariableHeuristic varH = new DomainSizeVariableHeuristic(false);
        ValueHeuristic valH = new RandomValueHeuristic(new Random(42));
        start = System.nanoTime();
        Solver hMac = new HeuristicMACSolver(bwVars.getVariables(), constraints, varH, valH);
        Map<Variable, Object> sol3 = hMac.solve();
        end = System.nanoTime();
        printResult("HeuristicMACSolver", sol3, (end - start) / 1_000_000.0);
    }

    private static void printResult(String solver, Map<Variable, Object> solution, double timeMs) {
    if (solution == null) {
        System.out.printf("  %-20s : Pas de solution (%.2f ms)%n", solver, timeMs);
    } else {
        System.out.printf("  %-20s : Solution (%.2f ms)%n", solver, timeMs);
        // Afficher les variables on_b
        List<Variable> onVars = new ArrayList<>();
        for (Variable v : solution.keySet()) {
            if (v.getName().startsWith("on_")) onVars.add(v);
        }
        onVars.sort(Comparator.comparing(Variable::getName));
        for (Variable v : onVars) {
            System.out.println("      " + v + " = " + solution.get(v));
        }
    }
}
}