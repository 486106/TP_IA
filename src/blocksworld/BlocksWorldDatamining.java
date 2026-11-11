package blocksworld;

import datamining.*;
import java.util.*;
import modelling.BooleanVariable;
import modelling.Variable;

/**
 * Exercice 12 : extraction de motifs et de règles à partir d'états du monde des blocs.
 * 
 * Paramètres de l'énoncé :
 * - 5 blocs, 5 piles
 * - 10 000 instances
 * - minfr = 2/3
 * - minconf = 95/100
 */
public class BlocksWorldDatamining {

    public static void main(String[] args) {
        // Paramètres de l'énoncé
        int nbBlocks = 5;
        int nbPiles = 5;
        int nbStates = 10000;
        float minFrequency = 2f / 3f;  // ≈ 0.667
        float minConfidence = 0.95f;

        BlocksWorldVariables bwVars = new BlocksWorldVariables(nbBlocks, nbPiles);
        BlocksWorldPropositional prop = new BlocksWorldPropositional(nbBlocks, nbPiles);

        System.out.println("=== Extraction de connaissances ===");
        System.out.println("Blocs : " + nbBlocks + ", Piles : " + nbPiles);
        System.out.println("Variables booléennes : " + prop.getVariables().size());
        System.out.println("Paramètres : minfr = " + minFrequency + ", minconf = " + minConfidence);

        // 1. Générer une base de données d'états aléatoires
        BooleanDatabase db = new BooleanDatabase(prop.getVariables());
        Random random = new Random(42);

        for (int i = 0; i < nbStates; i++) {
            Map<Variable, Object> state = generateRandomState(bwVars, random);
            Set<BooleanVariable> instance = prop.toInstance(state, bwVars);
            db.add(instance);
        }

        System.out.println("Transactions : " + db.getTransactions().size());

        // 2. Extraire les itemsets fréquents
        System.out.println("\n=== Itemsets fréquents (minfr = " + minFrequency + ") ===");
        Apriori apriori = new Apriori(db);
        Set<Itemset> itemsets = apriori.extract(minFrequency);

        List<Itemset> sortedItemsets = new ArrayList<>(itemsets);
        sortedItemsets.sort((i1, i2) -> Integer.compare(i1.getItems().size(), i2.getItems().size()));

        System.out.println("Nombre d'itemsets fréquents : " + itemsets.size());
        int count = 0;
        for (Itemset itemset : sortedItemsets) {
            System.out.println(itemset.getItems() + " : fréquence = " + itemset.getFrequency());
            if (++count >= 20) {
                System.out.println("... (" + (itemsets.size() - 20) + " autres)");
                break;
            }
        }

        // 3. Extraire les règles d'association
        System.out.println("\n=== Règles d'association (minfr = " + minFrequency + ", minconf = " + minConfidence + ") ===");
        BruteForceAssociationRuleMiner miner = new BruteForceAssociationRuleMiner(db);
        Set<AssociationRule> rules = miner.extract(minFrequency, minConfidence);

        List<AssociationRule> sortedRules = new ArrayList<>(rules);
        sortedRules.sort((r1, r2) -> r1.getPremise().toString().compareTo(r2.getPremise().toString()));

        System.out.println("Nombre de règles : " + rules.size());
        count = 0;
        for (AssociationRule rule : sortedRules) {
            System.out.println(rule.getPremise() + " → " + rule.getConclusion()
                    + "  [fréq = " + rule.getFrequency() + ", conf = " + rule.getConfidence() + "]");
            if (++count >= 20) {
                System.out.println("... (" + (rules.size() - 20) + " autres)");
                break;
            }
        }
    }

    private static Map<Variable, Object> generateRandomState(BlocksWorldVariables bwVars, Random random) {
        int nbBlocks = bwVars.getNbBlocks();
        int nbPiles = bwVars.getNbPiles();

        Map<Variable, Object> state = new HashMap<>();
        boolean[] used = new boolean[nbBlocks];

        for (int b = 0; b < nbBlocks; b++) {
            List<Object> options = new ArrayList<>();
            for (int b2 = 0; b2 < nbBlocks; b2++) {
                if (b2 != b && !used[b2]) options.add(b2);
            }
            for (int p = 1; p <= nbPiles; p++) options.add(-p);

            if (options.isEmpty()) {
                state.put(bwVars.getOn(b), -1);
            } else {
                Object choice = options.get(random.nextInt(options.size()));
                state.put(bwVars.getOn(b), choice);
                if (choice instanceof Integer && (Integer) choice >= 0) {
                    used[(Integer) choice] = true;
                }
            }
        }

        for (int b = 0; b < nbBlocks; b++) {
            state.put(bwVars.getFixed(b), used[b]);
        }

        for (int p = 1; p <= nbPiles; p++) {
            boolean usedPile = false;
            for (int b = 0; b < nbBlocks; b++) {
                if (Integer.valueOf(-p).equals(state.get(bwVars.getOn(b)))) {
                    usedPile = true;
                    break;
                }
            }
            state.put(bwVars.getFree(p), !usedPile);
        }

        return state;
    }
}