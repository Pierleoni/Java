package Tamagochi;

public class Tamagochi {
	private String nome; 
	private String specie; 
	private int altezza; 
	private int peso; 
	private int energia = 3;
	
	public Tamagochi(String nome, String specie) {
		
		this.nome = nome;
		this.specie = specie;
		this.altezza = 0; 
		this.peso = 0;
		
		switch (specie) {
			case "Gatto":
				this.specie = "Gatto"; 
				this.altezza = 10; 
				this.peso = 100; 
				break; 
			case "Canarino": 
				this.specie = "Canarino"; 
				this.altezza = 3; 
				this.peso = 10; 
				break; 
			case "Coniglio": 
				this.specie = "Coniglio"; 
				this.altezza = 10; 
				this.peso = 100; 
				break;
			default: 
				this.specie = "Cane"; 
				this.altezza = 20; 
				this.peso = 300; 
				break; 
				
		}
	}
	public Tamagochi(String nome) {
		
		this.nome = nome;
		this.specie = "Cane";
		this.altezza = 20; 
		this.peso = 300; 
		 
		
		
	}
	public int getAltezza() {
		return altezza;
	}
	
	
	public int getPeso() {
		return peso;
	}
	
	public int getEnergia() {
		return energia;
	}
	
	public String getNome() {
		return nome;
	}
	public String getSpecie() {
		return specie;
	} 
	
	public boolean mangia() {
		this.altezza ++; 
		this.energia++; 
		this.peso-=150;
		return true; 
		
	}
	
	public boolean dorme() {
		this.energia ++; 
		return true; 
		
	}
	
}
