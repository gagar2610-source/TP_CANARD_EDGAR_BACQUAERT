package Partie1;

public class SimulateurDeCanard {

	public static void main(String[] args) {
		SimulateurDeCanard simulateur = new SimulateurDeCanard();
		simulateur.simuler();
	}

	public void simuler() {
		Cancaneur colvert = new Colvert();
		Cancaneur mandarin = new Mandarin();
		Cancaneur appelant = new Appelant();
		Cancaneur canardEnPlastique = new CanardEnPlastique();

		System.out.println("\nSimulateur de canards");

		simuler(colvert);
		simuler(mandarin);
		simuler(appelant);
		simuler(canardEnPlastique);
	}

	public void simuler(Cancaneur canard) {
		canard.cancaner();
	}
}
