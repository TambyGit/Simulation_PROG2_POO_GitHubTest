import java.time.Instant;
import java.util.List;

public class Commande {
    private final int id;
    private final  Instant dateDeCreation;
    private final List<Plat> listeDesPlats;

    public Commande(int id, Instant dateDeCreation, List<Plat> listeDesPlats) {
        this.id = id;
        this.dateDeCreation = dateDeCreation;
        this.listeDesPlats = listeDesPlats;
    }

    public int getId() {
        return id;
    }

    public Instant getDateDeCreation() {
        return dateDeCreation;
    }

    public List<Plat> getListeDesPlats() {
        return listeDesPlats;
    }

    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", dateDeCreation=" + dateDeCreation +
                ", listeDesPlats=" + listeDesPlats +
                '}';
    }

    public double getPrixTotal() {
        return listeDesPlats.stream()
                .mapToDouble(plat -> {
                    Prix prix = plat.getPrixALInstant(dateDeCreation);
                    return prix != null ? prix.getMontant() : 0;
                })
                .sum();
    }
}
