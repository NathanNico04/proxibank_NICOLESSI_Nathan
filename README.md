# ProxiBanque : virement de compte à compte

Projet Spring Boot minimal réalisé dans le cadre du sujet ProxiBanque.

Le périmètre est volontairement réduit à deux choses :
1. l'entité `CompteCourant` ;
2. la fonctionnalité **virement de compte à compte**.

Les clients, agences, conseillers, comptes épargne, cartes, crédits et l'audit ne sont pas traités.

## Architecture

Le projet suit une architecture en couches, sur le modèle du projet de cours coffeeMachine7.

```
org.formation
├── entity        CompteCourant
├── dto           VirementCreateDto, VirementDto, CompteCourantDto
├── mapper        CompteCourantMapper (MapStruct)
├── repository    CompteCourantRepository
├── service       CompteCourantService(Impl), VirementService(Impl)
└── controller    CompteCourantController, VirementController
```

## Modèle

D'après le sujet : *« Tout compte est caractérisé par un numéro de compte, un solde et une date d'ouverture. Le compte courant est caractérisé par une autorisation de découvert par défaut de 1000 euros. »*

| Champ | Type | Remarque |
|---|---|---|
| `numeroCompte` | `Long` | clé primaire, générée automatiquement |
| `solde` | `double` | |
| `dateOuverture` | `LocalDate` | |
| `autorisationDecouvert` | `double` | 1000 par défaut |

## Règles du virement

Le virement est fait dans une seule transaction (`@Transactional`). Les vérifications se font dans cet ordre :

1. le compte débité et le compte crédité doivent être différents, sinon **400** ;
2. les deux comptes doivent exister, sinon **404** ;
3. après le virement, le solde du compte débité ne doit pas être inférieur à `-autorisationDecouvert`, sinon **422** ;
4. le compte débité est débité et le compte crédité est crédité.

En cas d'erreur, la transaction est annulée et aucun solde n'est modifié.

Les données envoyées sont aussi validées :
- `compteDebit` et `compteCredit` sont obligatoires ;
- `montant` doit être strictement positif.

## API

| Méthode | URL | Description | Réponse |
|---|---|---|---|
| GET | `/comptes` | liste des comptes | 200 |
| GET | `/comptes/{numeroCompte}` | détail d'un compte | 200 ou 404 |
| POST | `/virements` | effectuer un virement | 201, 400, 404 ou 422 |



