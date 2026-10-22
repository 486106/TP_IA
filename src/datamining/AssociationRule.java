package datamining;

import java.util.HashSet;
import java.util.Set;
import modelling.BooleanVariable;

/**
 * Représente une règle d'association X → Y avec sa fréquence et sa confiance.
 */
public class AssociationRule {

    private Set<BooleanVariable> premise;
    private Set<BooleanVariable> conclusion;
    private float frequency;
    private float confidence;

    /**
     * Construit une règle d'association.
     *
     * @param premise    la prémisse (X)
     * @param conclusion la conclusion (Y)
     * @param frequency  la fréquence de X ∪ Y
     * @param confidence la confiance de X → Y
     */
    public AssociationRule(Set<BooleanVariable> premise,
                           Set<BooleanVariable> conclusion,
                           float frequency,
                           float confidence) {
        this.premise = new HashSet<>(premise);
        this.conclusion = new HashSet<>(conclusion);
        this.frequency = frequency;
        this.confidence = confidence;
    }

    /**
     * @return la prémisse
     */
    public Set<BooleanVariable> getPremise() {
        return premise;
    }

    /**
     * @return la conclusion
     */
    public Set<BooleanVariable> getConclusion() {
        return conclusion;
    }

    /**
     * @return la fréquence
     */
    public float getFrequency() {
        return frequency;
    }

    /**
     * @return la confiance
     */
    public float getConfidence() {
        return confidence;
    }
}