-- Insertion des données de test pour le projet Foyer

-- Universités
INSERT INTO universite (nom_universite, adresse) VALUES ('ESPRIT', 'Tunis');
INSERT INTO universite (nom_universite, adresse) VALUES ('INSAT', 'Tunis');

-- Foyers
INSERT INTO foyer (nom_foyer, capacite_foyer) VALUES ('FoyerA', 500);
INSERT INTO foyer (nom_foyer, capacite_foyer) VALUES ('FoyerB', 300);

-- Blocs
INSERT INTO bloc (nom_bloc, capacite_bloc, foyer_id_foyer) VALUES ('BlocA', 100, 1);
INSERT INTO bloc (nom_bloc, capacite_bloc, foyer_id_foyer) VALUES ('BlocB', 150, 1);
INSERT INTO bloc (nom_bloc, capacite_bloc, foyer_id_foyer) VALUES ('BlocC', 120, 2);

-- Chambres
INSERT INTO chambre (numero_chambre, typec, bloc_id_bloc) VALUES (101, 'SIMPLE', 1);
INSERT INTO chambre (numero_chambre, typec, bloc_id_bloc) VALUES (102, 'DOUBLE', 1);
INSERT INTO chambre (numero_chambre, typec, bloc_id_bloc) VALUES (103, 'TRIPLE', 1);
INSERT INTO chambre (numero_chambre, typec, bloc_id_bloc) VALUES (201, 'SIMPLE', 2);
INSERT INTO chambre (numero_chambre, typec, bloc_id_bloc) VALUES (202, 'DOUBLE', 2);
INSERT INTO chambre (numero_chambre, typec, bloc_id_bloc) VALUES (301, 'TRIPLE', 3);

-- Étudiants
INSERT INTO etudiant (nom_et, prenom_et, cin, ecole, date_naissance) VALUES ('Ben Ali', 'Ahmed', 12345678, 'ESPRIT', '2000-01-15');
INSERT INTO etudiant (nom_et, prenom_et, cin, ecole, date_naissance) VALUES ('Trabelsi', 'Fatma', 87654321, 'ESPRIT', '2001-03-20');
INSERT INTO etudiant (nom_et, prenom_et, cin, ecole, date_naissance) VALUES ('Gharbi', 'Mohamed', 11223344, 'INSAT', '1999-12-10');
INSERT INTO etudiant (nom_et, prenom_et, cin, ecole, date_naissance) VALUES ('Sassi', 'Leila', 55667788, 'ESPRIT', '2002-05-25');

-- Réservations
INSERT INTO reservation (id_reservation, annee_universitaire, est_valide, chambre_id_chambre) VALUES ('RES-2024-001', '2024-01-01', true, 1);
INSERT INTO reservation (id_reservation, annee_universitaire, est_valide, chambre_id_chambre) VALUES ('RES-2024-002', '2024-01-01', true, 2);
INSERT INTO reservation (id_reservation, annee_universitaire, est_valide, chambre_id_chambre) VALUES ('RES-2024-003', '2024-01-01', false, 3);
