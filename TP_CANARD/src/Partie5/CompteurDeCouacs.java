package Partie5;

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
}
