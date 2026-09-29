package planning;

import java.util.*;
import modelling.Variable;

public class TestPlanner {
    public static void main(String[] args) {
        Set<Object> domain = new HashSet<>();
        domain.add(0);
        domain.add(1);
        domain.add(2);
        
        Variable x = new Variable("x", domain);
        Variable y = new Variable("y", domain);
        
        Map<Variable, Object> initialState = new HashMap<>();
        initialState.put(x, 0);
        initialState.put(y, 0);
        
        Map<Variable, Object> goalMap = new HashMap<>();
        goalMap.put(x, 2);
        goalMap.put(y, 2);
        Goal goal = new BasicGoal(goalMap);
        
        Set<Action> actions = new HashSet<>();
        Map<Variable, Object> precond, effect;
        
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(x, 1);
        actions.add(new BasicAction(precond, effect, 1));
        
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(y, 1);
        actions.add(new BasicAction(precond, effect, 1));
        
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(x, 2);
        actions.add(new BasicAction(precond, effect, 2));
        
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(y, 2);
        actions.add(new BasicAction(precond, effect, 2));
        
        System.out.println("=== Test DFS ===");
        DFSPlanner dfs = new DFSPlanner(initialState, actions, goal);
        dfs.activateNodeCount(true);
        List<Action> plan = dfs.plan();
        System.out.println("Plan: " + (plan != null ? plan.size() + " actions" : "Pas de plan"));
        System.out.println("Nœuds explorés: " + dfs.getExploredNodes());
        
        System.out.println("\n=== Test BFS ===");
        BFSPlanner bfs = new BFSPlanner(initialState, actions, goal);
        bfs.activateNodeCount(true);
        plan = bfs.plan();
        System.out.println("Plan: " + (plan != null ? plan.size() + " actions" : "Pas de plan"));
        System.out.println("Nœuds explorés: " + bfs.getExploredNodes());
        
        System.out.println("\n=== Test Dijkstra ===");
        DijkstraPlanner dijkstra = new DijkstraPlanner(initialState, actions, goal);
        dijkstra.activateNodeCount(true);
        plan = dijkstra.plan();
        System.out.println("Plan: " + (plan != null ? plan.size() + " actions" : "Pas de plan"));
        System.out.println("Nœuds explorés: " + dijkstra.getExploredNodes());
        
        // Pour A*, on crée une heuristique anonyme (retourne toujours 0)
        System.out.println("\n=== Test A* (h=0) ===");
        Heuristic h0 = new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                return 0;
            }
        };
        AStarPlanner astar = new AStarPlanner(initialState, actions, goal, h0);
        astar.activateNodeCount(true);
        plan = astar.plan();
        System.out.println("Plan: " + (plan != null ? plan.size() + " actions" : "Pas de plan"));
        System.out.println("Nœuds explorés: " + astar.getExploredNodes());
    }
}