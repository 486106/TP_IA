package datamining;

import java.util.Comparator;
import java.util.Set;
import modelling.BooleanVariable;

/**
 * Classe abstraite pour les extracteurs d'itemsets.
 * Fournit la base de données et le calcul de fréquence.
 */
public abstract class AbstractItemsetMiner implements ItemsetMiner {

    protected BooleanDatabase database;

    /**
     * Comparateur d'items par nom.
     * Utilisé pour trier les SortedSet<BooleanVariable>.
     */
    public static final Comparator<BooleanVariable> COMPARATOR =
            (var1, var2) -> var1.getName().compareTo(var2.getName());

    /**
     * Construit un extracteur avec une base de données.
     *
     * @param database la base de données
     */
    public AbstractItemsetMiner(BooleanDatabase database) {
        this.database = database;
    }

    @Override
    public BooleanDatabase getDatabase() {
        return database;
    }

    /**
     * Calcule la fréquence d'un ensemble d'items dans la base.
     *
     * @param items l'ensemble d'items
     * @return la fréquence (entre 0.0 et 1.0)
     */
    public float frequency(Set<BooleanVariable> items) {
        int count = 0;
        for (Set<BooleanVariable> transaction : database.getTransactions()) {
            if (transaction.containsAll(items)) {
                count++;
            }
        }
        return (float) count / database.getTransactions().size();
    }
}