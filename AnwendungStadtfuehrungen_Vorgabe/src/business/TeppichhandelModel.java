package business;

import java.io.*;
import java.util.ArrayList;
import fileCreatorsGhorbankhanloo.*; 
import ownUtil.ObservableVonArshia;
import ownUtil.ObserverVonArshia;

public class TeppichhandelModel implements ObservableVonArshia {

	// 1. Singleton-Instanz
	private static TeppichhandelModel instance;

	private ArrayList<Teppich> teppich=new ArrayList<>();
	private ArrayList<ObserverVonArshia> observers = new ArrayList<ObserverVonArshia>();

	// 2. Privater Konstruktor (Singleton)
	private TeppichhandelModel() {
	}

	// 3. Globaler Zugriff (Singleton)
	public static TeppichhandelModel getInstance() {
		if (instance == null) {
			instance = new TeppichhandelModel();
		}
		return instance;
	}

	

	public ArrayList<Teppich> getTeppich() {
		return teppich;
	}

	public void addTeppich(Teppich teppich) {
		this.teppich.add(teppich);
		notifyObservers();
	}

	// --- Observer-Methoden ---
	@Override
	public void addObserver(ObserverVonArshia obs) {
		this.observers.add(obs);
	}

	@Override
	public void removeObserver(ObserverVonArshia obs) {
		this.observers.remove(obs);
	}

	@Override
	public void notifyObservers() {
		for (ObserverVonArshia obs : this.observers) {
			obs.update();
		}
	}

	// --- Deine bestehenden Datei-Methoden (hier notifyObservers() am Ende von leseAusDatei ergänzen!) ---
	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorGhorbankhanloo creator = new ConcreteCreator();
		if ("txt".equals(typ)) {
			creator = new ConcreteTXTcreator();
		}
		ReaderProductGhorbankhanloo reader = creator.factoryMethod();
		String[] zeile = reader.leseAusDatei();
		addTeppich(new Teppich(
				zeile[0],
				zeile[1],
				Integer.parseInt(zeile[2]),
				Integer.parseInt(zeile[3]),
				zeile[4].split("_")
			));
		reader.schliesseDatei();
		notifyObservers();
	}

	public void schreibeTeppicheInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("TeppicheAusgabe.csv", true));
		for(Teppich t:teppich) {
			aus.write(t.gibTeppichZurueck(';'));
		}
		
		aus.close();
	}
}