package zoologico;

public class Cachorro extends Animal {
	protected String raca;
	
	
	public Cachorro (String nome, int idade, double peso, String raca) {
		super(nome, idade, peso); /*Super para chamar metodos ou atributos superclasse*/ 
		this.raca = raca; 
	}
	
	@Override
	public void emitirSom() {
		super.emitirSom();
		System.out.println("Au Au");
	}
	
	@Override
	public void comer() {
		super.comer();
		System.out.println("raçao");
	}

	@Override
	public void dormir() {
		super.dormir();
		System.out.println("na caminha");
	}
	
	@Override
	public void movimentar() {
		super.movimentar();
		System.out.println("pulandinho");
	} 

}
