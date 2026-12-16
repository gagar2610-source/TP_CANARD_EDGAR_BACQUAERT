package Partie7;

import java.util.ArrayList;
import java.util.Iterator;

public class Observable implements CouacObservable {
	private ArrayList<Observateur> observateurs = new ArrayList<Observateur>();
	private CouacObservable canard;

	public Observable(CouacObservable canard) {
		this.canard = canard;
	}

	public void enregistrerObservateur(Observateur observateur) {
		observateurs.add(observateur);
	}

	public void notifierObservateurs() {
		Iterator<Observateur> iterateur = observateurs.iterator();
		while (iterateur.hasNext()) {
			Observateur observateur = iterateur.next();
			observateur.actualiser(canard);
		}
	}
}
