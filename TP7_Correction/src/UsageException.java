public class UsageException extends CommandeException {

    public UsageException(String usage) {
        super("usage : " + usage);
    }
}
