# 🏢 Gestion Commerciale - Desktop Application

![Status](https://img.shields.io/badge/Status-Active-brightgreen) ![Java](https://img.shields.io/badge/Java-11%2B-orange) ![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-blue) ![Hibernate](https://img.shields.io/badge/Hibernate-6.2-brightgreen)

## 📋 Description du Projet

**Application de gestion commerciale complète** (clients, produits, commandes) développée en Java Swing avec le framework Hibernate pour une persistance des données robuste et fiable.

### 🎯 Objectif
Fournir une solution desktop professionnelle pour gérer efficacement les opérations commerciales avec une architecture en couches bien structurée et une interface utilisateur intuitive.

**Contexte académique :** Projet développé dans le cadre de la formation ILISI 2ème année, module JEE

### 🛠️ Technologies Utilisées

| Technologie | Version | Rôle |
|---|---|---|
| **Java** | 11+ | Langage principal |
| **Hibernate** | 6.2.22 | Framework ORM |
| **MySQL** | 8.0.33 | Base de données relationnelle |
| **Java Swing** | - | Interface graphique (GUI) |
| **Maven** | 3.6+ | Gestion des dépendances & build |

### 🏗️ Architecture en Couches

L'application suit une architecture MVC en couches pour une meilleure séparation des responsabilités :

```
┌─────────────────────────────────────────┐
│         VIEW (Java Swing)               │  ← Interface utilisateur
├─────────────────────────────────────────┤
│         CONTROLLER                       │  ← Logique applicative
├─────────────────────────────────────────┤
│         SERVICE                          │  ← Logique métier
├─────────────────────────────────────────┤
│         DAO + Hibernate                  │  ← Accès aux données
├─────────────────────────────────────────┤
│         DATABASE (MySQL)                 │  ← Persistence
└─────────────────────────────────────────┘
```

**Couches du projet :**
- **bo** → Business Objects (Entités JPA)
- **dao** → Data Access Objects (Accès à la base)
- **dto** → Data Transfer Objects (Transfert de données)
- **service** → Logique métier
- **controller** → Logique applicative
- **view** → Interface graphique (Swing)

---

## 🚀 Prérequis

Avant de démarrer, assurez-vous d'avoir installé :

1. **Java JDK 11+** (vérifiez avec `java -version`)
2. **MySQL Server 8.0+** (ou MariaDB)
3. **Maven 3.6+** (vérifiez avec `mvn -version`)

### Installation de MySQL (si non installé)
- **Windows :** Téléchargez depuis [mysql.com](https://www.mysql.com/downloads/)
- **Linux :** `sudo apt-get install mysql-server`
- **macOS :** `brew install mysql`

---

## 🔧 Configuration Initiale

### 1. Créer la Base de Données

Ouvrez un terminal MySQL et exécutez :

```sql
CREATE DATABASE IF NOT EXISTS mydb;
USE mydb;
```

### 2. Insérer les Données de Test (Optionnel)

Exécutez le script fourni (`script.sql`) :

```bash
mysql -u root -p mydb < script.sql
```

**Ou manuellement dans MySQL :**

```sql
INSERT INTO client(nom, capital, adresse) VALUES 
  ('Mickel Stairs', 10000, 'USA'),
  ('Jean Walless', 20000, 'UK'),
  ('Juliette Robine', 30000, 'France');

INSERT INTO produit(libelle, qtstock, prix) VALUES 
  ('TV Smart 15p', 15, 13000),
  ('Imprimante Laser', 17, 1750),
  ('PC portable', 25, 7500),
  ('Machine à laver', 27, 9500),
  ('Machine à coudre', 0, 4000);
```

### 3. Configurer la Connexion MySQL

Éditez le fichier `src/main/java/dao/hibernate.cfg.xml` :

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/mydb</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">1234</property>
```

**Modifiez selon vos paramètres :**
- `localhost` → Adresse du serveur MySQL (défaut)
- `3306` → Port MySQL (défaut)
- `mydb` → Nom de la base de données
- `root` → Votre utilisateur MySQL
- `1234` → Votre mot de passe MySQL

⚠️ **Important :** Assurez-vous que votre serveur MySQL est en cours d'exécution.

---

## 🏃 Démarrage de l'Application

### Option 1 : Via IDE (Eclipse, IntelliJ IDEA, VS Code)

1. Ouvrez le projet dans votre IDE
2. Right-click sur `Form_Main.java` → Run As → Java Application
3. L'application Swing s'ouvrira automatiquement

### Option 2 : Via Maven (Terminal)

```bash
# 1. Compiler le projet
mvn clean compile

# 2. Empaqueter l'application
mvn package

# 3. Exécuter l'application
mvn exec:java -Dexec.mainClass="view.Form_Main"
```

### Option 3 : Exécution directe avec Java

```bash
# Compiler
javac -cp "src/main/java" src/main/java/view/Form_Main.java

# Exécuter
java -cp "src/main/java:lib/*" view.Form_Main
```

---

## 📱 Fonctionnalités Principales

L'application offre une interface graphique intuitive avec les modules suivants :

### 1️⃣ **Gestion des Clients**
   - ✅ Ajouter un nouveau client avec ses informations
   - ✅ Consulter la liste complète des clients
   - ✅ Modifier les informations d'un client
   - ✅ Supprimer un client
   - ✅ Recherche et filtrage avancés

### 2️⃣ **Gestion des Produits**
   - ✅ Ajouter des produits au catalogue
   - ✅ Afficher le catalogue complet
   - ✅ Mettre à jour les quantités en stock
   - ✅ Gérer les prix des produits
   - ✅ Contrôle des stocks en temps réel

### 3️⃣ **Gestion des Commandes**
   - ✅ Créer des commandes clients
   - ✅ Consulter l'historique des commandes
   - ✅ Ajouter/modifier les articles d'une commande
   - ✅ Calculer automatiquement les totaux
   - ✅ Générer des rapports et factures

---

## 🗄️ Modèle de Données

### Schéma Entités-Associations

```
┌──────────┐
│  CLIENT  │
├──────────┤
│ id (PK)  │◄──────┐
│ nom      │       │ 1 à N
│ capital  │       │
│ adresse  │       │
└──────────┘       │
                  ┌───────────┐
                  │ COMMANDE  │
                  ├───────────┤
                  │ id (PK)   │
                  │ date      │
                  │client_id  │
                  └───────────┘
                        │ 1 à N
                        │
                  ┌──────────────────┐
                  │ LIGNE_COMMANDE   │
                  ├──────────────────┤
                  │ id (PK)          │
                  │ commande_id (FK) │
                  │ produit_id (FK)  │
                  │ quantite         │
                  │ prix_unitaire    │
                  └──────────────────┘
                        │
                        └────────┐
                                 │ N à 1
                        ┌──────────────┐
                        │  PRODUIT     │
                        ├──────────────┤
                        │ id (PK)      │
                        │ libelle      │
                        │ qtstock      │
                        │ prix         │
                        └──────────────┘
```

### Structure Détaillée des Tables

| Table | Colonnes | Type | Contrainte |
|-------|----------|------|-----------|
| **CLIENT** | id, nom, capital, adresse | INT, VARCHAR, DOUBLE, VARCHAR | PK: id |
| **PRODUIT** | id, libelle, qtstock, prix | INT, VARCHAR, INT, DOUBLE | PK: id |
| **COMMANDE** | id, date, client_id | INT, DATE, INT | PK: id, FK: client_id |
| **LIGNE_COMMANDE** | id, commande_id, produit_id, quantite, prix_unitaire | INT, INT, INT, INT, DOUBLE | PK: id, FK: commande_id, produit_id |

---

## 🐛 Dépannage

### Erreur : "There is not enough space on the disk"
→ Maven ne peut pas télécharger les dépendances (espace disque insuffisant)

**Solutions :**
1. **Libérer de l'espace disque**
   - Videz la Corbeille
   - Supprimez les fichiers temporaires : `C:\Users\Qusai\AppData\Local\Temp`
   - Supprimez le cache Maven : `rmdir /s %USERPROFILE%\.m2\repository`

2. **Réessayer la compilation**
   ```bash
   mvn clean compile
   ```

3. **Si le problème persiste**, lancez depuis l'IDE (Eclipse/IntelliJ) qui gère mieux le cache

### Erreur : "Connection refused"
→ Vérifiez que MySQL est démarré :
```bash
# Windows
net start MySQL80

# Linux
sudo service mysql start
```

### Erreur : "No suitable driver found"
→ Assurez-vous que `mysql-connector-java` est dans les dépendances Maven

### Erreur : "Access denied for user 'root'"
→ Vérifiez votre mot de passe dans `hibernate.cfg.xml`

### Les tables ne se créent pas automatiquement
→ Vérifiez que `hibernate.hbm2ddl.auto` est défini à `update` ou `create` dans `hibernate.cfg.xml`

---

## 📝 Notes Importantes

- ✅ Les tables sont créées **automatiquement** au premier démarrage (Hibernate)
- ✅ La propriété `hibernate.hbm2ddl.auto=update` met à jour le schéma si nécessaire
- ⚠️ Ne changez jamais le port MySQL (3306) sans modifier la configuration
- ⚠️ Sauvegardez vos données avant de modifier la base de données

---

## 📂 Structure du Projet

```
HibernateDesktopRepo/
│
├── 📄 pom.xml                          Configuration Maven & Dépendances
├── 📄 script.sql                       Données de test pour la base de données
├── 📄 README.md                        Documentation du projet (ce fichier)
│
└── 📁 src/main/java/
    ├── 📁 bo/                          🔷 Business Objects (Entités JPA)
    │   ├── Client.java
    │   ├── Commande.java
    │   ├── Ligne_Commande.java
    │   └── Produit.java
    │
    ├── 📁 dao/                         🔶 Data Access Objects (Couche persistance)
    │   ├── ClientDAO.java
    │   ├── CommandeDAO.java
    │   ├── ProduitDAO.java
    │   ├── HibernateUtil.java          ← Configuration Hibernate
    │   └── hibernate.cfg.xml           ← Fichier de configuration
    │
    ├── 📁 dto/                         🔵 Data Transfer Objects
    │   ├── ClientDTO.java
    │   ├── CommandeDTO.java
    │   ├── Ligne_CommandeDTO.java
    │   └── ProduitDTO.java
    │
    ├── 📁 service/                     🟢 Business Logic (Logique métier)
    │   ├── ClientService.java
    │   ├── ClientServiceInterface.java
    │   ├── CommandeService.java
    │   ├── Ligne_CommandeService.java
    │   ├── ProduitService.java
    │   └── ProduitServiceInterface.java
    │
    ├── 📁 controller/                  🟡 Application Controllers
    │   ├── ClientController.java
    │   ├── CommandeController.java
    │   ├── Ligne_commandeController.java
    │   └── ProduitController.java
    │
    ├── 📁 exception/                   ⚠️ Custom Exceptions
    │   └── ClientNotFoundException.java
    │
    └── 📁 view/                        🖥️ GUI - Java Swing (Interface)
        ├── Form_Main.java              ← Point d'entrée de l'application
        ├── Form_Client.java
        ├── Form_Commande.java
        └── Form_Ligne_Commande.java
```

---

## 👨‍💼 À Propos de l'Auteur

### **Abdellah Bouskri**
**Software Engineer** | Java Developer | JEE Specialist

> _Passionné par le développement de solutions software robustes et scalables, avec une expertise particulière en architectures JEE et applications desktop._

**Contact & Réseaux :**
- 📧 Email: [contact@example.com](mailto:contact@example.com)
- 💼 LinkedIn: [Abdellah Bouskri](https://linkedin.com)
- 🐙 GitHub: [@bouskri](https://github.com)

---

## 📜 Licence

Projet académique ILISI - Module JEE - 2024/2025

Ce projet est fourni à titre éducatif. Les droits d'auteur sont réservés à Abdellah Bouskri.

---

## 🔗 Ressources Utiles

- [Documentation Hibernate](https://hibernate.org/orm/documentation/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Java Swing Tutorial](https://docs.oracle.com/javase/tutorial/uiswing/)
