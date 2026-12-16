package Partie7;

public class CanardEnPlastique implements Cancaneur {
	private Observable observable;

	public CanardEnPlastique() {
		observable = new Observable(this);
	}

	public void cancaner() {
		System.out.println("Couic");
		notifierObservateurs();
	}

	public void enregistrerObservateur(Observateur observateur) {
		observable.enregistrerObservateur(observateur);
	}

	public void notifierObservateurs() {
		observable.notifierObservateurs();
	}

	public String toString() {
		return "CanardEnPlastique";
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}
