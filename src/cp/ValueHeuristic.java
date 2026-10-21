package cp;

import java.util.List;
import java.util.Set;
import modelling.Variable;

/**
 * Interface représentant une heuristique de choix de valeur.
 * Détermine dans quel ordre essayer les valeurs d'une variable.
 */
public interface ValueHeuristic {

    /**
     * Retourne les valeurs du domaine ordonnées selon l'heuristique.
     *
     * @param variable la variable concernée
     * @param domain   son domaine
     * @return une liste ordonnée des valeurs (la meilleure en premier)
     */
    List<Object> ordering(Variable variable, Set<Object> domain);
}