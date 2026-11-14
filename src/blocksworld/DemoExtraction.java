package blocksworld;

import java.util.*;
import datamining.*;
import modelling.*;
import bwgenerator.BWGenerator;

/**
 * Exercice 12 : extraction de motifs et règles à partir d'états du monde des blocs.
 * 
 * Paramètres de l'énoncé : 5 blocs, 5 piles, 10 000 instances,
 * minfr = 2/3, minconf = 95/100.
 * 
 * Utilise BWGenerator avec des contraintes modérées (0.7) pour forcer
 * certains motifs à être fréquents sans rendre tous les états identiques.
 */
public class DemoExtraction {

    public static void main(String[] args) {
        // Paramètres EXACTS de l'énoncé
        int nbBlocks = 5;
        int nbPiles = 5;
        int nbStates = 10000;
        float minFrequency = 2f / 3f;   // ≈ 0.667
        float minConfidence = 0.95f;

        BlocksWorldPropositional prop = new BlocksWorldPropositional(nbBlocks, nbPiles);

        System.out.println("=== Extraction de connaissances ===");
        System.out.println("Blocs : " + nbBlocks + ", Piles : " + nbPiles);
        System.out.println("Variables booléennes : " + prop.getVariables().size());
        System.out.println("Paramètres : minfr = " + minFrequency
                + ", minconf = " + minConfidence);

        // ============================================
        // 1. BWGenerator avec contraintes modérées
        // ============================================
        BWGenerator gen = new BWGenerator(nbBlocks, nbPiles);

        // Contraintes modérées (0.7-0.8) : forcent des motifs fréquents
        // sans rendre tous les états identiques
        gen.setOnBlock(0, 1, 0.75);      // on_0_1 fréquent
        gen.setOnTable(1, 0, 0.75);      // on-table_1_1 fréquent
        gen.setOnTable(2, 1, 0.75);      // on-table_2_2 fréquent
        gen.setOnBlock(3, 4, 0.75);      // on_3_4 fréquent
        gen.setOnTable(4, 2, 0.75);      // on-table_4_3 fréquent
        gen.setClear(0, 0.8);             // fixed_0 fréquent (bloc 0 clear)

        // ============================================
        // 2. Générer la base de données
        // ============================================
        BooleanDatabase db = new BooleanDatabase(prop.getVariables());
        Random random = new Random(42);

        for (int i = 0; i < nbStates; i++) {
            List<List<Integer>> state = gen.generate(random);
            db.add(prop.toInstance(state));
        }
        System.out.println("Transactions : " + db.getTransactions().size());

        // ============================================
        // 3. Itemsets fréquents (séparés, triés)
        // ============================================
        System.out.println("\n=== Itemsets fréquents ===");
        Apriori apriori = new Apriori(db);
        Set<Itemset> itemsets = apriori.extract(minFrequency);

        List<Itemset> sortedItemsets = new ArrayList<>(itemsets);
        sortedItemsets.sort(Comparator
                .comparingInt((Itemset i) -> i.getItems().size())
                .thenComparing(i -> i.getItems().toString()));

        System.out.println("Nombre d'itemsets : " + itemsets.size());
        for (Itemset itemset : sortedItemsets) {
            System.out.println("  " + itemset.getItems()
                    + " (freq = " + String.format("%.3f", itemset.getFrequency()) + ")");
        }

        // ============================================
        // 4. Règles d'association (séparées, triées)
        // ============================================
        System.out.println("\n=== Règles d'association ===");
        BruteForceAssociationRuleMiner miner = new BruteForceAssociationRuleMiner(db);
        Set<AssociationRule> rules = miner.extract(minFrequency, minConfidence);

        List<AssociationRule> sortedRules = new ArrayList<>(rules);
        sortedRules.sort(Comparator
                .comparingInt((AssociationRule r) -> r.getPremise().size())
                .thenComparing(r -> r.getPremise().toString())
                .thenComparing(r -> r.getConclusion().toString()));

        System.out.println("Nombre de règles : " + rules.size());
        for (AssociationRule rule : sortedRules) {
            System.out.println("  " + rule.getPremise() + " -> " + rule.getConclusion()
                    + " (freq = " + String.format("%.3f", rule.getFrequency())
                    + ", conf = " + String.format("%.3f", rule.getConfidence()) + ")");
        }
    }
}