🗺️ Roadmap TP4 – Classes Abstraites & Interfaces en Java
✅ Étape 1 : Organisation du dépôt GitHub
Créer un dépôt nommé : TP4_Classes_Abstraites_Interfaces

Structure de dossiers proposée :
TP4/
├── src/
│   ├── interfaces/
│   ├── classes/
│   └── main/
└── README.md (énoncé, explications)

✅ Étape 2 : Implémentation des interfaces
Créer les 3 interfaces décrites :

VendableParPiece

VendableParKilogramme

SusceptibleEtreVenduEnSolde

Ajouter les méthodes demandées (vendre, lancerSolde, terminerSolde)

✅ Étape 3 : Classe abstraite Article
Créer la classe Article avec :

Attributs : idArticle, prixAchat, prixVente, designation, fournisseur

Méthodes : calctauxRend(), description(), constructeurs, getters/setters

Ne pas implémenter d’interface ici

✅ Étape 4 : Classes dérivées
a)
  Electromenager (hérite de Article)
Attribut supplémentaire : nbrePceStock

Implémente :

VendableParPiece

SusceptibleEtreVenduEnSolde

Redéfinit description()

Ajoute méthode remplirStock(int quantite)

b) 
Primeur (hérite de Article)
Attribut supplémentaire : qtcStock

Implémente :

VendableParKilogramme

Ne pas implémenter SusceptibleEtreVenduEnSolde

Redéfinit description()

Ajoute méthode remplirStock(double quantite)

✅ Étape 5 : Classe Magasin
Attributs : depenses, revenus, produits (tableau ou liste d’Article)

Méthodes :

calctauxRend()

description()

simulerVentes()

✅ Étape 6 : Main de test
Dans Main.java :

Instancier un Magasin

Ajouter plusieurs Electromenager et Primeur

Remplir les stocks

Simuler des ventes avec vendre()

Afficher les revenus, dépenses, taux de rendement

✅ Étape 7 : Refactoring avec interfaces supplémentaires
Créer Descriptible (avec méthode description())

Créer Rendable (avec méthode calctauxRend())

Faire implémenter ces interfaces par Article et Magasin

Mettre à jour le code en conséquence

