package zoologico;

public class Passaro extends Animal {
	protected String tipoBico;
	
	public Passaro(String nome, int idade, double peso, String tipoBico) {
		super(nome, idade, peso);
		this.tipoBico = tipoBico; 
	}
	
	@Override
	public void emitirSom() {
		super.emitirSom();
		System.out.println("Piuuuu");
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
		System.out.println("voando");
	}
	
	
	
	
	
}
