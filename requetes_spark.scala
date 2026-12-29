// 1. Creation de la base
spark.sql("CREATE DATABASE IF NOT EXISTS tp_commandes")
spark.sql("SHOW DATABASES").show()

// 2. Table externe sur les donnees HDFS
spark.sql("CREATE EXTERNAL TABLE IF NOT EXISTS tp_commandes.commandes (id_commande INT, date_commande DATE, ville STRING, produit STRING, quantite INT, prix_unitaire DOUBLE) ROW FORMAT DELIMITED FIELDS TERMINATED BY ',' STORED AS TEXTFILE LOCATION 'hdfs://localhost:9000/tp_bd_distribuee/entree'")
spark.sql("SHOW TABLES IN tp_commandes").show()
spark.sql("SELECT * FROM tp_commandes.commandes").show()

// 3. Chiffre d'affaires par ville
spark.sql("SELECT ville, SUM(quantite * prix_unitaire) AS chiffre_affaires FROM tp_commandes.commandes GROUP BY ville ORDER BY chiffre_affaires DESC").show()

// 4. Commandes et quantites par produit
spark.sql("SELECT produit, COUNT(*) AS nb_commandes, SUM(quantite) AS quantite_totale FROM tp_commandes.commandes GROUP BY produit ORDER BY produit").show()

// 5. Table externe : les donnees restent apres suppression
spark.sql("SELECT COUNT(*) AS nb_lignes FROM tp_commandes.commandes").show()
spark.sql("DESCRIBE FORMATTED tp_commandes.commandes").show(50, false)
spark.sql("DROP TABLE tp_commandes.commandes")
spark.sql("SHOW TABLES IN tp_commandes").show()
spark.sql("CREATE EXTERNAL TABLE IF NOT EXISTS tp_commandes.commandes (id_commande INT, date_commande DATE, ville STRING, produit STRING, quantite INT, prix_unitaire DOUBLE) ROW FORMAT DELIMITED FIELDS TERMINATED BY ',' STORED AS TEXTFILE LOCATION 'hdfs://localhost:9000/tp_bd_distribuee/entree'")
spark.sql("SELECT COUNT(*) AS nb_lignes FROM tp_commandes.commandes").show()
