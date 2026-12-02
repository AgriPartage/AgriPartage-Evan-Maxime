# AgriPartage – Analyse des données (Partie 1, option UML)

Formalisation retenue : **diagramme de classes UML** (`diagramme-classes.puml` + `diagramme-classes.png`).

Le modèle compte **11 classes métier** : Exploitation, Agriculteur, Salarie, CategorieMateriel, TarifAnnuel, Materiel (avec ses 2 sous-classes Automoteur et OutilAttele), Reservation, BonDeTravail, Intervention, Piece, Facture. À cela s'ajoutent la classe d'association `UtilisationPiece` et 7 énumérations.

---

## 1. Dictionnaire des données

Légende : O = obligatoire, F = facultatif, U = unique. Les types sont ceux du futur code Java.

### Exploitation (adhérent)
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| siret | N° SIRET | String, 14 chiffres (espaces ignorés) | O, U |
| raisonSociale | Nom de l'exploitation | String(100) | O |
| adresse | Adresse postale | String(200) | O |
| dateAdhesion | Date d'adhésion | LocalDate | O, ≤ aujourd'hui |
| nombreParts | Parts sociales souscrites | int | O, ≥ 1 |
| formeJuridique | Statut juridique | enum FormeJuridique | O : INDIVIDUELLE, GAEC, EARL, SCEA |

### Agriculteur (personne)
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| nom, prenom | Identité | String(50) | O |
| telephoneMobile | Mobile | String, 10 chiffres | O |
| email | Adresse mail | String(120), format mail | O |

### Salarie
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| matricule | Identifiant interne (S02…) | String, `S` + 2 chiffres | O, U |
| nom, prenom | Identité | String(50) | O |
| dateEmbauche | Date d'embauche | LocalDate | O |
| poste | Fonction | enum Poste | O : CHAUFFEUR_MECANICIEN, MECANICIEN_ATELIER |
| tauxHoraire | Taux horaire de facturation (€ HT/h) | BigDecimal(6,2) | O, > 0 |

### CategorieMateriel et TarifAnnuel
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| libelle | Catégorie (moissonneuse, épandeur…) | String(60) | O, U |
| uniteFacturation | Unité de facturation | enum UniteFacturation | O : HEURE, HECTARE, JOUR |
| annee | Année du tarif | int (4 chiffres) | O |
| prixUnitaireHT | Tarif voté en AG (€ HT par unité) | BigDecimal(8,2) | O, ≥ 0 ; couple (catégorie, année) unique |

### Materiel / Automoteur / OutilAttele
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| numeroInventaire | N° d'inventaire (MOI-01) | String, `XXX-NN` | O, U |
| designation | Désignation | String(100) | O |
| marque, modele | Constructeur, modèle | String(50) | O |
| dateAchat | Date d'achat | LocalDate | O |
| prixAchat | Prix d'achat (€) | BigDecimal(10,2) | O, > 0 |
| etat | État | enum EtatMateriel | O : DISPONIBLE, EN_PANNE, EN_REVISION, REFORME |
| puissanceCh *(Automoteur)* | Puissance (ch) | int | O, > 0 |
| compteurHoraire *(Automoteur)* | Compteur actuel (h) | BigDecimal(8,1) | O, ≥ 0 |
| immatriculation *(Automoteur)* | Plaque | String(15) | F (« pour la plupart ») |
| largeurTravailM *(OutilAttele)* | Largeur de travail (m) | BigDecimal(4,1) | O, > 0 |
| puissanceMinTracteurCh *(OutilAttele)* | Puissance mini du tracteur (ch) | int | O, > 0 |

