package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur utilisant la recherche en profondeur (DFS).
 * Explore un chemin en profondeur avant de revenir en arrière (backtracking).
 */
public class DFSPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private int exploredNodes = 0;
    private boolean nodeCountActive = false;

    /**
     * Construit un planificateur DFS.
     *
     * @param initialState l'état initial
     * @param actions      les actions disponibles
     * @param goal         le but à atteindre
     */
    public DFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
    }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;
        Set<Map<Variable, Object>> closed = new HashSet<>();
        closed.add(new HashMap<>(initialState));
        List<Action> plan = new ArrayList<>();

        if (dfs(initialState, plan, closed)) {
            return plan;
        }
        return null;
    }

    /**
     * Méthode récursive qui explore en profondeur.
     *
     * @param state  l'état courant
     * @param plan   le plan en construction
     * @param closed les états déjà visités
     * @return true si un plan a été trouvé
     */
    private boolean dfs(Map<Variable, Object> state,
                        List<Action> plan,
                        Set<Map<Variable, Object>> closed) {

        if (nodeCountActive) {
            exploredNodes++;
        }

        if (goal.isSatisfiedBy(state)) {
            return true;
        }

        for (Action action : actions) {
            if (action.isApplicable(state)) {
                Map<Variable, Object> next = action.successor(state);

                if (!closed.contains(next)) {
                    plan.add(action);
                    closed.add(new HashMap<>(next));

                    if (dfs(next, plan, closed)) {
                        return true;
                    }

                    // Backtracking
                    plan.remove(plan.size() - 1);
                }
            }
        }

        return false;
    }

    @Override
    public Map<Variable, Object> getInitialState() { return initialState; }

    @Override
    public Set<Action> getActions() { return actions; }

    @Override
    public Goal getGoal() { return goal; }

    /**
     * Active ou désactive le comptage des nœuds explorés.
     *
     * @param activate true pour activer
     */
    public void activateNodeCount(boolean activate) { this.nodeCountActive = activate; }

    /**
     * @return le nombre de nœuds explorés
     */
    public int getExploredNodes() { return exploredNodes; }
}