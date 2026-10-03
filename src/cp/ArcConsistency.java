package cp;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import modelling.Constraint;
import modelling.Variable;

/**
 * Classe qui implémente la cohérence d'arc (AC1) et la cohérence de nœud.
 * Ne traite que des contraintes unaires et binaires.
 */
public class ArcConsistency {

    private Set<Constraint> constraints;

    public ArcConsistency(Set<Constraint> constraints) {
        this.constraints = constraints;

        // Vérifier que toutes les contraintes sont unaires ou binaires
        for (Constraint c : constraints) {
            int size = c.getScope().size();
            if (size != 1 && size != 2) {
                throw new IllegalArgumentException(
                    "Contrainte non unaire ni binaire : scope de taille " + size
                );
            }
        }
    }

    /**
 * Applique la cohérence de nœud : supprime les valeurs qui violent
 * des contraintes unaires.
 * @param domains les domaines à filtrer (modifiés en place)
 * @return false si au moins un domaine est vide, true sinon
 */
public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domains) {
    // Pour chaque variable
    for (Variable v : domains.keySet()) {
        Set<Object> domain = domains.get(v);
        Set<Object> toRemove = new HashSet<>();  // valeurs à supprimer
        
        // Pour chaque valeur du domaine
        for (Object value : domain) {
            // Pour chaque contrainte unaire portant sur v
            for (Constraint c : constraints) {
                Set<Variable> scope = c.getScope();
                if (scope.size() == 1 && scope.contains(v)) {
                    // Tester la contrainte sur {(v, value)}
                    Map<Variable, Object> assignment = new HashMap<>();
                    assignment.put(v, value);
                    if (!c.isSatisfiedBy(assignment)) {
                        toRemove.add(value);
                        break;  // Pas besoin de tester les autres contraintes
                    }
                }
            }
        }
        
        // Supprimer les valeurs à la fin (pour éviter ConcurrentModificationException)
        domain.removeAll(toRemove);
    }
    
    // Vérifier qu'aucun domaine n'est vide
    for (Variable v : domains.keySet()) {
        if (domains.get(v).isEmpty()) {
            return false;
        }
    }
    return true;
}

/**
 * Réduit le domaine de v1 en supprimant les valeurs qui n'ont pas de support dans D2.
 * @param v1 première variable
 * @param d1 domaine de v1 (modifié en place)
 * @param v2 deuxième variable
 * @param d2 domaine de v2
 * @return true si au moins une valeur a été supprimée, false sinon
 */
public boolean revise(Variable v1, Set<Object> d1, Variable v2, Set<Object> d2) {
    boolean deleted = false;
    Set<Object> toRemove = new HashSet<>();  // valeurs à supprimer de d1
    
    // Pour chaque valeur v_i de D1
    for (Object vi : d1) {
        boolean viable = false;
        
        // Chercher un support dans D2
        for (Object vj : d2) {
            boolean allSatisfied = true;
            
            // Tester toutes les contraintes binaires entre v1 et v2
            for (Constraint c : constraints) {
                Set<Variable> scope = c.getScope();
                if (scope.size() == 2 && scope.contains(v1) && scope.contains(v2)) {
                    // Créer l'affectation {(v1, vi), (v2, vj)}
                    Map<Variable, Object> assignment = new HashMap<>();
                    assignment.put(v1, vi);
                    assignment.put(v2, vj);
                    
                    if (!c.isSatisfiedBy(assignment)) {
                        allSatisfied = false;
                        break;
                    }
                }
            }
            
            if (allSatisfied) {
                viable = true;
                break;  // On a trouvé un support, pas besoin de continuer
            }
        }
        
        if (!viable) {
            toRemove.add(vi);
        }
    }
    
    // Supprimer les valeurs non viables
    if (!toRemove.isEmpty()) {
        d1.removeAll(toRemove);
        deleted = true;
    }
    
    return deleted;
}

/**
 * Applique la cohérence d'arc (AC1) jusqu'à stabilité.
 * @param domains les domaines à filtrer (modifiés en place)
 * @return false si au moins un domaine est vide, true sinon
 */
public boolean ac1(Map<Variable, Set<Object>> domains) {
    // 1. Cohérence de nœud d'abord
    if (!enforceNodeConsistency(domains)) {
        return false;
    }
    
    // 2. Boucle jusqu'à stabilité
    boolean changed = true;
    while (changed) {
        changed = false;
        
        // Pour chaque couple ordonné (xi, xj)
        for (Variable xi : domains.keySet()) {
            for (Variable xj : domains.keySet()) {
                if (!xi.equals(xj)) {  // Ne pas comparer une variable à elle-même
                    if (revise(xi, domains.get(xi), xj, domains.get(xj))) {
                        changed = true;
                    }
                }
            }
        }
    }
    
    // 3. Vérifier qu'aucun domaine n'est vide
    for (Variable v : domains.keySet()) {
        if (domains.get(v).isEmpty()) {
            return false;
        }
    }
    return true;
}
}