package planning;

import java.util.*;
import modelling.Variable;


public class BFSPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;

    private int exploredNodes = 0;
    private boolean nodeCountActive = false;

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

  
    private boolean openContains(Queue<Map<Variable, Object>> open, Map<Variable, Object> state) {
        for (Map<Variable, Object> s : open) {
            if (s.equals(state)) {
                return true;
            }
        }
        return false;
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

    @Override
    public Map<Variable, Object> getInitialState() {
        return initialState;
    }

    @Override
    public Set<Action> getActions() {
        return actions;
    }

    @Override
    public Goal getGoal() {
        return goal;
    }

  
    public void activateNodeCount(boolean activate) {
        this.nodeCountActive = activate;
    }


    public int getExploredNodes() {
        return exploredNodes;
    }
}