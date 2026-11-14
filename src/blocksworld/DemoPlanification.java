package blocksworld;

import java.util.*;
import planning.*;
import modelling.Variable;

/**
 * Exercice 8 : démonstration des planificateurs sur le monde des blocs.
 * 
 * État initial : A sur table pile 1, B sur C, C sur table pile 2.
 * But (partiel) : A sur table pile 1, B sur A, C sur B.
 * 
 * Preuve d'atteignabilité (2 actions) :
 * 1. Déplacer B de C vers A → A sur table, B sur A, C sur table.
 * 2. Déplacer C de table pile 2 vers B → A sur table, B sur A, C sur B. 
 */
public class DemoPlanification {

    public static void main(String[] args) {
        int nbBlocks = 3, nbPiles = 2;

        BlocksWorldVariables bwVars = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksWorldActions bwActions = new BlocksWorldActions(bwVars);

        System.out.println("=== Planification ===");
        System.out.println("Blocs : " + nbBlocks + ", Piles : " + nbPiles);
        System.out.println("Actions : " + bwActions.getActions().size());

        // État initial : A sur table pile 1, B sur C, C sur table pile 2
        Map<Variable, Object> init = new HashMap<>();
        init.put(bwVars.getOn(0), -1);   // A sur table pile 1
        init.put(bwVars.getOn(1), 2);    // B sur C (bloc 2)
        init.put(bwVars.getOn(2), -2);   // C sur table pile 2
        init.put(bwVars.getFixed(0), false);  // A est en haut
        init.put(bwVars.getFixed(1), false);  // B est en haut
        init.put(bwVars.getFixed(2), true);   // C a B sur lui
        init.put(bwVars.getFree(1), false);   // pile 1 contient A
        init.put(bwVars.getFree(2), false);   // pile 2 contient C

        // But partiel : A sur table pile 1, B sur A, C sur B
        Map<Variable, Object> goalMap = new HashMap<>();
        goalMap.put(bwVars.getOn(0), -1);  // A sur table pile 1
        goalMap.put(bwVars.getOn(1), 0);   // B sur A
        goalMap.put(bwVars.getOn(2), 1);   // C sur B
        Goal goal = new BasicGoal(goalMap);

        // Tester les planificateurs
        System.out.println("\n=== Planificateurs ===");
        testPlanner("DFS", new DFSPlanner(init, bwActions.getActions(), goal));
        testPlanner("BFS", new BFSPlanner(init, bwActions.getActions(), goal));
        testPlanner("Dijkstra", new DijkstraPlanner(init, bwActions.getActions(), goal));
        testPlanner("A* (h1)", new AStarPlanner(init, bwActions.getActions(), goal,
                BlocksWorldHeuristics.h1(goalMap)));
        testPlanner("A* (h2)", new AStarPlanner(init, bwActions.getActions(), goal,
                BlocksWorldHeuristics.h2(goalMap)));
    }

    private static void testPlanner(String name, Planner planner) {
        long start = System.nanoTime();
        List<Action> plan = planner.plan();
        long end = System.nanoTime();

        double timeMs = (end - start) / 1_000_000.0;
        String planStr = (plan != null) ? plan.size() + " actions" : "Pas de plan";

        System.out.printf("  %-12s : %-12s | %.2f ms%n", name, planStr, timeMs);
    }
}