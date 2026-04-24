package arcaNoe;

public class Canarino extends AnimaleVolatile {

	@Override
	public String verso() {
		// TODO Auto-generated method stub
		return "Chip Chip";
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Canarino: { Categoria: " + super.toString() + " ,verso:" + verso() + "}" ;
	}
	
}
