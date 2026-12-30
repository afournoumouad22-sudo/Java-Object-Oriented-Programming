public interface Commande {
    String getName();
    String getUsage();
    String getDescription();
    void execute(String[] args, Shell shell) throws CommandeException;
}
