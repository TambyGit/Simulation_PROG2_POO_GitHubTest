import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlatTest {
    private Plat plat1;
    private Prix prix1;
    private Prix prix2;

    @BeforeEach
    void setUp() {
        prix1 = new Prix(100000, "La Pizza qui fait rêver plusieurs", Instant.parse("2023-01-01T00:00:00Z"));
        prix2 = new Prix(90000, "Voici le plat Après réduction", Instant.parse("2024-06-01T00:00:00Z"));
        plat1 = new Plat(1, "Pizza", List.of(prix1, prix2));
    }

    @Test
    @DisplayName("Le prix a l'instant")
    void getPrixALInstant() {
        Prix prix = plat1.getPrixALInstant(Instant.parse("2023-05-15T00:00:00Z"));
        assertEquals(prix1, prix);
    }

    @Test
    @DisplayName("Le prix avant le reduction")
    void getPrixAvantReduction() {
        Prix prixAvantReduction = plat1.getPrixALInstant(Instant.parse("2023-05-15T00:00:00Z"));
        assertEquals(prix1, prixAvantReduction);
    }
}