# Rapport de configuration de la sécurité

## 1. Sécurité des comptes (2.1)

### Authentification à deux facteurs

Les deux membres du binôme ont activé l'authentification à deux facteurs (2FA).

**Emplacement :**  
Paramètres du compte GitHub > Mot de passe et authentification.

**Protection :**  
Empêche tout accès non autorisé au compte en cas de compromission du mot de passe.

**Preuve :**  
Voir `screenshots/2FA.png`.

### Collaborateurs et permissions

Le coéquipier dispose du rôle **Write (Écriture)**.

L'enseignant dispose du rôle **Read (Lecture)**, car il doit uniquement pouvoir consulter le code et commenter les pull requests.

Ce choix respecte le principe du moindre privilège : chaque utilisateur reçoit uniquement les permissions nécessaires à ses responsabilités.

**Remarque :** Le rôle Read ne permet pas d'approuver une pull request lorsque cette approbation est obligatoire.

### Adresse e-mail privée pour les commits

Les deux contributeurs utilisent leur adresse e-mail privée fournie par GitHub (adresse `noreply`).

**Protection :**  
Évite d'exposer les adresses e-mail personnelles dans l'historique des commits.

## 2. Protection de la branche principale (2.2)

**Configuration :**  
Paramètres du dépôt > Rules > Rulesets.

**Règles activées :**
- Fusion uniquement par pull request.
- Au moins une approbation obligatoire.
- Annulation des approbations précédentes lorsque de nouveaux commits sont ajoutés.
- Approbation du dernier envoi de commits par une autre personne.
- Vérification obligatoire du workflow Maven CI avant la fusion.
- Push forcé interdit.
- Suppression de la branche interdite.

**Protection :**  
Empêche l'intégration de modifications non vérifiées ou de code dont les tests ont échoué dans la branche `main`.

### CODEOWNERS

**Fichier :**  
`.github/CODEOWNERS`

Les deux membres du binôme sont désignés comme propriétaires du dossier contenant les classes du modèle.

## 3. Sécurité des dépendances et des secrets (2.3)

### Dependabot

**Fichier :**  
`.github/dependabot.yml`

Les dépendances Maven et les GitHub Actions sont vérifiées chaque semaine.

**Protection :**  
Permet d'identifier les dépendances obsolètes ou présentant des vulnérabilités de sécurité.

### Analyse des secrets et protection au push

L'analyse des secrets (*Secret Scanning*) et la protection au push (*Push Protection*) sont activées dans les paramètres de sécurité du dépôt.

**Protection :**  
Détecte les identifiants et secrets exposés et bloque l'envoi des secrets pris en charge avant leur publication sur GitHub.

### CodeQL

La configuration par défaut de CodeQL est activée pour Java.

**Protection :**  
Analyse le code source afin de détecter d'éventuelles vulnérabilités et pratiques de programmation dangereuses.

### Signalement privé des vulnérabilités

Le signalement privé des vulnérabilités est activé lorsque cette fonctionnalité est disponible.

**Fichier :**  
`SECURITY.md`

**Protection :**  
Permet de signaler des failles de sécurité de manière confidentielle, sans les rendre publiques.

## 4. Hygiène du dépôt (2.4)

### Fichier .gitignore

Le fichier `.gitignore` exclut :
- Le dossier `target/`.
- Les fichiers de configuration des environnements de développement (IDE).
- Les fichiers `.env`.
- Le fichier `application-local.properties`.

**Protection :**  
Évite l'ajout accidentel de fichiers générés, de configurations locales et de données sensibles dans le dépôt Git.

### Variables d'environnement

**Fichier :**  
`.env.example`

Les informations sensibles sont fournies à l'application à l'aide de variables d'environnement.

**Protection :**  
Évite d'intégrer des mots de passe et des identifiants directement dans le code source.

### README.md

Le fichier `README.md` présente :
- La description du projet.
- Les prérequis nécessaires.
- Les commandes de compilation et de test.
- Le modèle de données du projet.

## 5. Intégration continue (2.5)

**Fichier :**  
`.github/workflows/maven.yml`

**Nom du workflow :**  
Maven CI

**Commande exécutée :**
```bash
mvn -B verify
```

**Déclenchement :**  
À chaque pull request ciblant la branche `main`.

**Permissions :**
```yaml
permissions:
  contents: read
```

**Protection :**  
Empêche la fusion de modifications lorsque les vérifications automatisées échouent.

## 6. Organisation du travail en équipe

Le travail est réparti en plusieurs issues GitHub.

Un tableau GitHub Projects permet de suivre l'avancement des différentes tâches.

Chaque issue possède une branche dédiée.

Les pull requests contiennent une référence permettant de fermer automatiquement l'issue correspondante, par exemple :

```text
Closes #12
```

**Protection :**  
Améliore la traçabilité du travail, facilite la collaboration et garantit un meilleur suivi des modifications du code.

## 7. Tests de sécurité

### Test 1 : Refus d'un push direct sur main

Une tentative d'envoi direct de modifications sur la branche `main` a été effectuée.

**Résultat attendu :**  
GitHub refuse le push, car la branche `main` impose le passage par une pull request.

**Preuve :**  
`screenshots/direct-push-blocked.png`

### Test 2 : Blocage d'un secret lors du push

Une tentative d'envoi d'un secret de test documenté par GitHub a été effectuée sur une branche tempora