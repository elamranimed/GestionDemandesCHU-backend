# Création Utilisateur (Responsable) — Champs minimaux

Formulaire (UI)
- identifiant (login) — obligatoire
- mot de passe — obligatoire

API (POST /api/users)
- Payload:
  - identifiant: string
  - motDePasse: string
- Comportement serveur:
  - role = "Responsable" (défaut)
  - statut = "actif" (défaut)

Validation
- identifiant: requis
- motDePasse: requis
- Rejeter toute propriété supplémentaire (additionalProperties = false)
