package controller;

import java.io.IOException;

public class ThreadSO extends Thread {
	private String sistemaOperacional;
	private int enderecoParaRodar;
	private static String[] endereco = {"www.uol.com.br","www.terra.com.br","www.google.com.br"};
	
	public ThreadSO(String sistemaOperacional, int enderecoParaRodar) {
		this.sistemaOperacional = sistemaOperacional;
		this.enderecoParaRodar = enderecoParaRodar;
	}
	
	@Override
	public void run() {
		pingar();
	}

	private void pingar() {
		// TODO Auto-generated method stub
		if(sistemaOperacional.contains("Linux")) {
			double tempoInicial = System.nanoTime();
			try {
				Runtime.getRuntime().exec("ping -4 -c 10 "+endereco[enderecoParaRodar]);
			} catch (IOException e) {
				String msg = e.getMessage();
				System.err.println(msg);
			}
			double tempoFinal = System.nanoTime();
			double tempoTotal = tempoFinal - tempoInicial;
			tempoTotal = tempoTotal * Math.pow(10, 9);
			
		}
		System.out.println("Windows não.");
	}
}
