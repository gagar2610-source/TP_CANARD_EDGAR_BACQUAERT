package Partie5;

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
}
