import java.time.Instant;
import java.util.List;

public class CommandeEnLigne extends Commande{
    private final MoyenDePayment moyenDePayment;
    private final String adressDeLivraison;

    public CommandeEnLigne(int id, Instant dateDeCreation, List<Plat> listeDesPlats, MoyenDePayment moyenDePayment, String adressDeLivraison) {
        super(id, dateDeCreation, listeDesPlats);
        this.moyenDePayment = moyenDePayment;
        this.adressDeLivraison = adressDeLivraison;
    }

    public MoyenDePayment getMoyenDePayment() {
        return moyenDePayment;
    }

    public String getAdressDeLivraison() {
        return adressDeLivraison;
    }

    @Override
    public String toString() {
        return "CommandeEnLigne{" +
                "moyenDePayment=" + moyenDePayment +
                ", adressDeLivraison='" + adressDeLivraison + '\'' +
                '}';
    }
}
