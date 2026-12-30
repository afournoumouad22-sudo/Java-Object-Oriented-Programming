import java.io.File;

public class Mkdir extends CommandeAbstraite {

    public Mkdir() {
        super("mkdir", "mkdir <nom>", "crée un dossier");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 1, 1);
        File cible = shell.resolve(args[0]);
        if (cible.exists()) {
            throw new CommandeException("existe déjà : " + args[0]);
        }
        if (!cible.mkdir()) {
            throw new CommandeException("création impossible : " + args[0]);
        }
        System.out.println("Dossier créé : " + shell.display(cible));
    }
}
