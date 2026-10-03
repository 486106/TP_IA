package planning;

import java.util.*;
import modelling.Variable;

/**
 * Planificateur utilisant l'algorithme A*.
 * Combine le coût réel (Dijkstra) et une heuristique pour guider la recherche.
 * Optimal si l'heuristique est admissible.
 */
public class AStarPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private Heuristic heuristic;
    private int exploredNodes = 0;
    private boolean nodeCountActive = false;

    /**
     * Construit un planificateur A*.
     *
     * @param initialState l'état initial
     * @param actions      les actions disponibles
     * @param goal         le but à atteindre
     * @param heuristic    l'heuristique à utiliser
     */
    public AStarPlanner(Map<Variable, Object> initialState, Set<Action> actions,
                        Goal goal, Heuristic heuristic) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.heuristic = heuristic;
    }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;

        if (goal.isSatisfiedBy(initialState)) {
            return new ArrayList<>();
        }

        Map<Map<Variable, Object>, Integer> distance = new HashMap<>();
        Map<Map<Variable, Object>, Float> value = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> actionFromParent = new HashMap<>();

        PriorityQueue<AStarNode> open = new PriorityQueue<>();

        distance.put(initialState, 0);
        value.put(initialState, heuristic.estimate(initialState));
        father.put(initialState, null);
        open.add(new AStarNode(initialState, value.get(initialState)));

        while (!open.isEmpty()) {
            AStarNode currentNode = open.poll();
            Map<Variable, Object> currentState = currentNode.state;

            if (nodeCountActive) exploredNodes++;

            if (goal.isSatisfiedBy(currentState)) {
                return buildPlan(father, actionFromParent, currentState);
            }

            for (Action action : actions) {
                if (action.isApplicable(currentState)) {
                    Map<Variable, Object> nextState = action.successor(currentState);
                    int newGCost = distance.get(currentState) + action.getCost();

                    if (!distance.containsKey(nextState) || newGCost < distance.get(nextState)) {
                        distance.put(nextState, newGCost);
                        value.put(nextState, newGCost + heuristic.estimate(nextState));
                        father.put(nextState, new HashMap<>(currentState));
                        actionFromParent.put(nextState, action);
                        open.add(new AStarNode(nextState, value.get(nextState)));
                    }
                }
            }
        }

        return null;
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

    /**
     * Nœud de la file de priorité, trié par f(n) = g(n) + h(n).
     */
    private static class AStarNode implements Comparable<AStarNode> {
        Map<Variable, Object> state;
        float fCost;

        AStarNode(Map<Variable, Object> state, float fCost) {
            this.state = state;
            this.fCost = fCost;
        }

        @Override
        public int compareTo(AStarNode other) {
            return Float.compare(this.fCost, other.fCost);
        }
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