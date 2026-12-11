package banque.entities;

public enum TypeOperation {
    DEPOT('+'), RETRAIT('-'), VIREMENT_EMIS('-'), VIREMENT_RECU('+');

    private final char signe;

    TypeOperation(char signe) {
        this.signe = signe;
    }

    public char getSigne() {
        return signe;
    }
}
