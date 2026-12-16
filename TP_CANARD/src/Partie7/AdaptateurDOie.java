package Partie7;

public class AdaptateurDOie implements Cancaneur {
	private Oie oie;
	private Observable observable;

	public AdaptateurDOie(Oie oie) {
		this.oie = oie;
		observable = new Observable(this);
	}

	public void cancaner() {
		oie.cacarder();
		notifierObservateurs();
	}

	public void enregistrerObservateur(Observateur observateur) {
		observable.enregistrerObservateur(observateur);
	}

	public void notifierObservateurs() {
		observable.notifierObservateurs();
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
	}
}
