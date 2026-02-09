-- ╔═══════════════════════════════════════════════════════════╗
-- ║         GESTION COMMERCIALE - DATABASE SCRIPT            ║
-- ║         Abdellah Bouskri - Software Engineer             ║
-- ║         ILISI JEE Module - Hibernate 6.2.22             ║
-- ╚═══════════════════════════════════════════════════════════╝

-- ============================================
-- 1️⃣ CRÉATION DE LA BASE DE DONNÉES
-- ============================================
CREATE DATABASE IF NOT EXISTS mydb;
USE mydb;

-- ============================================
-- 2️⃣ TABLE CLIENT (Clients commerciaux)
-- ============================================
CREATE TABLE IF NOT EXISTS client (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL COMMENT 'Nom du client',
    capital DOUBLE NOT NULL COMMENT 'Capital du client',
    adresse VARCHAR(255) COMMENT 'Adresse complète du client',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 3️⃣ TABLE PRODUIT (Produits en stock)
-- ============================================
CREATE TABLE IF NOT EXISTS produit (
    id INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(150) NOT NULL COMMENT 'Désignation du produit',
    prix FLOAT NOT NULL COMMENT 'Prix unitaire du produit',
    qtstock INT NOT NULL DEFAULT 0 COMMENT 'Quantité en stock',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_libelle (libelle)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 4️⃣ TABLE COMMANDE (Commandes clients)
-- ============================================
CREATE TABLE IF NOT EXISTS commande (
    idcmd INT PRIMARY KEY AUTO_INCREMENT,
    datecmd DATE NOT NULL COMMENT 'Date de la commande',
    id INT NOT NULL COMMENT 'Clé étrangère vers client',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id) REFERENCES client(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    INDEX idx_client (id),
    INDEX idx_date (datecmd)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 5️⃣ TABLE LIGNE_COMMANDE (Articles de commande)
-- ============================================
CREATE TABLE IF NOT EXISTS ligne_commande (
    id INT PRIMARY KEY AUTO_INCREMENT,
    idcmd INT NOT NULL COMMENT 'Clé étrangère vers commande',
    idprod INT NOT NULL COMMENT 'Clé étrangère vers produit',
    quantite INT NOT NULL DEFAULT 1 COMMENT 'Quantité commandée',
    prix_unitaire FLOAT NOT NULL COMMENT 'Prix au moment de la commande',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (idcmd) REFERENCES commande(idcmd) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (idprod) REFERENCES produit(id) ON DELETE RESTRICT ON UPDATE CASCADE,
    INDEX idx_commande (idcmd),
    INDEX idx_produit (idprod),
    UNIQUE KEY unique_ligne (idcmd, idprod)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 6️⃣ INSERTION DE DONNÉES DE TEST - CLIENTS
-- ============================================
INSERT INTO client (nom, capital, adresse) VALUES
('🏢 Mickel Stairs', 10000, 'New York, USA'),
('🏢 Jean Walless', 20000, 'Londres, UK'),
('🏢 Juliette Robine', 30000, 'Paris, France'),
('🏢 Entreprise ABC', 15000, 'Casablanca, Maroc'),
('🏢 Société XYZ', 25000, 'Fez, Maroc');

-- ============================================
-- 7️⃣ INSERTION DE DONNÉES DE TEST - PRODUITS
-- ============================================
INSERT INTO produit (libelle, prix, qtstock) VALUES
('📺 TV Smart 15p - FHD', 13000, 15),
('🖨️ Imprimante Laser HP', 1750, 17),
('💻 PC portable Dell XPS', 7500, 25),
('🧺 Machine à laver Samsung', 9500, 27),
('🧵 Machine à coudre Singer', 4000, 0),
('⌚ Montre Intelligente', 2500, 45),
('📱 Téléphone iPhone 15', 8500, 12),
('🎧 Casque Audio Sony', 1200, 30);

-- ============================================
-- 8️⃣ INSERTION DE DONNÉES DE TEST - COMMANDES
-- ============================================
INSERT INTO commande (datecmd, id) VALUES
('2025-01-15', 1),
('2025-02-01', 2),
('2025-02-05', 3),
('2025-02-08', 1),
('2025-02-09', 4);

-- ============================================
-- 9️⃣ INSERTION DE DONNÉES DE TEST - LIGNES DE COMMANDE
-- ============================================
INSERT INTO ligne_commande (idcmd, idprod, quantite, prix_unitaire) VALUES
(1, 1, 2, 13000),    -- Commande 1: 2x TV Smart
(1, 2, 1, 1750),     -- Commande 1: 1x Imprimante Laser
(2, 3, 1, 7500),     -- Commande 2: 1x PC portable
(3, 4, 1, 9500),     -- Commande 3: 1x Machine à laver
(3, 8, 2, 1200),     -- Commande 3: 2x Casque Audio
(4, 1, 1, 13000),    -- Commande 4: 1x TV Smart
(5, 6, 3, 2500);     -- Commande 5: 3x Montre Intelligente

-- ============================================
-- 🔟 VÉRIFICATION - AFFICHER LES DONNÉES
-- ============================================
-- Clients
SELECT '📊 === CLIENTS ===' AS info;
SELECT * FROM client;

-- Produits
SELECT '📊 === PRODUITS ===' AS info;
SELECT * FROM produit;

-- Commandes
SELECT '📊 === COMMANDES ===' AS info;
SELECT * FROM commande;

-- Lignes de commande
SELECT '📊 === LIGNES DE COMMANDE ===' AS info;
SELECT * FROM ligne_commande;

-- ============================================
-- 1️⃣1️⃣ REQUÊTES DE TEST
-- ============================================

-- Afficher toutes les commandes avec le client
SELECT 
    c.idcmd,
    c.datecmd,
    cl.nom as client_nom,
    cl.capital,
    COUNT(lc.id) as nombre_articles,
    SUM(lc.quantite * lc.prix_unitaire) as total
FROM commande c
JOIN client cl ON c.id = cl.id
LEFT JOIN ligne_commande lc ON c.idcmd = lc.idcmd
GROUP BY c.idcmd, c.datecmd, cl.nom, cl.capital;

-- Afficher les produits en stock
SELECT id, libelle, prix, qtstock FROM produit WHERE qtstock > 0;

-- Afficher les produits en rupture de stock
SELECT id, libelle, prix, qtstock FROM produit WHERE qtstock = 0;