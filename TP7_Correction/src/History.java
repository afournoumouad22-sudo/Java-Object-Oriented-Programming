import java.util.List;

public class History extends CommandeAbstraite {

    public History() {
        super("history", "history", "affiche les commandes déjà tapées");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 0, 0);
        List<String> lignes = shell.getHistory();
        for (int i = 0; i < lignes.size(); i++) {
            System.out.printf("%3d %s%n", i + 1, lignes.get(i));
        }
    }
}
