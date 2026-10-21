package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;
import modelling.DifferenceConstraint;

/**
 * Démonstration : coloriage d'un graphe (3 pays voisins, 3 couleurs).
 * 
 * ici j'ai fais un demo pour voire l'application de mes solver 
 */
public class Demo {
    public static void main(String[] args) {
        // 3 pays A, B, C avec 3 couleurs
        Set<Object> colors = Set.of("rouge", "vert", "bleu");
        Variable a = new Variable("A", colors);
        Variable b = new Variable("B", colors);
        Variable c = new Variable("C", colors);

        Set<Variable> variables = Set.of(a, b, c);
        Set<Constraint> constraints = Set.of(
            new DifferenceConstraint(a, b),
            new DifferenceConstraint(b, c),
            new DifferenceConstraint(a, c)
        );

        // Résoudre avec BacktrackSolver
        System.out.println("BacktrackSolver");
        Solver solver = new BacktrackSolver(variables, constraints);
        Map<Variable, Object> solution = solver.solve();
        System.out.println("Solution : " + solution);

        // Résoudre avec MACSolver
        System.out.println("\nMACSolver");
        solver = new MACSolver(variables, constraints);
        solution = solver.solve();
        System.out.println("Solution : " + solution);

        // Résoudre avec HeuristicMACSolver
        System.out.println("\nHeuristicMACSolver");
        VariableHeuristic varH = new DomainSizeVariableHeuristic(false);
        ValueHeuristic valH = new RandomValueHeuristic(new Random(42));
        solver = new HeuristicMACSolver(variables, constraints, varH, valH);
        solution = solver.solve();
        System.out.println("Solution : " + solution);
    }
}