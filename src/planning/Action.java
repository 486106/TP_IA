package planning;

import java.util.Map;
import modelling.Variable;

/**
 * Interface représentant une action de planification.
 */
public interface Action {

    /**
     * Vérifie si l'action est applicable dans un état.
     *
     * @param state l'état courant
     * @return true si l'action peut être exécutée
     */
    boolean isApplicable(Map<Variable, Object> state);

    /**
     * Applique l'action à un état et retourne le nouvel état.
     *
     * @param state l'état courant
     * @return le nouvel état après application
     */
    Map<Variable, Object> successor(Map<Variable, Object> state);

    /**
     * @return le coût de l'action
     */
    int getCost();
}