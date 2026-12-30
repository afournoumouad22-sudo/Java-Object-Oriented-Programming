public abstract class CommandeAbstraite implements Commande {
    private final String name;
    private final String usage;
    private final String description;

    protected CommandeAbstraite(String name, String usage, String description) {
        this.name = name;
        this.usage = usage;
        this.description = description;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getUsage() {
        return usage;
    }

    @Override
    public String getDescription() {
        return description;
    }

    protected void checkArguments(String[] args, int min, int max) throws UsageException {
        if (args.length < min || args.length > max) {
            throw new UsageException(usage);
        }
    }

    @Override
    public abstract void execute(String[] args, Shell shell) throws CommandeException;
}
