package Partie7;

public class CompteurDeCouacs implements Cancaneur {
	private Cancaneur canard;
	private static int nombreDeCouacs;

	public CompteurDeCouacs(Cancaneur canard) {
		this.canard = canard;
	}

	public void cancaner() {
		canard.cancaner();
		nombreDeCouacs++;
	}

	public static int getCouacs() {
		return nombreDeCouacs;
	}

	public void enregistrerObservateur(Observateur observateur) {
		canard.enregistrerObservateur(observateur);
	}

	public void notifierObservateurs() {
		canard.notifierObservateurs();
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
		canard.accept(visitor);
	}
}
