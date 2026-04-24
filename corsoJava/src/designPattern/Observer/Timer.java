package designPattern.Observer;

import java.util.ArrayList;
import java.util.List;

public class Timer extends Thread implements Subject {
	// lista degli studenti osservatori
	private List<Observer> observers = new ArrayList<Observer>();  
	
	// durata del test
	private int durata; 
	
	// questo attributo rappresenta lo stato dell'oggetto
	private boolean tempoScaduto = false; 
	
	public Timer(int durata) {
		this.durata = durata; 
	}
	
	
	
	
	
	public List<Observer> getObservers() {
		return observers;
	}


	public int getDurata() {
		return durata;
	}


	public boolean isTempoScaduto() {
		return tempoScaduto;
	}





	public void setTempoScaduto(boolean tempoScaduto) {
		this.tempoScaduto = tempoScaduto;
	}





	// metodo per aggiungere uno Observer(aka Studente)
	@Override
	public void attach(Observer o) {
		
		observers.add(o);
		System.out.println("Studente aggiunto, totale: " + observers.size());
		
		
	}

	// Metodo per rimuovere uno Observer(aka Studente) 
	@Override
	public void detech(Observer o) {
		observers.remove(o); 
		System.out.println("Studente rimosso");
		
	}

	@Override
	public void notifyObserver() {
		for (Observer o : observers) {
			o.update();
			
		}

	}
	
	@Override
	public void run() {
	
		try {
			System.out.println("Timer avviato! La durata è: " + getDurata() + " secondi");
			
			for (int i = durata; i >0; i--) {
				System.out.println( "Timer: " + i + " secondi rimasti");
				Thread.sleep(1000);
				
			}
			setTempoScaduto(true);
			notifyObserver();
			
			
		} catch (InterruptedException e) {
			System.out.println("Timer Interrotto!");
		}
	}

}
