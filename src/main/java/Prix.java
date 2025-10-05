import java.time.Instant;

public class Prix {
    private final double montant;
    private final String description;
    private final Instant dateDeDebut;

    public Prix(double montant, String description, Instant dateDeDebut) {
        this.montant = montant;
        this.description = description;
        this.dateDeDebut = dateDeDebut;
    }

    public double getMontant() {
        return montant;
    }

    public String getDescription() {
        return description;
    }

    public Instant getDateDeDebut() {
        return dateDeDebut;
    }

    @Override
    public String toString() {
        return "Prix{" +
                "montant=" + montant +
                ", description='" + description + '\'' +
                ", dateDeDebut=" + dateDeDebut +
                '}';
    }
}
