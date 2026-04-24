package arcaNoe;

public abstract class AnimaleTerrestre implements Animale {

	@Override
	public String categoria() {
		// TODO Auto-generated method stub
		return "Animale Terrestre";
	}

	@Override
	public String toString() {
		return "AnimaleTerrestre :{ Categoria : " + categoria() + "}";
	}
	
}
