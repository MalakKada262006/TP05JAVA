package com.matrice;

public class ThreadSom extends Thread {

	int[] t = null;
	int som = 0;
	int ligne;

	public ThreadSom(int[] t, int ligne) {
		super("T-Ligne-" + ligne);
		this.t = t;
		this.ligne = ligne;
	}

	@Override
	public void run() {
		System.out.println("[START] " + getName() + " -> traite la ligne " + ligne);

		for (int i = 0; i < t.length; i++) {
			som += t[i];
			try {
				Thread.sleep((long) (Math.random() * 20));
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		System.out.println("[END] " + getName() + " -> ligne " + ligne + " somme = " + som);
	}
}