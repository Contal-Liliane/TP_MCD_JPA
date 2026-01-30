-- =========================================================
-- Données de base pour le projet Pharmacie
-- Le fichier est chargé automatiquement au démarrage
-- =========================================================

-- =========================================================
-- CATEGORIES DE MEDICAMENTS
-- =========================================================
INSERT INTO CATEGORIE (CODE, LIBELLE, DESCRIPTION) VALUES
(DEFAULT, 'Antalgiques et Antipyrétiques', 'Médicaments contre la douleur et la fièvre'), -- 1
(DEFAULT, 'Anti-inflammatoires', 'Médicaments réduisant l''inflammation'),              -- 2
(DEFAULT, 'Antibiotiques', 'Médicaments pour traiter les infections bactériennes'),    -- 3
(DEFAULT, 'Antihypertenseurs', 'Médicaments pour traiter l''hypertension artérielle'),
(DEFAULT, 'Antidiabétiques', 'Médicaments pour traiter le diabète'),
(DEFAULT, 'Antihistaminiques', 'Médicaments pour traiter les allergies'),
(DEFAULT, 'Vitamines et Compléments', 'Suppléments nutritionnels'),
(DEFAULT, 'Médicaments Cardiovasculaires', 'Médicaments pour le cœur et la circulation'),
(DEFAULT, 'Médicaments Gastro-intestinaux', 'Médicaments pour les troubles digestifs'),
(DEFAULT, 'Médicaments Respiratoires', 'Médicaments pour les troubles respiratoires');

-- =========================================================
-- MEDICAMENTS
-- =========================================================

-- Catégorie 1 : Antalgiques et Antipyrétiques
INSERT INTO MEDICAMENT
(NOM, CATEGORIE_CODE, QUANTITE_PAR_UNITE, PRIX_UNITAIRE,
 UNITES_EN_STOCK, UNITES_COMMANDEES, NIVEAU_DE_REAPPRO,
 INDISPONIBLE, IMAGEURL)
VALUES
('Morphine 10mg', 1, 'Boîte de 14 comprimés', 25.80, 80, 0, 15, false,
 'https://images.unsplash.com/photo-1550572017-edd951aa8f72?w=400'),
('Doliprane Effervescent 1g', 1, 'Boîte de 8 comprimés', 3.50, 280, 0, 30, false,
 'https://images.unsplash.com/photo-1587854692152-cbe660dbde88?w=400'),
('Efferalgan Vitamine C', 1, 'Boîte de 16 comprimés', 4.20, 220, 0, 25, false,
 'https://images.unsplash.com/photo-1576091160550-2173dba999ef?w=400');

-- Catégorie 2 : Anti-inflammatoires
INSERT INTO MEDICAMENT
(NOM, CATEGORIE_CODE, QUANTITE_PAR_UNITE, PRIX_UNITAIRE,
 UNITES_EN_STOCK, UNITES_COMMANDEES, NIVEAU_DE_REAPPRO,
 INDISPONIBLE, IMAGEURL)
VALUES
('Étodolac 400mg', 2, 'Boîte de 14 comprimés', 12.50, 110, 0, 15, false,
 'https://images.unsplash.com/photo-1471864190281-a93a3070b6de?w=400'),
('Flurbiprofène 100mg', 2, 'Boîte de 30 comprimés', 10.80, 130, 0, 16, false,
 'https://images.unsplash.com/photo-1550572017-edd951aa8f72?w=400');

-- Catégorie 3 : Antibiotiques (indisponibles)
INSERT INTO MEDICAMENT
(NOM, CATEGORIE_CODE, QUANTITE_PAR_UNITE, PRIX_UNITAIRE,
 UNITES_EN_STOCK, UNITES_COMMANDEES, NIVEAU_DE_REAPPRO,
 INDISPONIBLE, IMAGEURL)
VALUES
('Lévofloxacine 500mg', 3, 'Boîte de 7 comprimés', 15.80, 160, 0, 18, true,
 'https://images.unsplash.com/photo-1628771065518-0d82f1938462?w=400'),
('Clindamycine 300mg', 3, 'Boîte de 16 gélules', 13.20, 140, 0, 16, true,
 'https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?w=400');

-- =========================================================
-- REGIONS
-- =========================================================
INSERT INTO REGION (ID, NOM) VALUES
(DEFAULT, 'Nord'),
(DEFAULT, 'Sud'),
(DEFAULT, 'Est'),
(DEFAULT, 'Ouest');

-- =========================================================
-- ADRESSES POSTALES
-- =========================================================
INSERT INTO ADRESSE_POSTALE (ID, RUE, CODE_POSTAL, VILLE, PAYS) VALUES
(DEFAULT, '12 rue de la Santé', '75013', 'Paris', 'France'),
(DEFAULT, '45 avenue Pasteur', '69007', 'Lyon', 'France'),
(DEFAULT, '8 boulevard Victor', '13005', 'Marseille', 'France');

-- =========================================================
-- DISPENSAIRES
-- =========================================================
INSERT INTO DISPENSAIRE (ID, NOM, ADRESSE_ID, REGION_ID) VALUES
(DEFAULT, 'Dispensaire Central Paris', 1, 1),
(DEFAULT, 'Dispensaire Lyon Sud', 2, 2),
(DEFAULT, 'Dispensaire Marseille Centre', 3, 3);
