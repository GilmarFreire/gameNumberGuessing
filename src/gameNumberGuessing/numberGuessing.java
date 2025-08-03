package gameNumberGuessing;

import java.util.Random;
import java.util.Scanner;

public class numberGuessing {

	public static void main(String[] args) {
		
		Scanner inUser = new Scanner(System.in);
		Random numRandom = new Random();
		
		int numGuess = numRandom.nextInt(1, 101);
		int palpite = 0;
		int tentativas = 0;
		System.out.println("Jogo do palpite entre 1 e 100? ");
		System.out.print(" ");
		
		do {
			
			System.out.print("Digite seu palpite: ");
			palpite = inUser.nextInt();
			tentativas += 1;
			String plural = "";
			
			if(palpite == numGuess) {
				System.out.println(" ");
				System.out.println("Você acertou o palpite");
				
				if(tentativas != 1) {
					plural = "Vezes.";
				}else {
					plural = "Vez.";
				}					
				
				System.out.printf("O numero de vezes que você jogou foi " + tentativas + " " + plural);
			}
			
			else if(palpite < numGuess) {
					System.out.println("Você errou o seu palpite, tente um numero maior ");
				} else {
					System.out.println("Você errou o seu palpite, tente um numero menor ");
						}
						System.out.println("");				
						
		} while(palpite != numGuess);
				
		inUser.close();
		
	}

}
