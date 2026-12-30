import java.io.File;

public class Rm extends CommandeAbstraite {

    public Rm() {
        super("rm", "rm <chemin>", "supprime un fichier ou un dossier");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 1, 1);
        File f = shell.resolve(args[0]);
        if (!f.exists()) {
            throw new CommandeException("introuvable : " + args[0]);
        }
        if (shell.getCurrent().toPath().startsWith(f.toPath())) {
            throw new CommandeException("suppression interdite : " + args[0]);
        }
        String reponse = shell.ask("Supprimer " + shell.display(f) + " ? (o/n) ");
        if (reponse.equalsIgnoreCase("o")) {
            int nombre = supprimerRecursif(f);
            System.out.println(nombre + " élément(s) supprimé(s)");
        } else {
            System.out.println("Suppression annulée");
        }
    }

    private static int supprimerRecursif(File f) throws CommandeException {
        int total = 0;
        if (f.isDirectory()) {
            File[] enfants = f.listFiles();
            if (enfants != null) {
                for (File enfant : enfants) {
                    total += supprimerRecursif(enfant);
                }
            }
        }
        if (!f.delete()) {
            throw new CommandeException("suppression impossible : " + f.getName());
        }
        return total + 1;
    }
}
