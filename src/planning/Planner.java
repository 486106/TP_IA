package planning;

import java.util.*;
import modelling.Variable;

/**
 * Interface représentant un planificateur.
 * Un planificateur cherche une séquence d'actions menant
 * d'un état initial à un état satisfaisant un but.
 */
public interface Planner {

    /**
     * Calcule un plan pour résoudre le problème.
     *
     * @return la liste d'actions du plan, ou null si aucun plan n'existe
     */
    List<Action> plan();

    /**
     * @return l'état initial
     */
    Map<Variable, Object> getInitialState();

    /**
     * @return l'ensemble des actions
     */
    Set<Action> getActions();

    /**
     * @return le but à atteindre
     */
    Goal getGoal();
}