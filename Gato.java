package zoologico;

public class Gato extends Animal {
	protected String corDoPelo; 
	
	public Gato(String nome, int idade, double peso, String corDoPelo) {
		super(nome, idade, peso);
		this.corDoPelo = corDoPelo;
	}
	
	@Override
	public void emitirSom() {
		super.emitirSom();
		System.out.println("Miau");
	}
	
	@Override
	public void comer() {
		super.comer();
		System.out.println("esta comendo");
	}

	@Override
	public void dormir() {
		super.dormir();
		System.out.println("esta dormindo");
	}
	
	@Override
	public void movimentar() {
		super.movimentar();
		System.out.println("esta se movimentando");
	}
	
	
	
	
	
	
	
	
	
}
