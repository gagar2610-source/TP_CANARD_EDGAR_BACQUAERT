package Partie6;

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

		Troupe troupeDeCanards = new Troupe();
		troupeDeCanards.add(canardEnPlastique);
		troupeDeCanards.add(canardOie);
		troupeDeCanards.add(mandarin);
		troupeDeCanards.add(appelant);

		Troupe troupeDeColverts = new Troupe();
		Cancaneur colvert2 = fabriqueDeCanards.creerColvert();
		Cancaneur colvert3 = fabriqueDeCanards.creerColvert();
		troupeDeColverts.add(colvert);
		troupeDeColverts.add(colvert2);
		troupeDeColverts.add(colvert3);

		troupeDeCanards.add(troupeDeColverts);

		System.out.println("\nSimulateur de canards : Toute la troupe");
		simuler(troupeDeCanards);

		System.out.println("\nSimulateur de canards : Troupe de colverts");
		simuler(troupeDeColverts);

		System.out.println("\nSimulateur de canards : Cancanologue");
		FabriqueDeCanardsAbstraite fabrique = new FabriqueDeCanards();
		Cancaneur colvertObserve = fabrique.creerColvert();
		Cancanologue leCancanologue = new Cancanologue();
		colvertObserve.enregistrerObservateur(leCancanologue);
		simuler(colvertObserve);

		System.out.println("Nous avons compté " + CompteurDeCouacs.getCouacs() + " couacs");
	}

	public void simuler(Cancaneur canard) {
		canard.cancaner();
	}
}
