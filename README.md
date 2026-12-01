# HelpDesk (Java Swing)

Application de bureau de gestion de tickets de support informatique (help desk), développée en Java Swing avec une base MySQL. Trois profils se partagent l'application : **administrateur**, **employé** (qui crée des tickets) et **technicien** (qui prend en charge les tickets via des interventions).

![Java](https://img.shields.io/badge/Java-20-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-5382A1)
![FlatLaf](https://img.shields.io/badge/FlatLaf-3.2.5-2675BF)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-Ant-1B6AC6?logo=apachenetbeanside&logoColor=white)

## Fonctionnalités

### Connexion
- Écran de connexion unique : l'application détecte s'il s'agit d'un employé (table `employe`) ou d'un technicien (table `technicien`) et ouvre l'interface correspondante
- Accès administrateur via un compte défini en dur dans `Loginpage.java`

### Administrateur
- Tableau de bord : nombre total de techniciens, d'employés, de tickets et de tickets résolus
- Gestion des **techniciens** : ajout (avec contrôle d'unicité du nom d'utilisateur), modification, suppression (avec suppression de leurs interventions)
- Gestion des **employés** : ajout, modification, suppression
- Gestion des **tickets** : liste et création (catégorie, statut, priorité)

### Employé
- Création de tickets : description, catégorie de problème, priorité (Basse / Moyenne / Haute)
- Historique de ses tickets
- Statistiques personnelles : tickets créés, en cours, résolus
- Fiche profil (nom, département, service, bureau, téléphone, étage)

### Technicien
- Liste des tickets qui n'ont encore aucune intervention
- Prise en charge d'un ticket (création d'une intervention avec date de début)
- Clôture d'une intervention avec commentaire et mise à jour du statut du ticket
- Historique de ses interventions et fiche profil

## Stack technique

- **Java 20** (source / target), interface **Swing** conçue avec l'éditeur de formulaires NetBeans (`.form`, AbsoluteLayout)
- **FlatLaf 3.2.5** (thème `FlatLightLaf`)
- **MySQL** via **MySQL Connector/J 8.2.0** (JDBC, requêtes préparées)
- Projet **NetBeans / Apache Ant** (`build.xml`, `nbproject/`)
- Bibliothèques également référencées dans le classpath : JCalendar 1.4, JDatePicker 2.0.3

## Architecture

```
helpdesk_java/
├── build.xml                 # build Ant (généré par NetBeans)
├── manifest.mf
├── nbproject/                # configuration du projet NetBeans
└── src/help_desk/
    ├── Help_desk.java        # point d'entrée + connexion JDBC MySQL
    ├── Loginpage.java        # écran de connexion
    ├── AdminForm.java        # interface administrateur
    ├── Employe.java          # interface employé
    ├── TechnicienForm.java   # interface technicien
    ├── EmployeInfo.java      # session de l'employé connecté
    ├── TechnicienInfo.java   # session du technicien connecté
    ├── *.form                # formulaires NetBeans GUI Builder
    ├── icons/                # icônes de l'interface
    └── *.png                 # images de l'interface
```

## Base de données

La connexion est définie dans `src/help_desk/Help_desk.java` :

```java
URL  = "jdbc:mysql://localhost:3306/helpdesk_db"
USER = "..."      // à adapter
PASSWORD = "..."  // à adapter
```

Aucun script SQL n'est fourni dans le dépôt. D'après les requêtes du code, la base `helpdesk_db` doit contenir les tables suivantes :

| Table | Colonnes utilisées |
|-------|--------------------|
| `employe` | `ID`, `Nom`, `Prenom`, `UserName`, `MotDePasse`, `Departement`, `N_Service`, `NumBureau`, `NumTel`, `Etage` |
| `technicien` | `ID`, `Nom`, `Prenom`, `UserName`, `MotDePasse`, `Departement`, `N_Service`, `NumBureau`, `NumTel`, `Specialite` |
| `categorieprobleme` | `CategorieID`, `Nom` |
| `ticket` | `TicketID`, `Description`, `CategorieID`, `EmployeID`, `DateOuverture`, `DateCloture`, `Statut`, `Priorite` |
| `intervention` | `InterventionID`, `TicketID`, `TechnicienID`, `DateDebut`, `DateFin`, `Commentaires` |

La table `categorieprobleme` doit être remplie au préalable : elle alimente la liste des catégories lors de la création d'un ticket.

## Prérequis

- JDK 20 ou plus récent
- MySQL (port 3306)
- Apache NetBeans (recommandé) ou Apache Ant
- Les JAR : `flatlaf-3.2.5.jar`, `mysql-connector-j-8.2.0.jar`, ainsi que la bibliothèque AbsoluteLayout de NetBeans

## Installation et lancement

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/SaadEssfali/helpdesk_java.git
   ```
2. Créer la base `helpdesk_db` et les tables décrites ci-dessus, puis insérer quelques catégories, employés et techniciens.
3. Adapter l'utilisateur et le mot de passe MySQL dans `Help_desk.java`.
4. Ouvrir le projet dans NetBeans. Les bibliothèques sont référencées par des chemins absolus Windows dans `nbproject/project.properties` : les corriger via **Propriétés du projet > Libraries** en pointant vers vos propres JAR.
5. Lancer l'application depuis NetBeans (classe principale `help_desk.Help_desk`), ou en ligne de commande :
   ```bash
   ant jar
   java -jar dist/help_desk.jar
   ```

## Pistes d'amélioration

- Corriger la clôture d'intervention dans `TechnicienForm.confirme()` (ordre des paramètres, virgule en trop dans la requête `UPDATE ticket`, comparaison de chaînes avec `==`)
- Harmoniser les libellés de statut (`Ouvert`, `En cours`, `Résolu`, `Ferme`...) entre les écrans et les requêtes
- Hacher les mots de passe et stocker le compte administrateur en base
- Externaliser la configuration de la base de données
- Migrer vers Maven ou Gradle pour gérer les dépendances
- Fournir un script SQL de création de la base

## Auteur

**Saad Essfali** - [github.com/SaadEssfali](https://github.com/SaadEssfali)
