package controller;

import java.awt.print.Printable;
import java.util.concurrent.Semaphore;

public class Thread02 extends Thread {

	private int prato;
	private String nome;
	private Semaphore s;

	public Thread02(int prato, Semaphore s) {
		this.prato = prato;
		this.s = s;
	}

	public void run() {
		Cozimento();
		
		try {
			s.acquire();
			System.out.println(nome+ " iniciou a entrega.");
			Entrega();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println(nome+ " finalizou a entrega.");
			s.release();

		}
	}

	private void Cozimento() {
		int inicio, fim;
		if (prato % 2 != 0) {
			nome = "Sopa de Cebola";
			inicio = 500;
			fim = 800;
		} else {
			nome = "Lasanha a Bolonhesa";
			inicio = 600;
			fim = 1200;
		}
		System.out.println(nome + " INICIOU o cozimento.");
		int tempo = (int) (Math.random() * (fim - inicio + 1)) + inicio;
		int tempoPassado = 0;
		try {
			while (tempoPassado < tempo) {
					Thread.sleep(100);
					tempoPassado += 100;
					int perc = (tempoPassado * 100) / tempo;
					System.out.println(perc+ "% do progresso em " +nome);
			}
		} catch (Exception e) {
				e.printStackTrace();
		}
		System.out.println(nome+ " esta PRONTO.");
	}
	
	private void Entrega() {
		try{
			sleep(500);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
