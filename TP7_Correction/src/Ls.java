import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class Ls extends CommandeAbstraite {

    public Ls() {
        super("ls", "ls [chemin]", "liste le contenu d'un dossier");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 0, 1);
        File dossier = args.length == 0 ? shell.getCurrent() : shell.resolve(args[0]);
        if (!dossier.exists()) {
            throw new CommandeException("introuvable : " + args[0]);
        }
        File[] contenu = dossier.listFiles();
        if (contenu == null) {
            throw new CommandeException("pas un dossier : " + args[0]);
        }
        Arrays.sort(contenu, Comparator.<File, Boolean>comparing(File::isFile).thenComparing(File::getName));
        for (File f : contenu) {
            if (f.isDirectory()) {
                System.out.println("[D] " + f.getName() + "/");
            } else {
                System.out.printf("[F] %-20s %5d o%n", f.getName(), f.length());
            }
        }
    }
}
