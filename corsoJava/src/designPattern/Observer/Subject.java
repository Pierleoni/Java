package designPattern.Observer;
// Interfaccia dell'Osservato
public interface  Subject {
	// Metodo per aggiungere un oggetto o:Observer alla lista 
	public void attach(Observer o); 
	// metodo per eliminare un oggetto o:Observer dalla lista 
	public void detech(Observer o); 
	// metodo che notifica gli aggiornamenti all'Ossevato per ciascun oggetto o:Observer
	public void notifyObserver(); 

}
