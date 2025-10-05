import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
class CommandeTest {

    private Plat plat1;
    private Plat plat2;
    private Commande commande;

    @BeforeEach
    void setUp() {
        plat1 = new Plat(1, "Pizza", List.of(
                new Prix(100000, "La Pizza qui Fait rêver plusieurs", Instant.parse("2023-01-01T00:00:00Z")),
                new Prix(90000, "Voici le plat Après réduction", Instant.parse("2023-06-01T00:00:00Z")) ));
        plat2 = new Plat(2, "Pasta", List.of(
                new Prix(3000, "Pâte de plusieurs saveurs", Instant.parse("2023-01-01T00:00:00Z")),
                new Prix(2000, "Pâte nouvelle Generation", Instant.parse("2023-05-01T00:00:00Z"))
        ));
        commande = new Commande(1, Instant.parse("2023-06-15T12:00:00Z"), List.of(plat1, plat2));
    }
    @Test
    void getPrixTotal() {
        double prixTotal = commande.getPrixTotal();
        assertEquals(92000, prixTotal);
    }

    @Test
    @DisplayName("Un plat correspond également a une commande")
    void testPlatDansCommande() {
        assertTrue(commande.getListeDesPlats().contains(plat1));
        assertTrue(commande.getListeDesPlats().contains(plat2));
    }
}