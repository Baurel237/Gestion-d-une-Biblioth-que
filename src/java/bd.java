/**-- Création de la base de données
CREATE DATABASE bibliotheque_db;

-- Connexion à la base (si vous êtes en ligne de commande)
-- \c bibliotheque_db

-- Table des Livres [cite: 12]
CREATE TABLE livres (
        id SERIAL PRIMARY KEY,
        titre VARCHAR(255) NOT NULL,
auteur VARCHAR(255) NOT NULL,
categorie VARCHAR(100),
nombre_exemplaires INT DEFAULT 1
        );

        -- Table des Membres [cite: 17]
CREATE TABLE membres (
        id SERIAL PRIMARY KEY,
        nom VARCHAR(100) NOT NULL,
prenom VARCHAR(100) NOT NULL,
email VARCHAR(255) UNIQUE,
date_adhesion DATE DEFAULT CURRENT_DATE
);

        -- Table des Emprunts [cite: 22, 23, 35]
CREATE TABLE emprunts (
        id_emprunt SERIAL PRIMARY KEY,
        membre_id INT REFERENCES membres(id),
livre_id INT REFERENCES livres(id),
date_emprunt DATE DEFAULT CURRENT_DATE,
date_retour_prevue DATE,
date_retour_effective DATE
);**/