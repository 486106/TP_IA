package modelling;

import java.util.*;

/**
 * Représente une variable d'un problème de satisfaction de contraintes.
 * Une variable possède un nom unique et un domaine de valeurs possibles.
 */
public class Variable {
    private String name;
    private Set<Object> domain;

    /**
     * Construit une variable avec un nom et un domaine.
     *
     * @param name   le nom unique de la variable
     * @param domain l'ensemble des valeurs possibles
     */
    public Variable(String name, Set<Object> domain) {
        this.name = name;
        this.domain = new HashSet<>(domain);
    }

    /**
     * @return le nom de la variable
     */
    public String getName() {
        return name;
    }

    /**
     * @return le domaine de la variable
     */
    public Set<Object> getDomain() {
        return domain;
    }

    /**
     * Compare deux variables par leur nom.
     *
     * @param obj l'objet à comparer
     * @return true si les deux variables ont le même nom
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Variable)) {
            return false;
        }

        Variable other = (Variable) obj;
        return Objects.equals(this.name, other.name);
    }

    /**
     * @return le hash code basé sur le nom
     */
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}