package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur utilisant la recherche en largeur (BFS).
 * Explore les états niveau par niveau et trouve toujours le plan le plus court
 * lorsque tous les coûts sont égaux.
 */
public class BFSPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private int exploredNodes = 0;
    private boolean nodeCountActive = false;

    /**
     * Construit un planificateur BFS.
     *
     * @param initialState l'état initial
     * @param actions      les actions disponibles
     * @param goal         le but à atteindre
     */
    public BFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
    }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;

        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> actionFromParent = new HashMap<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();
        Queue<Map<Variable, Object>> open = new LinkedList<>();

        if (goal.isSatisfiedBy(initialState)) {
            return new ArrayList<>();
        }

        father.put(initialState, null);
        open.add(initialState);
        closed.add(new HashMap<>(initialState));

        while (!open.isEmpty()) {
            Map<Variable, Object> state = open.poll();

            if (nodeCountActive) {
                exploredNodes++;
            }

            closed.add(new HashMap<>(state));

            for (Action action : actions) {
                if (action.isApplicable(state)) {
                    Map<Variable, Object> next = action.successor(state);

                    if (!closed.contains(next) && !openContains(open, next)) {
                        father.put(next, new HashMap<>(state));
                        actionFromParent.put(next, action);

                        if (goal.isSatisfiedBy(next)) {
                            return buildPlan(father, actionFromParent, next);
                        }

                        open.add(next);
                    }
                }
            }
        }

        return null;
    }

    /**
     * Vérifie si un état est déjà dans la file open.
     *
     * @param open  la file
     * @param state l'état à chercher
     * @return true si l'état est dans open
     */
    private boolean openContains(Queue<Map<Variable, Object>> open, Map<Variable, Object> state) {
        for (Map<Variable, Object> s : open) {
            if (s.equals(state)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Reconstruit le plan en remontant depuis le but jusqu'à l'état initial.
     *
     * @param father           map état → parent
     * @param actionFromParent map état → action
     * @param goalState        l'état but
     * @return le plan dans le bon ordre
     */
    private List<Action> buildPlan(Map<Map<Variable, Object>, Map<Variable, Object>> father,
                                   Map<Map<Variable, Object>, Action> actionFromParent,
                                   Map<Variable, Object> goalState) {
        List<Action> plan = new ArrayList<>();
        Map<Variable, Object> current = goalState;

        while (father.get(current) != null) {
            plan.add(actionFromParent.get(current));
            current = father.get(current);
        }

        Collections.reverse(plan);
        return plan;
    }

    @Override
    public Map<Variable, Object> getInitialState() { return initialState; }

    @Override
    public Set<Action> getActions() { return actions; }

    @Override
    public Goal getGoal() { return goal; }

    public void activateNodeCount(boolean activate) { this.nodeCountActive = activate; }

    public int getExploredNodes() { return exploredNodes; }
}