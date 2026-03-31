package metodos;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
	int opcao;
	
	//c = Celsius f = Fahrenheit k = Kelvin
	double c,f,k;
	Scanner insert = new Scanner(System.in);	
	
	//menu
	do {
	System.out.println("   |||Conversor de Temperatura|||\n");
	System.out.println("Qual temperatura deseja converter? \n"
			+ " (1)Celsius para Fahrenheit \n"
			+ " (2)Fahrenheit para Celsius \n"
			+ " (3)Celsius para Kelvin" + "\n" 
			+ " (4)Kelvin para Celsius\n"
			+ " (0)Sair");
	opcao= insert.nextInt();

	//Execução das operações
		switch(opcao) {
			case 1:
			System.out.println("Digite a temperatura: ");
			c = insert.nextDouble();
			System.out.println(c + "ºC para Fahrenheit: " + Conversor.CtoF(c) + "ºF\n");
			break;
			
			case 2:
			System.out.println("Digite a temperatura: ");
			f = insert.nextDouble();
			System.out.println(f + "ºF para Celsius: " + Conversor.FtoC(f) + "ºC\n");
			break;
			
			case 3:
			System.out.println("Digite a temperatura: ");
			c = insert.nextDouble();
			System.out.println(c + "ºC para Kelvin: " + Conversor.CtoK(c) + "K\n");
			break;
			
			case 4:
			System.out.println("Digite a temperatura: ");
			k = insert.nextDouble();
			System.out.println(k + "K para Celsius: " + Conversor.KtoC(k) + "ºC\n");
			break;
			case 0:
			break;
		
			default :
			System.out.println("Digite um numero válido");
		} 
	}while(opcao!=0);
		insert.close();
	}
}
