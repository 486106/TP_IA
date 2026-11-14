package blocksworld;

import java.util.*;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import modelling.Variable;
import planning.Action;
import planning.AStarPlanner;
import planning.BFSPlanner;
import planning.DFSPlanner;
import planning.DijkstraPlanner;
import planning.Heuristic;
import planning.Planner;
import planning.*;
import bwmodel.BWState;
import bwmodel.BWStateBuilder;
import bwui.BWIntegerGUI;
import bwui.BWComponent;

/**
 * Démo graphique : lance TOUS les planificateurs, affiche leurs stats,
 * puis simule le plan de chacun dans une fenêtre séparée.
 */
public class DemoGraphique {

    public static void main(String[] args) throws InterruptedException {
        int nbBlocks = 5;
        int nbPiles = 5;

        BlocksWorldVariables bwVars = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksWorldActions bwActions = new BlocksWorldActions(bwVars);

        // ============================================
        // État initial
        // ============================================
        Map<Variable, Object> init = new HashMap<>();
        init.put(bwVars.getOn(0), -1);
        init.put(bwVars.getOn(1), 0);
        init.put(bwVars.getOn(2), 1);
        init.put(bwVars.getOn(3), -2);
        init.put(bwVars.getOn(4), -3);
        init.put(bwVars.getFixed(0), true);
        init.put(bwVars.getFixed(1), true);
        init.put(bwVars.getFixed(2), false);
        init.put(bwVars.getFixed(3), false);
        init.put(bwVars.getFixed(4), false);
        init.put(bwVars.getFree(1), false);
        init.put(bwVars.getFree(2), false);
        init.put(bwVars.getFree(3), false);
        init.put(bwVars.getFree(4), true);
        init.put(bwVars.getFree(5), true);

        // ============================================
        // But
        // ============================================
        Map<Variable, Object> goalMap = new HashMap<>();
        goalMap.put(bwVars.getOn(0), -1);
        goalMap.put(bwVars.getOn(3), 0);
        goalMap.put(bwVars.getOn(4), 3);
        Goal goal = new BasicGoal(goalMap);

        // ============================================
        // Lancer TOUS les planificateurs
        // ============================================
        System.out.println("=== Planification : tous les planificateurs ===");

        List<Planner> planners = new ArrayList<>();
        List<String> names = new ArrayList<>();
        

        /// il n'est pas optimiser le risque de stackoverflow
        //planners.add(new DFSPlanner(init, bwActions.getActions(), goal));
        //names.add("DFS");

        planners.add(new BFSPlanner(init, bwActions.getActions(), goal));
        names.add("BFS");

        planners.add(new DijkstraPlanner(init, bwActions.getActions(), goal));
        names.add("Dijkstra");

        Heuristic h = BlocksWorldHeuristics.h1(goalMap);
        planners.add(new AStarPlanner(init, bwActions.getActions(), goal, h));
        names.add("A* (h1)");

        // Lancer et collecter les plans
        List<List<Action>> plans = new ArrayList<>();
        for (int i = 0; i < planners.size(); i++) {
            Planner p = planners.get(i);
            long start = System.nanoTime();
            List<Action> plan = p.plan();
            long end = System.nanoTime();
            double timeMs = (end - start) / 1_000_000.0;

            plans.add(plan);
            String planStr = (plan != null) ? plan.size() + " actions" : "Pas de plan";
            System.out.printf("  %-10s : %-12s | %.2f ms%n",
                    names.get(i), planStr, timeMs);
        }

        // ============================================
        // Afficher une fenêtre par planificateur
        // ============================================
        for (int i = 0; i < planners.size(); i++) {
            if (plans.get(i) != null && !plans.get(i).isEmpty()) {
                afficherPlan(names.get(i), init, plans.get(i), bwVars, nbBlocks, i);
            }
        }

        System.out.println("\nToutes les simulations sont lancées.");
    }

    /**
     * Affiche une fenêtre graphique et simule le plan.
     */
    private static void afficherPlan(String title, Map<Variable, Object> init,
                                      List<Action> plan, BlocksWorldVariables bwVars,
                                      int nbBlocks, int offset) {
        BWIntegerGUI gui = new BWIntegerGUI(nbBlocks);
        JFrame frame = new JFrame("BlocksWorld — " + title);
        BWState<Integer> bwState = makeBWState(init, bwVars, nbBlocks);
        BWComponent<Integer> component = gui.getComponent(bwState);
        frame.add(component);
        frame.pack();
        frame.setLocation(offset * 50, offset * 50);
        frame.setVisible(true);

        // Lancer la simulation dans un thread séparé
        new Thread(() -> {
            try {
                Map<Variable, Object> state = new HashMap<>(init);
                for (Action a : plan) {
                    Thread.sleep(1000);
                    Map<Variable, Object> newState = a.successor(state);
                    SwingUtilities.invokeLater(() ->
                            component.setState(makeBWState(newState, bwVars, nbBlocks)));
                    state = newState;
                }
                System.out.println("" + title + " : simulation terminée.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    /**
     * Convertit une Map<Variable,Object> en BWState<Integer> pour l'affichage.
     */
    private static BWState<Integer> makeBWState(Map<Variable, Object> state,
                                                  BlocksWorldVariables bwVars,
                                                  int nbBlocks) {
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(nbBlocks);
        for (int b = 0; b < nbBlocks; b++) {
            Variable onB = bwVars.getOn(b);
            int under = (int) state.get(onB);
            if (under >= 0) {
                builder.setOn(b, under);
            }
        }
        return builder.getState();
    }
}