CREATE DATABASE IF NOT EXISTS peage_db;
USE peage_db;

CREATE TABLE IF NOT EXISTS etat_peage (
    id INT AUTO_INCREMENT PRIMARY KEY,
    axe VARCHAR(100) NOT NULL,
    solde_caisse DOUBLE NOT NULL,
    total_vehicules_traites BIGINT NOT NULL,
    date_sauvegarde DATETIME NOT NULL
);
