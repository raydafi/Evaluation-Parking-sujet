Main -> String mention(int taux)
Else pour taux <= 60

afficherBilan passé en static void

Appel de la fonction getImmatriculation(), au lieu d’immatriculation

Montant passé en double

Ajout de super(immatriculation); dans Voiture

Dans moto, tarifHoraire, au lieu de tarifHorraire

        this.places = new Vehicule[capacite]; À la place de Vehicule[] places new Vehicule[capacite];

Public String jauge(), problème de boucle infini, il fallait une boucle for, sinon i restait inférieur à 10, et la boucle while ne s’arrêtait pas.

Parking/indexDe : 
if (places[i].getImmatriculation().equals(immatriculation))
À la place de getImmatriculation == immatriculation

Ajout de la gestion des places null : 
if (places[i] != null && places[i].getImmatriculation().equals(immatriculation)) {
