import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Cat extends CommandeAbstraite {

    public Cat() {
        super("cat", "cat <fichier>", "affiche le contenu d'un fichier");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 1, 1);
        File f = shell.resolve(args[0]);
        if (!f.isFile()) {
            throw new CommandeException("pas un fichier : " + args[0]);
        }
        try {
            for (String ligne : Files.readAllLines(f.toPath())) {
                System.out.println(ligne);
            }
        } catch (IOException e) {
            throw new CommandeException("lecture impossible : " + args[0]);
        }
    }
}
