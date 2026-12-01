package fr.mewo.exercice1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CarreServiceTest {

    private final CarreService service = new CarreService();

    @ParameterizedTest(name = "carré de {0} = {1}")
    @DisplayName("calculerCarre retourne le carré du nombre")
    @CsvSource({
        // nombre,  carré attendu
        "7,         49",           // positif
        "-4,        16",           // négatif
        "0,         0",            // zéro
        "50000,     2500000000"    // grand nombre (dépasse la limite d'un int)
    })
    void calculerCarre(int nombre, long carreAttendu) {
        assertEquals(carreAttendu, service.calculerCarre(nombre));
    }
}
