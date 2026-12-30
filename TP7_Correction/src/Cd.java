import java.io.File;

public class Cd extends CommandeAbstraite {

    public Cd() {
        super("cd", "cd [chemin]", "change de dossier courant");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 0, 1);
        if (args.length == 0) {
            shell.setCurrent(shell.resolve("/"));
            return;
        }
        File cible = shell.resolve(args[0]);
        if (!cible.isDirectory()) {
            throw new CommandeException("dossier introuvable : " + args[0]);
        }
        shell.setCurrent(cible);
    }
}
