package zoologico;

import java.util.ArrayList;
import java.util.Scanner;

public class Zoologico {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<Animal> animais = new ArrayList<>();
		int opcao;

		do {
			System.out.println("\n--- Menu ---");
			System.out.println("1 - Cadastrar Cachorro");
			System.out.println("2 - Cadastrar Gato");
			System.out.println("3 - Cadastrar Pássaro");
			System.out.println("4 - Listar Animais e Emitir Som");
			System.out.println("0 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = scanner.nextInt();
			scanner.nextLine(); // Consumir o ENTER

			switch (opcao) {
			case 1:
				System.out.print("Nome: ");
				String nomeC = scanner.nextLine();
				System.out.print("Idade: ");
				int idadeC = scanner.nextInt();
				System.out.print("Peso: ");
				double pesoC = scanner.nextDouble();
				scanner.nextLine();
				System.out.print("Raça: ");
				String raca = scanner.nextLine();
				animais.add(new Cachorro(nomeC, idadeC, pesoC, raca));
				break;

			case 2:
				System.out.print("Nome: ");
				String nomeG = scanner.nextLine();
				System.out.print("Idade: ");
				int idadeG = scanner.nextInt();
				System.out.print("Peso: ");
				double pesoG = scanner.nextDouble();
				scanner.nextLine();
				System.out.print("Cor do pelo: ");
				String corPelo = scanner.nextLine();
				animais.add(new Gato(nomeG, idadeG, pesoG, corPelo));
				break;

			case 3:
				System.out.print("Nome: ");
				String nomeP = scanner.nextLine();
				System.out.print("Idade: ");
				int idadeP = scanner.nextInt();
				System.out.print("Peso: ");
				double pesoP = scanner.nextDouble();
				scanner.nextLine();
				System.out.print("Tipo de bico: ");
				String tipoBico = scanner.nextLine();
				animais.add(new Passaro(nomeP, idadeP, pesoP, tipoBico));
				break;

			case 4:
				for (Animal a : animais) {
					System.out.println(a.nome); 
					a.emitirSom(); 
					a.movimentar();
					a.comer();
					a.dormir();
					System.out.println();
				}
				break;

			case 0:
				System.out.println("Saindo...");
				break;

			default:
				System.out.println("Opção inválida!");
			}

		} while (opcao != 0);

		scanner.close();
	}
}
