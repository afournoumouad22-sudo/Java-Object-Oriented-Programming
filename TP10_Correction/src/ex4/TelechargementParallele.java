package ex4;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TelechargementParallele {
    private static final int N = 4;
    private static final int TAILLE_PAR_DEFAUT = 245760;

    public static void main(String[] args) throws IOException, InterruptedException, ExecutionException {
        File source = new File(args.length > 0 ? args[0] : "source.bin");
        if (args.length == 0 && !source.exists()) {
            byte[] donnees = new byte[TAILLE_PAR_DEFAUT];
            new Random().nextBytes(donnees);
            Files.write(source.toPath(), donnees);
        }

        long taille = source.length();
        long tailleSegment = taille / N;
        System.out.println("Taille du fichier : " + taille + " octets, " + N + " segments");

        List<long[]> segments = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            long debut = i * tailleSegment;
            long fin = (i == N - 1) ? taille - 1 : debut + tailleSegment - 1;
            segments.add(new long[] {debut, fin});
            System.out.println("Segment " + i + " : octets " + debut + " à " + fin);
        }

        ExecutorService executor = Executors.newFixedThreadPool(N);
        try {
            List<Future<byte[]>> futurs = new ArrayList<>();
            for (long[] seg : segments) {
                final long debut = seg[0];
                final long fin = seg[1];
                Callable<byte[]> tache = () -> lireSegment(source, debut, fin);
                futurs.add(executor.submit(tache));
            }

            ByteArrayOutputStream assemblage = new ByteArrayOutputStream();
            for (Future<byte[]> futur : futurs) {
                assemblage.write(futur.get());
            }

            File reconstruit = new File("reconstruit.bin");
            Files.write(reconstruit.toPath(), assemblage.toByteArray());

            boolean identique = Arrays.equals(Files.readAllBytes(source.toPath()),
                    Files.readAllBytes(reconstruit.toPath()));
            System.out.println("Fichier reconstruit identique à la source : " + identique);
        } finally {
            executor.shutdown();
        }
    }

    private static byte[] lireSegment(File source, long debut, long fin) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(source, "r")) {
            raf.seek(debut);
            byte[] buffer = new byte[(int) (fin - debut + 1)];
            raf.readFully(buffer);
            return buffer;
        }
    }
}
