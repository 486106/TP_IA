package modelling;

import java.util.HashSet;
import java.util.Set;

/**
 * Variable booléenne dont le domaine est fixé à {true, false}.
 */
public class BooleanVariable extends Variable {

    /**
     * Construit une variable booléenne avec le nom donné.
     *
     * @param name le nom de la variable
     */
    public BooleanVariable(String name) {
        super(name, createDomain());
    }

    /**
     * Crée le domaine {true, false}.
     *
     * @return le domaine booléen
     */
    private static Set<Object> createDomain() {
        Set<Object> domain = new HashSet<>();
        domain.add(true);
        domain.add(false);
        return domain;
    }
}