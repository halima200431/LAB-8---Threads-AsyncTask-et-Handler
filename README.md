# LAB 8 — Programmation asynchrone Android (Thread, Handler, AsyncTask)

Ce projet est un laboratoire pratique sur la gestion des tâches asynchrones en Android. L'objectif principal est d'apprendre à exécuter des traitements longs sans bloquer l'interface utilisateur (UI Thread).

## 🚀 Fonctionnalités

- **Chargement d'image (Thread + Handler)** : Simule le chargement d'une image en arrière-plan à l'aide d'un `Thread` classique et met à jour l'interface via un `Handler`.
- **Calcul lourd (AsyncTask)** : Effectue un calcul mathématique intensif en utilisant `AsyncTask`, avec une mise à jour en temps réel de la barre de progression grâce à `publishProgress()`.
- **Test de réactivité** : Un bouton Toast permet de vérifier que l'interface reste fluide et réactive même pendant l'exécution des tâches de fond.

## 🛠️ Concepts abordés

- **UI Thread vs Worker Thread** : Comprendre pourquoi les opérations longues ne doivent pas s'exécuter sur le thread principal.
- **Handler & Looper** : Communiquer entre un thread secondaire et le thread principal pour modifier les vues.
- **AsyncTask** : Utilisation des méthodes `onPreExecute`, `doInBackground`, `onProgressUpdate` et `onPostExecute`.
- **Design Moderne** : Interface utilisateur soignée avec des cartes (`Material Design`), des dégradés et des composants arrondis.

## 📱 Aperçu de l'interface

L'application se compose de :
1. Un en-tête stylisé.
2. Une zone de statut dynamique.
3. Une barre de progression horizontale.
4. Une zone de prévisualisation d'image.
5. Trois boutons d'action (Thread, AsyncTask, Toast).


https://github.com/user-attachments/assets/8ab75dc7-22fc-43d2-a82f-a39d636bae5e


## 📝 Installation

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/halima200431/LAB-8---Threads-AsyncTask-et-Handler.git
   ```
2. Ouvrir le projet dans **Android Studio**.
3. Lancer sur un émulateur ou un appareil physique (API 23+).

---
*Réalisé dans le cadre du cours de développement mobile Android.*
