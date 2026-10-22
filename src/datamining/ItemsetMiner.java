package datamining;

import java.util.Set;

/**
 * Interface représentant un extracteur d'itemsets fréquents.
 */
public interface ItemsetMiner {

    /**
     * @return la base de données
     */
     BooleanDatabase getDatabase();

    /**
     * Extrait les itemsets fréquents.
     *
     * @param minFrequency la fréquence minimale (entre 0.0 et 1.0)
     * @return l'ensemble des itemsets ayant au moins cette fréquence
     */
    Set<Itemset> extract(float minFrequency);
}