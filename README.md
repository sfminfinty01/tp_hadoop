# TP : base de données distribuée avec Hadoop

Gestion de commandes avec HDFS et Spark SQL (utilisé à la place de Hive), sous Windows.

## Fichiers

- `commandes.csv` : les données
- `requetes_spark.scala` : les requêtes Spark SQL

## Prérequis

- Hadoop installé, HDFS démarré (hdfs://localhost:9000)
- Spark 3.5.9

## Exécution

1. Créer le dossier HDFS et y envoyer les données :

       hdfs dfs -mkdir -p /tp_bd_distribuee/entree
       hdfs dfs -put commandes.csv /tp_bd_distribuee/entree

2. Lancer `spark-shell` depuis le dossier du projet, puis :

       :load requetes_spark.scala

## Ce que fait le TP

- Création d'une base et d'une table externe sur HDFS
- Chiffre d'affaires par ville
- Nombre de commandes et quantités par produit
- Vérification que les données restent après suppression d'une table externe
