public class Pwd extends CommandeAbstraite {

    public Pwd() {
        super("pwd", "pwd", "affiche le dossier courant");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 0, 0);
        System.out.println(shell.display(shell.getCurrent()));
    }
}
