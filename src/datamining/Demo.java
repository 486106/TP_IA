package datamining;

import java.util.*;
import modelling.BooleanVariable;


public class Demo {

    public static void main(String[] args) {
      
        // 1. je  Créer dabord ici maais items (A, B, C, D, E)

        BooleanVariable a = new BooleanVariable("A");
        BooleanVariable b = new BooleanVariable("B");
        BooleanVariable c = new BooleanVariable("C");
        BooleanVariable d = new BooleanVariable("D");
        BooleanVariable e = new BooleanVariable("E");

        Set<BooleanVariable> items = new HashSet<>();
        items.add(a);
        items.add(b);
        items.add(c);
        items.add(d);
        items.add(e);

   
        // 2. Créer la base de données que je fais utiliser ici

        BooleanDatabase db = new BooleanDatabase(items);

        //j'ai pris un exemple dans le cours  

        // TID 1 : A B C D E
        db.add(new HashSet<>(Arrays.asList(a, b, c, d, e)));
        // TID 2 : A C
        db.add(new HashSet<>(Arrays.asList(a, c)));
        // TID 3 : A B C D
        db.add(new HashSet<>(Arrays.asList(a, b, c, d)));
        // TID 4 : B C
        db.add(new HashSet<>(Arrays.asList(b, c)));
        // TID 5 : A B C
        db.add(new HashSet<>(Arrays.asList(a, b, c)));
        // TID 6 : E
        db.add(new HashSet<>(Arrays.asList(e))) ;

        System.out.println("=== Base de données ===");
        System.out.println("Items : " + items);
        System.out.println("Transactions : " + db.getTransactions().size());


        // 3. Extraire les itemsets fréquents (minFrequency = 2/6 ≈ 0.34)
    
        float minFrequency = 2f / 6f;
        System.out.println("\n=== Itemsets fréquents (minfr = " + minFrequency + ") ===");

        Apriori apriori = new Apriori(db);
        Set<Itemset> itemsets = apriori.extract(minFrequency);

        for (Itemset itemset : itemsets) {
            System.out.println(itemset.getItems() + " : fréquence = "
                    + itemset.getFrequency());
        }

    
        // 4. Extraire les règles d'association (minConfidence = 0.5)
    
        float minConfidence = 0.5f;
        System.out.println("\n=== Règles d'association (minfr = "
                + minFrequency + ", minconf = " + minConfidence + ") ===");

        BruteForceAssociationRuleMiner miner = new BruteForceAssociationRuleMiner(db);
        Set<AssociationRule> rules = miner.extract(minFrequency, minConfidence);

        for (AssociationRule rule : rules) {
            System.out.println(rule.getPremise() + " → " + rule.getConclusion()
                    + "  [fréq = " + rule.getFrequency()
                    + ", conf = " + rule.getConfidence() + "]");
        }
    }
}