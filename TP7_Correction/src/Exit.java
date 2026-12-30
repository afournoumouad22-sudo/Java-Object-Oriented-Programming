public class Exit extends CommandeAbstraite {

    public Exit() {
        super("exit", "exit", "quitte le mini-CLI");
    }

    @Override
    public void execute(String[] args, Shell shell) throws CommandeException {
        checkArguments(args, 0, 0);
        shell.stop();
        System.out.println("Au revoir !");
    }
}
