package zoologico;

public class Animal {
	
	protected String nome;
	protected int idade;
	protected double peso;
	
	public Animal(String nome, int idade, double peso) {
		this.nome = nome; 
		this.idade = idade;
		this.peso = peso;
	}	
	
	public void emitirSom() {
		System.out.println("Faz o som: ");
	}
	
	public void comer() {
		System.out.println(nome + "esta comendo: ");
	}
	
	public void dormir() {
		System.out.println(nome + "esta dormindo: ");
	}
	
	public void movimentar() {
		System.out.println(nome + "esta se movimentando: ");
	}
	
}
