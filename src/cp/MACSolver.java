package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

public class MACSolver extends AbstractSolver {

    private ArcConsistency arcConsistency;

    public MACSolver(Set<Variable> variables, Set<Constraint> constraints) {
        super(variables, constraints);
        this.arcConsistency = new ArcConsistency(constraints);
    }

    @Override
    public Map<Variable, Object> solve() {
        Map<Variable, Object> Z = new HashMap<>();
        LinkedList<Variable> V = new LinkedList<>(variables);
        
        // Créer une copie des domaines
        Map<Variable, Set<Object>> domains = new HashMap<>();
        for (Variable v : variables) {
            domains.put(v, new HashSet<>(v.getDomain()));
        }
        
        return mac(Z, V, domains);
    }

    /**
     * MAC = AC1 + Backtrack.
     * @param Z affectation partielle
     * @param V variables non instanciées
     * @param domains domaines courants (réduits par AC1)
     * @return une solution ou null
     */
    private Map<Variable, Object> mac(Map<Variable, Object> Z,
                                       LinkedList<Variable> V,
                                       Map<Variable, Set<Object>> domains) {
        // Condition d'arrêt
        if (V.isEmpty()) {
            return Z;
        }
        
        // Appliquer AC1
        if (!arcConsistency.ac1(domains)) {
            return null;  // Domaine vide → échec
        }
        
        // Choisir une variable
        Variable x1 = V.removeFirst();
        
        // Pour chaque valeur du domaine réduit
        for (Object v1 : domains.get(x1)) {
            Map<Variable, Object> N = new HashMap<>(Z);
            N.put(x1, v1);
            
            if (isConsistent(N)) {
                // Copier les domaines pour ne pas modifier l'état courant
                Map<Variable, Set<Object>> newDomains = new HashMap<>();
                for (Variable v : domains.keySet()) {
                    newDomains.put(v, new HashSet<>(domains.get(v)));
                }
                
                // Réduire le domaine de x1 à {v1}
                newDomains.get(x1).clear();
                newDomains.get(x1).add(v1);
                
                Map<Variable, Object> R = mac(N, V, newDomains);
                if (R != null) {
                    return R;
                }
            }
        }
        
        V.addLast(x1);
        return null;
    }
}