### Reservation
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| numero | N° de réservation (R-0387) | String | O, U |
| dateHeureDebut, dateHeureFin | Période réservée | LocalDateTime | O, fin > début |
| dateDemande | Date et heure de la demande (ordre d'arrivée) | LocalDateTime | O |
| statut | Avancement | enum StatutReservation | O : DEMANDEE, CONFIRMEE, ANNULEE |

### BonDeTravail
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| numero | N° du bon (0412) | String, 4 chiffres | O, U |
| dateTravail | Date du travail | LocalDate | O |
| quantite | Quantité réalisée (h, ha ou jours selon la catégorie) | BigDecimal(8,2) | O, > 0 |
| commune | Commune du chantier | String(60) | O |
| observations | Remarques | String(500) | F |
| compteurDepart, compteurRetour | Compteur horaire avant et après | BigDecimal(8,1) | O si automoteur, absents sinon ; retour ≥ départ |
| heuresChauffeur | Heures du chauffeur CUMA | BigDecimal(5,1) | O si chauffeur, absent sinon ; > 0 |

### Intervention, Piece, UtilisationPiece
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| numero | N° de fiche (A-2026-087) | String | O, U |
| dateIntervention | Date | LocalDate | O |
| type | Nature | enum TypeIntervention | O : PREVENTIF, REPARATION_PANNE, REPARATION_CASSE |
| dureeHeures | Durée (h) | BigDecimal(4,1) | O, > 0 |
| description | Travaux réalisés | String(500) | O |
| montantFranchise | Franchise à la charge de l'exploitation (€ HT) | BigDecimal(8,2) | O si type = CASSE, absent sinon |
| reference | Référence fournisseur | String(30) | O, U |
| libelle | Libellé de la pièce | String(100) | O |
| prixUnitaire | Prix unitaire (€) | BigDecimal(8,2) | O, ≥ 0 |
| quantiteStock | Quantité en stock | int | O, ≥ 0 |
| quantite *(UtilisationPiece)* | Quantité utilisée dans l'intervention | int | O, ≥ 1 |

### Facture
| Donnée | Signification | Type / format | Contrainte |
|---|---|---|---|
| numero | N° de facture | String, `AAAA-NNNN` | O, U |
| annee, mois | Période facturée | int, int | O ; mois 1..12 ; (exploitation, année, mois) unique |
| dateEmission | Date d'émission | LocalDate | O |
| datePaiement | Date de règlement | LocalDate | F (renseignée si PAYEE) |
| statut | Situation | enum StatutFacture | O : EMISE, PAYEE, EN_RETARD |

### Données éliminées
**Données calculées (non stockées) :**
- Montant HT d'un bon, total HT, TVA et total TTC d'une facture.
- Date d'échéance : émission + 30 jours.
- Unité d'un bon : elle découle de la catégorie du matériel.
- Exploitation d'un bon : c'est l'exploitation de la personne qui l'a rempli.
- Écart de compteur (retour − départ).
- Coût d'une intervention et coût d'entretien annuel d'un matériel.
- Tarif appliqué : c'est le tarif de la catégorie pour l'année du bon.
- Taux de TVA : constante à 20 %.

**Synonymes (fusionnés) :**
- « Adhérent » désigne l'exploitation. Les personnes sont les agriculteurs. Ce choix est justifié dans la note.
- « Demandé par » (planning) et « Rempli par » (bon) désignent des agriculteurs.
- « Quantité réalisée » = `quantite`.
- « Matériel » dans les documents = numéro d'inventaire + désignation.
- « Raison sociale » et « exploitation » désignent la même chose.

**Groupe répétitif éliminé :** les colonnes « Tarif 2025 » et « Tarif 2026 » du document A deviennent une ligne par année (`TarifAnnuel`).

---

## 2. Règles de gestion

**Adhérents**
- RG1 : Une exploitation est identifiée par son SIRET, unique.
- RG2 : Une exploitation souscrit au moins une part sociale à l'adhésion.
- RG3 : Un agriculteur appartient à une seule exploitation.
- RG4 : Une exploitation compte au moins un agriculteur.
- RG5 : Chaque exploitation a un seul représentant, et il fait partie de ses membres.

**Matériel**
- RG6 : Un matériel appartient à une seule catégorie et est soit un automoteur, soit un outil attelé.
- RG7 : Un matériel a un état parmi disponible, en panne, en révision, réformé.
- RG8 : Un matériel a un seul responsable (un agriculteur), qui peut en suivre plusieurs.
- RG9 : Une catégorie a une seule unité de facturation et un tarif par année, voté en AG, donc au plus un par (catégorie, année).

**Réservations**
- RG10 : Une réservation porte sur un seul matériel et est demandée par un agriculteur.
- RG11 : La fin d'une réservation est strictement postérieure à son début.
- RG12 : Une réservation conserve sa date et heure de demande.
- RG13 : Une réservation passe de demandée à confirmée, ou de demandée à annulée, ou de confirmée à annulée.
- RG14 : Elle est confirmée par le responsable du matériel, uniquement si le matériel est disponible.
- RG15 : Deux réservations confirmées du même matériel ne se chevauchent jamais.
- RG16 : Une réservation ayant donné lieu à un bon ne peut plus être annulée.

**Bons de travail**
- RG17 : Un bon concerne un seul matériel, est rempli par un agriculteur et a une quantité > 0.
- RG18 : Un bon est rattaché à zéro ou une réservation, de même matériel, dont la période contient la date du bon. Une réservation peut avoir plusieurs bons.
- RG19 : Pour un automoteur, le bon porte les compteurs, avec retour ≥ départ ; pour un outil attelé, il n'en porte pas.
- RG20 : Un bon a au plus un chauffeur, un salarié de poste chauffeur-mécanicien, avec ses heures.
- RG21 : Le montant d'un bon = quantité × tarif de la catégorie pour l'année du bon, plus heures du chauffeur × taux horaire.

**Atelier**
- RG22 : Une intervention concerne un seul matériel et est faite par un seul salarié, de poste mécanicien d'atelier.
- RG23 : Une intervention de type « casse » référence le bon pendant lequel la casse est survenue, sur le même matériel, et porte une franchise.
- RG24 : Une intervention utilise plusieurs pièces, chacune en une quantité ≥ 1. Cette quantité ne dépasse pas le stock, qui est décrémenté.

**Facturation**
- RG25 : Il y a au plus une facture par exploitation et par mois, regroupant uniquement les bons de cette exploitation et de ce mois.
- RG26 : Un bon est facturé une seule fois.
- RG27 : Le numéro de facture est unique, au format AAAA-NNNN.
- RG28 : L'échéance est à 30 jours ; la facture est émise, payée ou en retard.
- RG29 : Une franchise de casse est ajoutée à la facture de l'exploitation concernée pour le mois de l'intervention, et une seule fois.
- RG30 : Total TTC = (somme des bons + franchises) × 1,20, arrondi au centime.
- RG31 : Une facture se recalcule avec les tarifs de l'année de chaque bon, car les tarifs passés sont conservés.

---

## 3. Modèle conceptuel

Voir `diagramme-classes.png` (source : `diagramme-classes.puml`, à générer avec PlantUML).

- Les attributs sont privés (`-`) et typés, et les méthodes métier sont publiques (`+`).
- La navigabilité est indiquée par les flèches. Une association sans flèche est bidirectionnelle (Exploitation ↔ Agriculteur).
- Les rôles et multiplicités sont portés par les associations.
- La classe d'association `UtilisationPiece` porte la quantité.

---

## 4. Justification des points délicats

**Deux familles de matériel.** `Materiel` est une classe abstraite portant les attributs communs. `Automoteur` ajoute puissance, compteur et immatriculation, et `OutilAttele` ajoute largeur et puissance minimale du tracteur.
- Cela évite les attributs inutilisés et permet de poser le compteur des bons uniquement pour les automoteurs.
- Pour JPA, `SINGLE_TABLE` est simple et rapide, avec des colonnes nullables. `JOINED` est plus propre, avec des colonnes obligatoires. Je recommande `JOINED`, car il autorise des `nullable = false` fiables sur les attributs propres (à justifier dans le README).

**Représentant et responsable.** « Adhérent » désigne l'exploitation, mais le responsable est un « bénévole » et « on veut savoir qui a pris quoi ». Les deux rôles sont donc portés par des **agriculteurs**.
- Le représentant est une association `Exploitation → Agriculteur [1]` avec la contrainte « il est membre ».
- Le responsable est une association `Materiel → Agriculteur [1]`, avec 0..* matériels par agriculteur.
- La création de l'exploitation et de son premier agriculteur est circulaire. On la traite dans le constructeur métier (le premier membre devient représentant), avec une clé étrangère `representant_id` nullable le temps de l'insertion.

**Bon sans réservation, ou réservation à plusieurs bons.** `BonDeTravail → Reservation [0..1]`. Le bon dépanne sans réservation si le lien est vide. Une réservation de trois jours a trois bons car la multiplicité côté bon est 0..*. L'exploitation facturée est déduite de l'agriculteur qui remplit le bon.

**Quantité de pièces par intervention.** C'est une association plusieurs-à-plusieurs porteuse d'attribut, donc une classe d'association `UtilisationPiece(intervention, pièce, quantité)`, clé composite (intervention, pièce). Le coût de l'entretien d'un matériel est calculé par somme, jamais stocké.

**Casse, bon et facture.** `Intervention.bonCasse [0..1]` donne le bon pendant lequel la casse est survenue (obligatoire si type = CASSE). `Intervention.montantFranchise` stocke la franchise et `Intervention.factureFranchise [0..1]` la rattache à la facture du mois. Le chemin casse → bon → exploitation permet de savoir qui paie.

**Recalcul avec les tarifs de l'an dernier.** Les tarifs ne sont pas des attributs de la catégorie : `TarifAnnuel (catégorie, année, prix)` conserve tout l'historique. `BonDeTravail.montantHT()` va chercher le tarif de l'année du bon, donc une facture de 2025 se recalcule avec les tarifs 2025.

**Hypothèses et limites assumées.**
- Les tarifs sont votés en mars. On retient un tarif par année civile, comme le demande le tableau 3.3. Une date d'effet serait nécessaire si les tarifs de janvier à mars devaient rester ceux de l'année précédente.
- Le taux horaire du salarié et le prix des pièces ne sont pas historisés. On pourrait en figer un instantané dans le bon (`tauxHoraireApplique`) et dans `UtilisationPiece` (`prixUnitaireApplique`).

---

## 5. Contrôle sur les données réelles (annexe 2)

| # | Anomalie relevée | Le modèle seul l'empêche ? | Règle à coder |
|---|---|---|---|
| 1 | **Doc B** : sur MOI-01, deux réservations *confirmées* se chevauchent (13/08 07:00 → 14/08 20:00 et 14/08 14:00 → 15/08 20:00). | Non : aucune cardinalité n'exprime un non-chevauchement. | `Reservation.confirmer()` refuse si `chevauche()` avec une confirmée du même matériel (RG15). Le planning ne devrait même pas exister. |
| 2 | **Doc B** : la réservation de la bétaillère BET-01 va du 16/08 au 16/08 sans heure : début = fin. | Non. | Constructeur de `Reservation` : fin strictement après début (RG11). Pour une unité « jour », saisir 00:00 → 23:59. |
| 3 | **Doc B vs C** : le bon 0412 du 14/08 tombe dans les deux réservations de MOI-01 ; la réservation R-0387 ne peut pas être identifiée. Rien ne prouve que le bon du 13/08 existe. | Partiellement : le lien bon → réservation existe, mais pas la cohérence des dates. | Contrôle à la création du bon : même matériel, date dans la période de la réservation (RG18). |
| 4 | **Doc C** : l'exploitation est écrite sur le bon alors que « rempli par » la donne déjà : risque de contradiction. | Oui, car l'exploitation n'est pas stockée sur le bon. | Aucune. |
| 5 | **Doc C/D** : le chauffeur T. Brousse (S02) et le mécanicien K. Faure (S03) doivent avoir le bon poste. | Non : le poste est une valeur, pas une contrainte de relation. | Constructeur : le chauffeur doit être de poste chauffeur-mécanicien et le mécanicien de poste mécanicien d'atelier (RG20, RG22). |
| 6 | **Doc D vs C** : la franchise suit le bon 0412 (14/08). Si le bon était déjà facturé sur une facture émise ou payée, on ne pourrait plus y ajouter la franchise. | Non. | `Facture.ajouterBon` / franchise refusés si la facture n'est plus « émise » ; la franchise doit aller sur la facture de la même exploitation (RG25, RG29). |
| 7 | **Doc A** : « Tracteur 130 ch et plus » est une catégorie définie par une puissance. Un tracteur de moins de 130 ch n'a aucune catégorie, donc aucun tarif. | Non. | À l'enregistrement d'un automoteur, vérifier que la catégorie est compatible avec la puissance, ou créer une catégorie « moins de 130 ch ». |
| 8 | **Doc E** : le bon 0412 est facturé une seule fois (c'est correct). Rien dans le modèle d'origine n'empêcherait de le refacturer. | Oui pour un bon vers une seule facture (multiplicité 0..1). Non pour l'exploitation et le mois. | `Facture.ajouterBon` refuse un bon déjà facturé, d'une autre exploitation ou d'un autre mois (RG25, RG26). |
| 9 | **Doc B** : le planning dit « semaine 33 » mais les réservations CHA-01 et TRA-03 sont du 17 et 18/08, donc en semaine 34. | Oui : la semaine n'est pas stockée, elle est calculée. | Aucune. |

*Vérification de l'arithmétique du document E :* 138,00 + 2 553,00 + 263,50 + 150,00 = 3 104,50 € HT ; TVA 620,90 € ; TTC 3 725,40 €. L'échéance du 05/10 est bien à 30 jours de l'émission. Ce document est donc cohérent et sert de cas de test (test 3.4).
