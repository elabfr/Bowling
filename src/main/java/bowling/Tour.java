package bowling;

import java.util.ArrayList;
import java.util.List;

public class Tour {
    private final List<Integer> lancers;
    private final boolean estDernierTour;

    public Tour(boolean estDernierTour) {
        this.lancers = new ArrayList<>();
        this.estDernierTour = estDernierTour;
    }

    public void ajouterLancer(int nbQuilles) {
        if (estTermine()) {
            throw new IllegalStateException("Ce tour est terminé.");
        }
        lancers.add(nbQuilles);
    }

    public boolean estStrike() {
        return !lancers.isEmpty() && lancers.get(0) == 10;
    }

    public boolean estSpare() {
        return lancers.size() >= 2 && (lancers.get(0) + lancers.get(1) == 10) && !estStrike();
    }

    public boolean estTermine() {
        if (estDernierTour) {
            if (estStrike()) return lancers.size() >= 3;
            if (estSpare()) return lancers.size() >= 3;
            return lancers.size() >= 2;
        } else {
            return estStrike() || lancers.size() >= 2;
        }
    }

    public int getNumeroProchainLancer() {
        return estTermine() ? 0 : lancers.size() + 1;
    }

    public int getLancer(int index) {
        if (index < lancers.size()) return lancers.get(index);
        return 0;
    }

    public int scoreBrut() {
        int total = 0;
        for (int l : lancers) total += l;
        return total;
    }

    // Calcule le score complet du tour avec bonus si spare/strike
    public int scoreComplet(List<Tour> tours, int index) {
        int total = scoreBrut();
        if (estStrike()) {
            total += bonusStrike(tours, index);
        } else if (estSpare()) {
            total += bonusSpare(tours, index);
        }
        return total;
    }

    private int bonusStrike(List<Tour> tours, int index) {
        int bonus = 0;
        int lancersRequis = 2;
        int i = index + 1;
        while (lancersRequis > 0 && i < tours.size()) {
            Tour t = tours.get(i);
            for (int l : t.lancers) {
                bonus += l;
                lancersRequis--;
                if (lancersRequis == 0) break;
            }
            i++;
        }
        return bonus;
    }

    private int bonusSpare(List<Tour> tours, int index) {
        int bonus = 0;
        int i = index + 1;
        if (i < tours.size() && !tours.get(i).lancers.isEmpty()) {
            bonus = tours.get(i).lancers.get(0);
        }
        return bonus;
    }
}
