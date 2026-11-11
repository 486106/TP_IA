package blocksworld;

import java.util.*;
import modelling.Variable;
import planning.*;

/**
 * Exercice 8 : démonstration des planificateurs sur le monde des blocs.
 * 
 * But : C sur B, B sur A, A sur table pile 1.
 */
public class BlocksWorldPlanner {

    public static void main(String[] args) {
        int nbBlocks = 3, nbPiles = 2;

        BlocksWorldVariables bwVars = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksWorldConstraints bwConstraints = new BlocksWorldConstraints(bwVars);
        BlocksWorldActions bwActions = new BlocksWorldActions(bwVars);

        System.out.println("=== Planification ===");
        System.out.println("Blocs : " + nbBlocks + ", Piles : " + nbPiles);
        System.out.println("Actions : " + bwActions.getActions().size());

        // État initial : A sur table pile 1, B sur A, C sur table pile 2
        Map<Variable, Object> init = new HashMap<>();
        init.put(bwVars.getOn(0), -1);
        init.put(bwVars.getOn(1), 0);
        init.put(bwVars.getOn(2), -2);
        init.put(bwVars.getFixed(0), true);
        init.put(bwVars.getFixed(1), false);
        init.put(bwVars.getFixed(2), false);
        init.put(bwVars.getFree(1), false);
        init.put(bwVars.getFree(2), false);

        // But : C sur B, B sur A, A sur table pile 1
        Map<Variable, Object> goalMap = new HashMap<>();
        goalMap.put(bwVars.getOn(0), -1);
        goalMap.put(bwVars.getOn(1), 0);
        goalMap.put(bwVars.getOn(2), 1);
        Goal goal = new BasicGoal(goalMap);

        // Tester les planificateurs
        testPlanner("DFS", new DFSPlanner(init, bwActions.getActions(), goal));
        testPlanner("BFS", new BFSPlanner(init, bwActions.getActions(), goal));
        testPlanner("Dijkstra", new DijkstraPlanner(init, bwActions.getActions(), goal));

        // A* avec h1
        Heuristic h1 = BlocksWorldHeuristics.h1(goalMap);
        testPlanner("A* (h1)", new AStarPlanner(init, bwActions.getActions(), goal, h1));

        // A* avec h2
        Heuristic h2 = BlocksWorldHeuristics.h2(goalMap);
        testPlanner("A* (h2)", new AStarPlanner(init, bwActions.getActions(), goal, h2));
    }

    private static void testPlanner(String name, Planner planner) {
        long start = System.nanoTime();
        List<Action> plan = planner.plan();
        long end = System.nanoTime();

        double timeMs = (end - start) / 1_000_000.0;
        String planStr = (plan != null) ? plan.size() + " actions" : "Pas de plan";

        System.out.printf("  %-12s : %-12s | %.2f ms%n", name, planStr, timeMs);

        if (plan != null && !plan.isEmpty()) {
            System.out.println("    Plan trouvé :");
            for (int i = 0; i < plan.size(); i++) {
                System.out.println("      " + (i + 1) + ". " + plan.get(i));
            }
        }
    }
}