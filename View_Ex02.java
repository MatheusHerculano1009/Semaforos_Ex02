package view;

import controller.Thread02;
import java.util.concurrent.Semaphore;

public class View_Ex02 {

	public static void main(String[] args) {
		
		int permissao = 1;
		Semaphore s = new Semaphore(permissao);
		for (int prato = 1; prato <= 5; prato++) {
			Thread02 t = new Thread02(prato, s);
			t.start();
		}

	}

}
