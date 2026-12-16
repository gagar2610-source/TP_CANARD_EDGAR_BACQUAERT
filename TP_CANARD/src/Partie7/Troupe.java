package Partie7;

import java.util.ArrayList;

public class Troupe implements Cancaneur {
	private ArrayList<Cancaneur> canards = new ArrayList<Cancaneur>();

	public void add(Cancaneur canard) {
		canards.add(canard);
	}

	public void cancaner() {
		for (Cancaneur canard : canards) {
			canard.cancaner();
		}
	}

	public void enregistrerObservateur(Observateur observateur) {
		for (Cancaneur canard : canards) {
			canard.enregistrerObservateur(observateur);
		}
	}

	public void notifierObservateurs() {
		// chaque canard de la troupe notifie lui-même ses observateurs
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
		for (Cancaneur canard : canards) {
			canard.accept(visitor);
		}
	}
}
