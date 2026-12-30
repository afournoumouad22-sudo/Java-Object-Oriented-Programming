import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Shell shell = new Shell(new File("projet"));
        shell.add(new Help());
        shell.add(new Ls());
        shell.add(new Cd());
        shell.add(new Mkdir());
        shell.add(new Pwd());
        shell.add(new Cat());
        shell.add(new Touch());
        shell.add(new Rm());
        shell.add(new History());
        shell.add(new Exit());
        shell.start();
    }
}
