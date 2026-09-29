package planning;

import java.util.*;
import modelling.Variable;


public interface Planner {

    
    List<Action> plan();

   
    Map<Variable, Object> getInitialState();

    
    Set<Action> getActions();

    
    Goal getGoal();
}