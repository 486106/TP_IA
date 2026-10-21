package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

/**
 * Solveur MAC qui utilise des heuristiques pour choisir la variable et l'ordre des valeurs.
 */
public class HeuristicMACSolver extends AbstractSolver {

    private ArcConsistency arcConsistency;
    private VariableHeuristic variableHeuristic;
    private ValueHeuristic valueHeuristic;

    /**
     * Construit le solveur.
     *
     * @param variables        les variables du problème
     * @param constraints      les contraintes
     * @param variableHeuristic l'heuristique de choix de variable
     * @param valueHeuristic    l'heuristique d'ordre des valeurs
     */
    public HeuristicMACSolver(Set<Variable> variables,
                              Set<Constraint> constraints,
                              VariableHeuristic variableHeuristic,
                              ValueHeuristic valueHeuristic) {
        super(variables, constraints);
        this.arcConsistency = new ArcConsistency(constraints);
        this.variableHeuristic = variableHeuristic;
        this.valueHeuristic = valueHeuristic;
    }

    @Override
    public Map<Variable, Object> solve() {
        Map<Variable, Object> Z = new HashMap<>();
        Set<Variable> unassigned = new HashSet<>(variables);

        // Copie des domaines
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) {
            domains.put(v, new HashSet<>(v.getDomain()));
        }

        return mac(Z, unassigned, domains);
    }

    /**
     * Recherche MAC avec heuristiques.
     *
     * @param Z         affectation partielle
     * @param unassigned variables non instanciées
     * @param domains   domaines courants
     * @return une solution ou null
     */
    private Map<Variable, Object> mac(Map<Variable, Object> Z,
                                       Set<Variable> unassigned,
                                       Map<Variable, Set<Object>> domains) {
        // Condition d'arrêt
        if (unassigned.isEmpty()) {
            return Z;
        }

        // Appliquer AC1
        if (!arcConsistency.ac1(domains)) {
            return null;
        }

        // Choisir la variable selon l'heuristique
        Variable x = variableHeuristic.best(unassigned, domains);

        // Ordonner les valeurs selon l'heuristique
        List<Object> values = valueHeuristic.ordering(x, domains.get(x));

        // Créer les variables non assignées sans x
        Set<Variable> newUnassigned = new HashSet<>(unassigned);
        newUnassigned.remove(x);

        // Essayer chaque valeur
        for (Object v : values) {
            Map<Variable, Object> N = new HashMap<>(Z);
            N.put(x, v);

            if (isConsistent(N)) {
                // Copier les domaines et restreindre celui de x à {v}
                Map<Variable, Set<Object>> newDomains = new HashMap<>();
                for (Variable var : domains.keySet()) {
                    newDomains.put(var, new HashSet<>(domains.get(var)));
                }
                newDomains.get(x).clear();
                newDomains.get(x).add(v);

                Map<Variable, Object> R = mac(N, newUnassigned, newDomains);
                if (R != null) {
                    return R;
                }
            }
        }

        return null;
    }
}