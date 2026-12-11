package banque.entities;

import banque.exceptions.OperationRefuseeException;

public class CompteBancaire {
    private Integer id;          
    private String titulaire;
    private double solde;

    public CompteBancaire(Integer id, String titulaire, double solde) {
        this.id = id;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public void deposer(double montant) {
        if (montant <= 0)
            throw new OperationRefuseeException("Dépôt refusé : montant invalide.");
        solde += montant;
    }

    public void retirer(double montant) {
        if (montant <= 0)
            throw new OperationRefuseeException("Retrait refuse : montant invalide.");
        if (montant > solde)
            throw new OperationRefuseeException("Retrait refuse : solde insuffisant pour " + titulaire + ".");
        solde -= montant;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitulaire() { return titulaire; }
    public double getSolde() { return solde; }

    @Override
    public String toString() {
        return "#" + id + " | Titulaire : " + titulaire + " | Solde : " + solde + " DH";
    }
}
