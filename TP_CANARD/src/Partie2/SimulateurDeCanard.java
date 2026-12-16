package Partie2;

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
		Cancaneur canardOie = new AdaptateurDOie(new Oie());

		System.out.println("\nSimulateur de canards");

		simuler(colvert);
		simuler(mandarin);
		simuler(appelant);
		simuler(canardEnPlastique);
		simuler(canardOie);
	}

	public void simuler(Cancaneur canard) {
		canard.cancaner();
	}
}
