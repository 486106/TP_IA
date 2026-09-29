package planning;

import java.util.*;
import modelling.Variable;

public class DijkstraPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private int exploredNodes = 0;
    private boolean nodeCountActive = false;

    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
    }

    @Override
    public List<Action> plan() {
        exploredNodes = 0;

      
        if (goal.isSatisfiedBy(initialState)) {
            return new ArrayList<>();
        }

     
        Map<Map<Variable, Object>, Integer> distance = new HashMap<>();
   
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
     
        Map<Map<Variable, Object>, Action> actionFromParent = new HashMap<>();

        PriorityQueue<Node> open = new PriorityQueue<>();
        open.add(new Node(initialState, 0));
        distance.put(initialState, 0);
        father.put(initialState, null);

        while (!open.isEmpty()) {
            Node currentNode = open.poll();
            Map<Variable, Object> currentState = currentNode.state;

            if (nodeCountActive) exploredNodes++;

          
            if (goal.isSatisfiedBy(currentState)) {
                return buildPlan(father, actionFromParent, currentState);
            }

            for (Action action : actions) {
                if (action.isApplicable(currentState)) {
                    Map<Variable, Object> nextState = action.successor(currentState);
                    int newCost = distance.get(currentState) + action.getCost();

                 
                    if (!distance.containsKey(nextState) || newCost < distance.get(nextState)) {
                        distance.put(nextState, newCost);
                        father.put(nextState, new HashMap<>(currentState));
                        actionFromParent.put(nextState, action);
                        open.add(new Node(nextState, newCost));
                    }
                }
            }
        }

        return null;
    }

   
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

    private static class Node implements Comparable<Node> {
        Map<Variable, Object> state;
        int cost;

        Node(Map<Variable, Object> state, int cost) {
            this.state = state;
            this.cost = cost;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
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