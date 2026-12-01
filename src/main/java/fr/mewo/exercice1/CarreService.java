package fr.mewo.exercice1;

/**
 * Service de calcul du carré d'un nombre entier.
 */
public class CarreService {

    /**
     * Calcule le carré d'un nombre entier.
     *
     * <p>Le résultat est un {@code long} : le carré d'un grand {@code int}
     * ne tient pas toujours dans un {@code int} (par exemple
     * 50 000² = 2 500 000 000), ce qui provoquerait un dépassement silencieux.
     *
     * @param nombre le nombre entier (positif, négatif ou zéro)
     * @return le carré de {@code nombre}, toujours positif ou nul
     */
    public long calculerCarre(int nombre) {
        return (long) nombre * nombre;
    }
}
