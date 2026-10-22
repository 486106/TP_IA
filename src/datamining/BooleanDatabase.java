package datamining;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import modelling.BooleanVariable;

/**
 * Représente une base de données transactionnelle.
 * Une base contient un ensemble d'items et une liste de transactions.
 */
public class BooleanDatabase {

    private Set<BooleanVariable> items;
    private List<Set<BooleanVariable>> transactions;

    /**
     * Construit une base vide avec l'ensemble d'items donné.
     *
     * @param items l'ensemble des items de la base
     */
    public BooleanDatabase(Set<BooleanVariable> items) {
        this.items = new HashSet<>(items);
        this.transactions = new ArrayList<>();
    }

    /**
     * Ajoute une transaction à la base.
     *
     * @param transaction l'ensemble d'items de la transaction
     */
    public void add(Set<BooleanVariable> transaction) {
        transactions.add(new HashSet<>(transaction));
    }

    /**
     * @return l'ensemble des items
     */
    public Set<BooleanVariable> getItems() {
        return items;
    }

    /**
     * @return la liste des transactions
     */
    public List<Set<BooleanVariable>> getTransactions() {
        return transactions;
    }
}