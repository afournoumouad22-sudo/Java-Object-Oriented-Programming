package TP05.Ex2;

import java.io.Serializable;

public interface GestionCarburant extends Serializable {
    double jauge();
    void consommer();
    double remplir(double quantite);
    void plein();
}
