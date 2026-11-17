#TP Aide à la Décision et Intelligence Artificielle

**Bah Mamadou Saliou — TP 2B**
Liens git du projet pour la partie 2  : Clone : git clone https://redmine-etu.unicaen.fr/git/tp_ia



---Pour la compiler et l'exection des classes on se place sur le dossier src on execute ces commandes suivantes 

--Fil rouge:
--pour compiler tout les fichiers du package blockword

javac -d ../build -cp .:../lib/tests.jar:../lib/blocksworld.jar:../lib/bwgenerator.jar blocksworld/*.java

--pour compiler tout les fichier de tout les tp aussi

javac -d ../build -cp .:../lib/tests.jar:../lib/blocksworld.jar:../lib/bwgenerator.jar modelling/*.java planning/*.java cp/*.java datamining/*.java blocksworld/*.java

Test des configurations (valides/invalides)
java -cp "../build:../lib/tests.jar" blocksworld.DemoConfigurations

Planification (DFS, BFS, Dijkstra, A*)

java -cp "../build:../lib/tests.jar" blocksworld.DemoPlanification

-----Résolution DemoCSP (Backtrack, MAC, HeuristicMAC)
java -cp "../build:../lib/tests.jar" blocksworld.DemoCSP

---DemoExtraction de motifs et règles
java -cp "../build:../lib/tests.jar:../lib/bwgenerator.jar" blocksworld.DemoExtraction


----Démo graphique animée (utilise blocksworld.jar)
java -cp "../build:../lib/tests.jar:../lib/blocksworld.jar" blocksworld.DemoGraphique



--------ici les codes compilation des tp son ici pour tout bésoin
TP01
 ----Pour compiler tous les fichier .java dans mon modelling
src$ javac -d ../build -cp .:../lib/tests.jar modelling/*.java
----Pour compiler ma demo
src$ javac -d ../build -cp .:../lib/tests.jar modelling/Lance.java
----Pour lancer ma demo
src$ java -cp "../build/:../lib/tests.jar"  modelling.Lance
---Pour lancer les tests
src$ java -cp "../build/:../lib/tests.jar"  modelling.Test

TP02
  ----Pour compiler tous les fichier .java dans mon planning
src$ javac -d ../build -cp .:../lib/tests.jar planning/*.java   
  --Pour compiler ma demo
src$ javac -d ../build -cp .:../lib/tests.jar planning/TestPlanner.java 
  ---Pour lancer  ma demo
src$ java -cp "../build/:../lib/tests.jar"  planning.TestPlanner
  -- Pour lancer mes tests
src$ java -cp "../build/:../lib/tests.jar"  planning.Test2

--TP03
 ----Pour compiler tous les fichier .java dans mon cp
src$ javac -d ../build -cp .:../lib/tests.jar cp/*.java
----Pour compiler ma demo
src$ javac -d ../build -cp .:../lib/tests.jar cp/Demo.java
----Pour lancer ma demo
src$ java -cp "../build/:../lib/tests.jar"  cp.Demo
---Pour lancer les tests
src$ java -cp "../build/:../lib/tests.jar"  cp.Test3

--TP04
  ----Pour compiler tous les fichier .java dans mon datamining
src$ javac -d ../build -cp .:../lib/tests.jar datamining/*.java   
  --Pour compiler ma demo
src$ javac -d ../build -cp .:../lib/tests.jar datamining/Demo.java 
  ---Pour lancer  ma demo
src$ java -cp "../build/:../lib/tests.jar"  datamining.Demo
  -- Pour lancer mes tests
src$ java -cp "../build/:../lib/tests.jar"  datamining.Test4



-----------------plan du projet
1 Modélisation attribut-valeur ('modelling')
2 Planification automatique  (planning)
3 Programmation par contraintes** (cp)
4 Extraction de connaissances** (datamining)
5 Fil rouge : Le monde des blocs** (blocksworld)
Sturcture de mon projet
/
├── build/                      # Classes compilées (.class)
├── lib/
│   ├── tests.jar               # Tests fournis par le prof
│   ├── blocksworld.jar         # Bibliothèque graphique BlocksWorld
│   └── bwgenerator.jar         # Générateur d'états BlocksWorld
├── src/
│   ├── modelling/              # TP1
│   ├── planning/               # TP2
│   ├── cp/                     # TP3
│   ├── datamining/             # TP4
│   └── blocksworld/            # Fil rouge
└── README.md