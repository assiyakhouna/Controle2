package ma.project.entities;

public class Statistiques {

public static double moyenne(double... valeurs) {
    double somme = 0;

    for (double valeur : valeurs) {
        somme += valeur;
    }

    return somme / valeurs.length;
}

}
