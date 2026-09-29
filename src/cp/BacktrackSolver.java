package cp;

import java.util.*;
import modelling.Variable;
import modelling.Constraint;

public class BacktrackSolver extends AbstractSolver {

    public BacktrackSolver(Set<Variable> variables, Set<Constraint> constraints) {
        super(variables, constraints);
    }

    @Override
    public Map<Variable, Object> solve() {
        // Z = affectation partielle vide
        Map<Variable, Object> Z = new HashMap<>();
        
        // V = LinkedList des variables non instanciées
        LinkedList<Variable> V = new LinkedList<>(variables);
        
        return backtrack(Z, V);
    }

    /**
     * Implémentation fidèle du pseudo-code BackTrack (page 67 du cours).
     * @param Z affectation partielle
     * @param V LinkedList des variables non instanciées
     * @return une solution complète, ou null s'il n'y en a pas
     */
    private Map<Variable, Object> backtrack(Map<Variable, Object> Z, LinkedList<Variable> V) {
        // Condition d'arrêt de la récursivité
        if (V.isEmpty()) {
            return Z;
        }
        
        // Choisir une variable non encore instanciée
        Variable x1 = V.removeFirst();
        
        // Choisir une valeur dans le domaine de x1
        for (Object v1 : x1.getDomain()) {
            // N ← Z ∪ {(x1, v1)} : copie de Z avec x1 ajouté
            Map<Variable, Object> N = new HashMap<>(Z);
            N.put(x1, v1);
            
            // Vérifier la cohérence locale
            if (isConsistent(N)) {
                // Appel récursif
                Map<Variable, Object> R = backtrack(N, V);
                if (R != null) {
                    return R;
                }
            }
        }
        
        // Mettre(V, x1) : remettre x1 dans V
        V.addLast(x1);
        
        // Retourner Null
        return null;
    }
}