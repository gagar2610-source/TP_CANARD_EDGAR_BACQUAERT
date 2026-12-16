package Partie4;

public class SimulateurDeCanard {

	public static void main(String[] args) {
		SimulateurDeCanard simulateur = new SimulateurDeCanard();
		FabriqueDeCanardsAbstraite fabriqueDeCanards = new FabriqueDeComptage();
		simulateur.simuler(fabriqueDeCanards);
	}

	public void simuler(FabriqueDeCanardsAbstraite fabriqueDeCanards) {
		Cancaneur colvert = fabriqueDeCanards.creerColvert();
		Cancaneur mandarin = fabriqueDeCanards.creerMandarin();
		Cancaneur appelant = fabriqueDeCanards.creerAppelant();
		Cancaneur canardEnPlastique = fabriqueDeCanards.creerCanardEnPlastique();
		Cancaneur canardOie = new CompteurDeCouacs(new AdaptateurDOie(new Oie()));

		System.out.println("\nSimulateur de canards");

		simuler(colvert);
		simuler(mandarin);
		simuler(appelant);
		simuler(canardEnPlastique);
		simuler(canardOie);

		System.out.println("Nous avons compté " + CompteurDeCouacs.getCouacs() + " couacs");
	}

	public void simuler(Cancaneur canard) {
		canard.cancaner();
	}
}
