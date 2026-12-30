public class Help extends CommandeAbstraite {

    public Help() {
        super("help", "help [commande]", "affiche l'aide");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 0, 1);
        if (args.length == 1) {
            Commande c = shell.getCommande(args[0]);
            if (c == null) {
                throw new CommandeException("commande inconnue : " + args[0]);
            }
            System.out.println("usage : " + c.getUsage());
            System.out.println(c.getDescription());
            return;
        }
        System.out.println("Commandes disponibles :");
        for (Commande c : shell.getCommandes()) {
            System.out.printf("  %-22s %s%n", c.getUsage(), c.getDescription());
        }
    }
}
