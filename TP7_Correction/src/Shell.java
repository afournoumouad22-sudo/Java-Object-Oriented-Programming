import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Shell {
    private final File root;
    private File current;
    private final Map<String, Commande> commandes = new LinkedHashMap<>();
    private final List<String> history = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private boolean actif = true;

    public Shell(File root) throws IOException {
        this.root = root.getCanonicalFile();
        this.current = this.root;
    }

    public void add(Commande c) {
        commandes.put(c.getName(), c);
    }

    public Collection<Commande> getCommandes() {
        return commandes.values();
    }

    public Commande getCommande(String nom) {
        return commandes.get(nom);
    }

    public List<String> getHistory() {
        return history;
    }

    public File getCurrent() {
        return current;
    }

    public void setCurrent(File dossier) {
        current = dossier;
    }

    public void stop() {
        actif = false;
    }

    public String ask(String question) {
        System.out.print(question);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    public File resolve(String chemin) throws CommandeException {
        try {
            boolean absolu = chemin.startsWith("/");
            String relatif = absolu ? chemin.substring(1) : chemin;
            File base = absolu ? root : current;
            File f = relatif.isEmpty() ? base : new File(base, relatif);
            File canonique = f.getCanonicalFile();
            if (!canonique.toPath().startsWith(root.toPath())) {
                throw new CommandeException("accès refusé : en dehors du dossier racine");
            }
            return canonique;
        } catch (IOException e) {
            throw new CommandeException("chemin invalide : " + chemin);
        }
    }

    public String display(File f) {
        String rel = root.toPath().relativize(f.toPath()).toString().replace(File.separatorChar, '/');
        return "/" + rel;
    }

    public void executeLine(String ligne) {
        String saisie = ligne.trim();
        if (saisie.isEmpty()) {
            return;
        }
        history.add(saisie);
        String[] mots = saisie.split("\\s+");
        Commande c = commandes.get(mots[0]);
        if (c == null) {
            System.out.println("Erreur : commande inconnue : " + mots[0] + " (tapez help)");
            return;
        }
        String[] args = Arrays.copyOfRange(mots, 1, mots.length);
        try {
            c.execute(args, this);
        } catch (UsageException e) {
            System.out.println(e.getMessage());
        } catch (CommandeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void start() {
        System.out.println("Mini-CLI - tapez help pour la liste des commandes");
        while (actif) {
            System.out.print("mini-cli:" + display(current) + "> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            executeLine(scanner.nextLine());
        }
    }
}
