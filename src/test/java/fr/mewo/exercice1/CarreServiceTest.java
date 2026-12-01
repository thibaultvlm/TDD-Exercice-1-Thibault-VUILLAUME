package fr.mewo.exercice1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CarreServiceTest {

    private final CarreService service = new CarreService();

    @Test
    void carreDUnPositif() {
        assertEquals(49, service.calculerCarre(7));
    }

    @Test
    void carreDUnNegatif() {
        assertEquals(16, service.calculerCarre(-4));
    }

    @Test
    void carreDeZero() {
        assertEquals(0, service.calculerCarre(0));
    }

    @Test
    void carreDUnGrandNombre() {
        assertEquals(2_500_000_000L, service.calculerCarre(50_000));
    }
}
