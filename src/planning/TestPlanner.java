package planning;

import java.util.*;
import modelling.Variable;

public class TestPlanner {
    public static void main(String[] args) {
        // ============================================
        // Problème de test
        // ============================================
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
        
        // Action : x → 1
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(x, 1);
        actions.add(new BasicAction(precond, effect, 1));
        
        // Action : y → 1
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(y, 1);
        actions.add(new BasicAction(precond, effect, 1));
        
        // Action : x → 2 (coût 2)
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(x, 2);
        actions.add(new BasicAction(precond, effect, 2));
        
        // Action : y → 2 (coût 2)
        precond = new HashMap<>();
        effect = new HashMap<>();
        effect.put(y, 2);
        actions.add(new BasicAction(precond, effect, 2));
        
        System.out.println("=== Comparaison des planificateurs ===");
        System.out.println("(même problème : x:0→2, y:0→2)\n");
        
        // ============================================
        // DFS
        // ============================================
        DFSPlanner dfs = new DFSPlanner(initialState, actions, goal);
        dfs.activateNodeCount(true);
        long t1 = System.nanoTime();
        List<Action> plan = dfs.plan();
        long t2 = System.nanoTime();
        System.out.println("DFS     : " + (plan != null ? plan.size() : "null") 
            + " actions, " + dfs.getExploredNodes() + " nœuds");
        
        // ============================================
        // BFS
        // ============================================
        BFSPlanner bfs = new BFSPlanner(initialState, actions, goal);
        bfs.activateNodeCount(true);
        plan = bfs.plan();
        System.out.println("BFS     : " + (plan != null ? plan.size() : "null") 
            + " actions, " + bfs.getExploredNodes() + " nœuds");
        
        // ============================================
        // Dijkstra
        // ============================================
        DijkstraPlanner dijkstra = new DijkstraPlanner(initialState, actions, goal);
        dijkstra.activateNodeCount(true);
        plan = dijkstra.plan();
        System.out.println("Dijkstra: " + (plan != null ? plan.size() : "null") 
            + " actions, " + dijkstra.getExploredNodes() + " nœuds");
        
        // ============================================
        // A* avec h = 0 (équivalent Dijkstra)
        // ============================================
        Heuristic h0 = new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                return 0;
            }
        };
        AStarPlanner astar0 = new AStarPlanner(initialState, actions, goal, h0);
        astar0.activateNodeCount(true);
        plan = astar0.plan();
        System.out.println("A* (h=0): " + (plan != null ? plan.size() : "null") 
            + " actions, " + astar0.getExploredNodes() + " nœuds");
        
        // ============================================
        // A* avec heuristique admissible
        // (nb de variables du but non satisfaites)
        // ============================================
        Heuristic hSimple = new Heuristic() {
            @Override
            public float estimate(Map<Variable, Object> state) {
                int count = 0;
                for (Variable v : goalMap.keySet()) {
                    if (!state.get(v).equals(goalMap.get(v))) {
                        count++;
                    }
                }
                return count;
            }
        };
        AStarPlanner astarH = new AStarPlanner(initialState, actions, goal, hSimple);
        astarH.activateNodeCount(true);
        plan = astarH.plan();
        System.out.println("A* (h≠0): " + (plan != null ? plan.size() : "null") 
            + " actions, " + astarH.getExploredNodes() + " nœuds");
        
    
        // je resume ici ce qui se passe dans mon planner pour deux cas si h= 0 et h /=0 
        System.out.println("\n= Résumé =");
        System.out.println("Le plan le plus court est celui de BFS (2 actions).");
        System.out.println("A* avec une heuristique non nulle explore souvent");
        System.out.println("moins de nœuds que Dijkstra (voir h≠0 vs h=0).");
    }
}