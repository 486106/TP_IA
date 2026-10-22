package datamining;

import java.util.*;
import modelling.BooleanVariable;

/**
 * Extracteur de règles d'association par force brute.
 * Pour chaque itemset fréquent X, génère toutes les règles X\Y → Y
 * et ne conserve que celles dont la confiance est suffisante.
 */
public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner {

    /**
     * Construit un extracteur par force brute.
     *
     * @param database la base de données
     */
    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
    }

    /**
     * Génère tous les sous-ensembles propres non vides d'un ensemble.
     * (Ex : {A,B,C} → {A},{B},{C},{A,B},{A,C},{B,C})
     *
     * @param items l'ensemble d'items
     * @return l'ensemble des sous-ensembles (sauf ∅ et l'ensemble lui-même)
     */
    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> items) {
        Set<Set<BooleanVariable>> result = new HashSet<>();
        int n = items.size();
        if (n <= 1) {
            return result;
        }

        // Parcourir tous les masques de 1 à 2^n - 2
        for (int mask = 1; mask < (1 << n) - 1; mask++) {
            Set<BooleanVariable> subset = new HashSet<>();
            int i = 0;
            for (BooleanVariable item : items) {
                if ((mask & (1 << i)) != 0) {
                    subset.add(item);
                }
                i++;
            }
            result.add(subset);
        }
        return result;
    }

    /**
     * Extrait les règles d'association fréquentes et précises.
     * Pour chaque itemset fréquent X :
     *   - génère toutes les prémisses candidates (sous-ensembles propres)
     *   - calcule la confiance de la règle
     *   - garde celles dont la confiance ≥ minConfidence
     *
     * @param minFrequency  la fréquence minimale
     * @param minConfidence la confiance minimale
     * @return l'ensemble des règles satisfaisant les seuils
     */
    @Override
    public Set<AssociationRule> extract(float minFrequency, float minConfidence) {
        Set<AssociationRule> rules = new HashSet<>();

        // 1. Extraire les itemsets fréquents avec Apriori
        Apriori apriori = new Apriori(database);
        Set<Itemset> frequentItemsets = apriori.extract(minFrequency);

        // 2. Pour chaque itemset fréquent X
        for (Itemset itemset : frequentItemsets) {
            Set<BooleanVariable> items = itemset.getItems();

            // 2a. Générer toutes les prémisses candidates (sous-ensembles propres)
            Set<Set<BooleanVariable>> premises = allCandidatePremises(items);

            // 2b. Pour chaque prémisse, calculer la conclusion = X \ prémisse
            for (Set<BooleanVariable> premise : premises) {
                Set<BooleanVariable> conclusion = new HashSet<>(items);
                conclusion.removeAll(premise);

                // 2c. Calculer la confiance
                float conf = confidence(premise, conclusion, frequentItemsets);

                // 2d. Ajouter la règle si confiance suffisante
                if (conf >= minConfidence) {
                    rules.add(new AssociationRule(premise, conclusion,
                            itemset.getFrequency(), conf));
                }
            }
        }

        return rules;
    }
}