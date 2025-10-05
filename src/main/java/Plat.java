import java.time.Instant;
import java.util.List;

public class Plat {
    private final int id;
    private final String nom;
    private final List<Prix> prix;

    public Plat(int id, String nom, List<Prix> prix) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public List<Prix> getPrix() {
        return prix;
    }

    @Override
    public String toString() {
        return "Plat{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                '}';
    }

    public Prix getPrixALInstant(Instant instant) {
        return prix.stream()
                .filter(p -> p.getDateDeDebut().isBefore(instant) || p.getDateDeDebut().equals(instant))
                .reduce((first, second) -> second)
                .orElse(null);
    }
}
