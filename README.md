# TP4 - Gestion de Stock avec Classes Abstraites et Interfaces en Java

## 🎯 Objectif
Implémenter un système de gestion de stock pour un magasin en utilisant les concepts de **classes abstraites** et **interfaces** en Java.

## 📋 Fonctionnalités
- Gestion de deux catégories d'articles : Électroménagers et Primeurs
- Vente par pièce ou par kilogramme
- Gestion des soldes pour certains produits
- Calcul du taux de rendement
- Simulation de ventes et gestion des stocks

## 🏗️ Architecture du Projet

### Structure des dossiers
TP4/
├
│ ├── interfaces/ # Définition des interfaces
│ ├── classes/ # Classes concrètes et abstraites
│ └── main/ # Point d'entrée de l'application
└── README.md # Ce fichier

## 📊 Roadmap d'Implémentation

### ✅ **Phase 1 : Structure de base**
- [x] **Étape 1** : Configuration du dépôt GitHub
- [x] **Étape 2** : Implémentation des interfaces de base
  - `VendableParPiece`
  - `VendableParKilogramme`
  - `SusceptibleEtreVenduEnSolde`

### ✅ **Phase 2 : Hiérarchie des classes**
- [x] **Étape 3** : Classe abstraite `Article`
  - Attributs communs à tous les articles
  - Méthodes de calcul et description
- [x] **Étape 4** : Classes concrètes
  - `Electromenager` (vente par pièce, soldes possibles)
  - `Primeur` (vente par kilogramme, pas de soldes)

### ✅ **Phase 3 : Logique métier**
- [x] **Étape 5** : Classe `Magasin`
  - Gestion des dépenses et revenus
  - Tableau d'articles
  - Calcul du rendement global

### ✅ **Phase 4 : Simulation**
- [x] **Étape 6** : Classe `Main`
  - Instanciation du magasin
  - Ajout d'articles
  - Remplissage des stocks
  - Simulation de ventes

### 🔄 **Phase 5 : Refactoring**
- [x] **Étape 7** : Interfaces supplémentaires
  - `Descriptible` (méthode `description()`)
  - `Rendable` (méthode `calctauxRend()`)
  - Application du principe de ségrégation des interfaces

## 🚀 Installation et Exécution

### Prérequis
- Java JDK 8 ou supérieur
- Git (pour cloner le dépôt)

### Compilation
```bash
# Se placer dans le dossier interpka/
cd interpka

# Compiler toutes les classes
javac interfaces/*.java classes/*.java main/*.java

# Exécuter le programme principal
java -cp ".;interfaces;classes;main" main.Main