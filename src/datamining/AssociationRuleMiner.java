package datamining;

import java.util.Set;

/**
 * Interface représentant un extracteur de règles d'association.
 */
public interface AssociationRuleMiner {

    /**
     * @return la base de données
     */
    BooleanDatabase getDatabase();

    /**
     * Extrait les règles d'association fréquentes et précises.
     *
     * @param minFrequency la fréquence minimale
     * @param minConfidence la confiance minimale
     * @return l'ensemble des règles satisfaisant les seuils
     */
    Set<AssociationRule> extract(float minFrequency, float minConfidence);
}