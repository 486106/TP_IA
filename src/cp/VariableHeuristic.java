package cp;

import java.util.Map;
import java.util.Set;
import modelling.Variable;


/**
 * Interface représentant une heuristique de choix de variable.
 * Détermine quelle variable instancier en premier.
 */
public interface VariableHeuristic {

    /**
     * Retourne la meilleure variable à instancier selon l'heuristique.
     *
     * @param variables l'ensemble des variables candidates
     * @param domains   les domaines courants des variables
     * @return la variable choisie
     */
    Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domains);
}