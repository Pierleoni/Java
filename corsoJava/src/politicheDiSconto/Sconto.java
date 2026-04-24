package politicheDiSconto;
// dichiaro interfaccia Sconto
@FunctionalInterface
public interface Sconto {
	// dichiaro metodo astratto che deve essere implementato nelle classi concrete
	public double calcolaSconto(); 
}
