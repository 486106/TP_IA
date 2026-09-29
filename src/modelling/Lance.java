package modelling;

import java.util.*;

public class Lance {

    public static void main(String[] args) {
        System.out.println("voici les exemples");

        // pour
        // Variables
        // 

        Set<Object> domainX = new HashSet<>();
        domainX.add(1);
        domainX.add(2);
        domainX.add(3);

        Set<Object> domainY = new HashSet<>();
        domainY.add(1);
        domainY.add(2);
        domainY.add(3);

        Variable x = new Variable("x", domainX);
        Variable y = new Variable("y", domainY);

        BooleanVariable b = new BooleanVariable("b");

        // pour l
        // DifferenceConstraint
        // x != y
        // 

        DifferenceConstraint difference = new DifferenceConstraint(x, y);

        Map<Variable, Object> assignment1 = new HashMap<>();
        assignment1.put(x, 1);
        assignment1.put(y, 2);

        Map<Variable, Object> assignment2 = new HashMap<>();
        assignment2.put(x, 1);
        assignment2.put(y, 1);

        System.out.println("DifferenceConstraint :");
        System.out.println(difference.isSatisfiedBy(assignment1));
        System.out.println(difference.isSatisfiedBy(assignment2));

        // pou
        // UnaryConstraint
        // x ∈ {1, 2}
        // 

        Set<Object> allowedValues = new HashSet<>();
        allowedValues.add(1);
        allowedValues.add(2);

        UnaryConstraint unary = new UnaryConstraint(x, allowedValues);

        Map<Variable, Object> assignment3 = new HashMap<>();
        assignment3.put(x, 1);

        Map<Variable, Object> assignment4 = new HashMap<>();
        assignment4.put(x, 3);

        System.out.println("\nUnaryConstraint :");
        System.out.println(unary.isSatisfiedBy(assignment3));
        System.out.println(unary.isSatisfiedBy(assignment4));

        // pour
        // Implication
        // (x ∈ {1,2}) -> (b ∈ {true})
        // =

        Set<Object> s1 = new HashSet<>();
        s1.add(1);
        s1.add(2);

        Set<Object> s2 = new HashSet<>();
        s2.add(true);

        Implication implication = new Implication(x, s1, b, s2);

        Map<Variable, Object> assignment5 = new HashMap<>();
        assignment5.put(x, 1);
        assignment5.put(b, true);

        Map<Variable, Object> assignment6 = new HashMap<>();
        assignment6.put(x, 1);
        assignment6.put(b, false);

        Map<Variable, Object> assignment7 = new HashMap<>();
        assignment7.put(x, 3);
        assignment7.put(b, false);

        System.out.println("\nImplication :");
        System.out.println(implication.isSatisfiedBy(assignment5));
        System.out.println(implication.isSatisfiedBy(assignment6));
        System.out.println(implication.isSatisfiedBy(assignment7));
    }
}