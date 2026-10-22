package datamining;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import modelling.BooleanVariable;

/**
 * Extracteur d'itemsets fréquents utilisant l'algorithme Apriori.
 */
public class Apriori extends AbstractItemsetMiner {

    /**
     * Construit un extracteur Apriori.
     *
     * @param database la base de données
     */
    public Apriori(BooleanDatabase database) {
        super(database);
    }

    /**
     * Calcule les itemsets singletons fréquents.
     *
     * @param minFrequency la fréquence minimale
     * @return l'ensemble des itemsets de taille 1 ayant une fréquence ≥ minFrequency
     */
    public Set<Itemset> frequentSingletons(float minFrequency) {
        Set<Itemset> result = new HashSet<>();
        for (BooleanVariable item : database.getItems()) {
            Set<BooleanVariable> items = new HashSet<>();
            items.add(item);
            float freq = frequency(items);
            if (freq >= minFrequency) {
                result.add(new Itemset(items, freq));
            }
        }
        return result;
    }

    /**
     * Combine deux itemsets triés de taille k en un itemset de taille k+1.
     *
     * @param x premier itemset trié
     * @param y deuxième itemset trié
     * @return l'itemset combiné, ou null si les conditions ne sont pas remplies
     */
    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> x,
                                                      SortedSet<BooleanVariable> y) {
        // Condition 1 : même taille
        if (x.size() != y.size()) {
            return null;
        }

        int k = x.size();
        if (k == 0) {
            return null;
        }

        // Convertir en listes pour accéder par index
        List<BooleanVariable> listX = new ArrayList<>(x);
        List<BooleanVariable> listY = new ArrayList<>(y);

        // Condition 2 : mêmes k-1 premiers items
        for (int i = 0; i < k - 1; i++) {
            if (!listX.get(i).equals(listY.get(i))) {
                return null;
            }
        }

        // Condition 3 : k-ièmes items différents
        BooleanVariable lastX = listX.get(k - 1);
        BooleanVariable lastY = listY.get(k - 1);
        if (lastX.equals(lastY)) {
            return null;
        }

        // Combiner : union
        SortedSet<BooleanVariable> result = new TreeSet<>(COMPARATOR);
        result.addAll(x);
        result.addAll(y);

        return result;
    }

    /**
     * Vérifie que tous les sous-ensembles de taille k-1 sont fréquents.
     *
     * @param items     l'itemset de taille k
     * @param frequents la collection des itemsets fréquents de taille k-1
     * @return true si tous les sous-ensembles de taille k-1 sont dans frequents
     */
    public static boolean allSubsetsFrequent(Set<BooleanVariable> items,
                                              Collection<SortedSet<BooleanVariable>> frequents) {
        int k = items.size();
        if (k <= 1) {
            return true;
        }

        // Générer tous les sous-ensembles de taille k-1
        for (BooleanVariable excluded : items) {
            SortedSet<BooleanVariable> subset = new TreeSet<>(COMPARATOR);
            for (BooleanVariable item : items) {
                if (!item.equals(excluded)) {
                    subset.add(item);
                }
            }
            if (!frequents.contains(subset)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Set<Itemset> extract(float minFrequency) {
        Set<Itemset> result = new HashSet<>();

        // 1. Itemsets singletons fréquents
        Set<Itemset> singletons = frequentSingletons(minFrequency);
        result.addAll(singletons);

        if (singletons.isEmpty()) {
            return result;
        }

        // Préparer la liste des itemsets fréquents courants (triés)
        Set<SortedSet<BooleanVariable>> currentFrequent = new HashSet<>();
        for (Itemset is : singletons) {
            SortedSet<BooleanVariable> sorted = new TreeSet<>(COMPARATOR);
            sorted.addAll(is.getItems());
            currentFrequent.add(sorted);
        }

        // 2. Boucle tant qu'on trouve des itemsets fréquents
        int k = 2;
        while (!currentFrequent.isEmpty()) {
            // 2a. Générer les candidats de taille k
            Set<SortedSet<BooleanVariable>> candidates = new HashSet<>();
            List<SortedSet<BooleanVariable>> list = new ArrayList<>(currentFrequent);
            for (int i = 0; i < list.size(); i++) {
                for (int j = i + 1; j < list.size(); j++) {
                    SortedSet<BooleanVariable> combined = combine(list.get(i), list.get(j));
                    if (combined != null) {
                        candidates.add(combined);
                    }
                }
            }

            // 2b. Élaguer : garder les candidats dont tous les sous-ensembles de taille k-1 sont fréquents
            Set<SortedSet<BooleanVariable>> pruned = new HashSet<>();
            for (SortedSet<BooleanVariable> candidate : candidates) {
                if (allSubsetsFrequent(candidate, currentFrequent)) {
                    pruned.add(candidate);
                }
            }

            // 2c. Calculer la fréquence et garder les fréquents
            Set<SortedSet<BooleanVariable>> nextFrequent = new HashSet<>();
            for (SortedSet<BooleanVariable> candidate : pruned) {
                float freq = frequency(candidate);
                if (freq >= minFrequency) {
                    nextFrequent.add(candidate);
                    result.add(new Itemset(candidate, freq));
                }
            }

            // 2d. Passer à l'itération suivante
            currentFrequent = nextFrequent;
            k++;
        }

        return result;
    }
}