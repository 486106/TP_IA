package datamining;

import java.util.HashSet;
import java.util.Set;

import modelling.BooleanVariable;

/**
 * Classe abstraite pour les extracteurs de règles d'association.
 */
public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner {

    protected BooleanDatabase database;

    /**
     * Construit un extracteur avec une base de données.
     *
     * @param database la base de données
     */
    public AbstractAssociationRuleMiner(BooleanDatabase database) {
        this.database = database;
    }

    @Override
    public BooleanDatabase getDatabase() {
        return database;
    }


/**
 * ma fonction la  Retourne la fréquence d'un ensemble d'items à partir d'un ensemble d'itemsets.
 *
 * @param items    l'ensemble d'items
 * @param itemsets l'ensemble d'itemsets
 * @return la fréquence, ou null si l'itemset n'est pas trouvé
 * @throws IllegalArgumentException si l'itemset n'est pas trouvé
 */
public static float frequency(Set<BooleanVariable> items, Set<Itemset> itemsets) {
    for (Itemset is : itemsets) {
        if (is.getItems().equals(items)) {
            return is.getFrequency();
        }
    }
    throw new IllegalArgumentException("Itemset non trouvé : " + items);
}



/**
 * cette methode Calcule la confiance d'une règle X → Y.
 *
 * @param premise    la prémisse X
 * @param conclusion la conclusion Y
 * @param itemsets   l'ensemble d'itemsets fréquents
 * @return la confiance = F(X ∪ Y) / F(X)
 */
public static float confidence(Set<BooleanVariable> premise,
                               Set<BooleanVariable> conclusion,
                               Set<Itemset> itemsets) {
    // X ∪ Y
    Set<BooleanVariable> union = new HashSet<>(premise);
    union.addAll(conclusion);

    float freqUnion = frequency(union, itemsets);
    float freqPremise = frequency(premise, itemsets);

    return freqUnion / freqPremise;
}
}