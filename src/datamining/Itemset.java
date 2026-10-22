package datamining;

import java.util.HashSet;
import java.util.Set;
import modelling.BooleanVariable;

/**
 * Représente un itemset (motif) avec sa fréquence dans la base.
 */
public class Itemset {

    private Set<BooleanVariable> items;
    private float frequency;

    /**
     * Construit un itemset.
     *
     * @param items     l'ensemble des items
     * @param frequency la fréquence (entre 0.0 et 1.0)
     */
    public Itemset(Set<BooleanVariable> items, float frequency) {
        this.items = new HashSet<>(items);
        this.frequency = frequency;
    }

    /**
     * @return l'ensemble des items
     */
    public Set<BooleanVariable> getItems() {
        return items;
    }

    /**
     * @return la fréquence de l'itemset
     */
    public float getFrequency() {
        return frequency;
    }
}