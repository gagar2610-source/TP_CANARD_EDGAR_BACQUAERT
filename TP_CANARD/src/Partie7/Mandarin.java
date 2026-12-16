package Partie7;

public class Mandarin implements Cancaneur {
	private Observable observable;

	public Mandarin() {
		observable = new Observable(this);
	}

	public void cancaner() {
		System.out.println("Coincoin");
		notifierObservateurs();
	}

	public void enregistrerObservateur(Observateur observateur) {
		observable.enregistrerObservateur(observateur);
	}

	public void notifierObservateurs() {
		observable.notifierObservateurs();
	}

	public String toString() {
		return "Mandarin";
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}
