import java.io.File;
import java.io.IOException;

public class Touch extends CommandeAbstraite {

    public Touch() {
        super("touch", "touch <fichier>", "crée un fichier vide");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 1, 1);
        File f = shell.resolve(args[0]);
        if (f.exists()) {
            throw new CommandeException("existe déjà : " + args[0]);
        }
        try {
            f.createNewFile();
        } catch (IOException e) {
            throw new CommandeException("création impossible : " + args[0]);
        }
        System.out.println("Fichier créé : " + shell.display(f));
    }
}
