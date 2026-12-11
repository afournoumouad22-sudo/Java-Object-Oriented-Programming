package banque.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Operation {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Integer id;
    private int compteId;
    private TypeOperation type;
    private double montant;
    private LocalDateTime date;

    /** Nouvelle operation : datee a sa creation. */
    public Operation(int compteId, TypeOperation type, double montant) {
        this(null, compteId, type, montant, LocalDateTime.now());
    }

    /** Operation relue depuis la base. */
    public Operation(Integer id, int compteId, TypeOperation type, double montant, LocalDateTime date) {
        this.id = id;
        this.compteId = compteId;
        this.type = type;
        this.montant = montant;
        this.date = date;
    }

    public Integer getId() { return id; }
    public int getCompteId() { return compteId; }
    public TypeOperation getType() { return type; }
    public double getMontant() { return montant; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
        return date.format(FORMAT) + " | " + String.format("%-13s", type.name())
                + " | " + type.getSigne() + montant + " DH";
    }
}
