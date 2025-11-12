package bowling;

import java.util.ArrayList;
import java.util.List;

public class PartieMonoJoueur {

    private final List<Tour> tours;
    private int numeroTourCourant;

    public PartieMonoJoueur() {
        this.tours = new ArrayList<>();
        this.numeroTourCourant = 1;
        tours.add(new Tour(false));
    }

    public boolean enregistreLancer(int nombreDeQuillesAbattues) {
        if (estTerminee()) throw new IllegalStateException("La partie est terminée.");
        Tour tour = tours.get(tours.size() - 1);
        tour.ajouterLancer(nombreDeQuillesAbattues);

        // Si le tour est terminé et qu'il reste moins de 10 tours, on ajoute le suivant
        if (tour.estTermine() && tours.size() < 10) {
            tours.add(new Tour(tours.size() == 9)); // dernier tour ?
            numeroTourCourant++;
        }
        return !tour.estTermine();
    }

    public int score() {
        int total = 0;
        for (int i = 0; i < tours.size(); i++) {
            total += tours.get(i).scoreComplet(tours, i);
        }
        return total;
    }

    public boolean estTerminee() {
        return tours.size() == 10 && tours.get(9).estTermine();
    }

    public int numeroTourCourant() {
        if (estTerminee()) return 0;
        return numeroTourCourant;
    }

    public int numeroProchainLancer() {
        if (estTerminee()) return 0;
        return tours.get(tours.size() - 1).getNumeroProchainLancer();
    }
}
