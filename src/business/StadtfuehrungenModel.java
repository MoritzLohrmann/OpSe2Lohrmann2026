package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsLohrmann.ConcreteReaderCreator;
import fileCreatorsLohrmann.ReaderCreatorLohrmann;
import fileCreatorsLohrmann.ReaderProductLohrmann;
import ownUtil.Observable;
import ownUtil.Observer;

public class StadtfuehrungenModel implements Observable {
	private static StadtfuehrungenModel stadtfuehrungenModel;
	private Vector<Observer> observers = new Vector<Observer>();
	private ArrayList<Stadtfuehrung> stadtfuehrungen = new ArrayList<Stadtfuehrung>();

	private StadtfuehrungenModel() {
	}

	public static StadtfuehrungenModel getInstance() {
		if (stadtfuehrungenModel == null) {
			stadtfuehrungenModel = new StadtfuehrungenModel();
		}
		return stadtfuehrungenModel;

	}

	public ArrayList<Stadtfuehrung> getStadtfuehrungen() {
		return stadtfuehrungen;
	}

	public void addStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		this.stadtfuehrungen.add(stadtfuehrung);
		notifyObservers();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorLohrmann creator = new ConcreteReaderCreator();
		ReaderProductLohrmann reader = creator.factoryMethod(typ);

		String[] zeile = reader.leseAusDatei();
		this.stadtfuehrungen.add(new Stadtfuehrung(zeile[0], Integer.parseInt(zeile[1]), zeile[2],
				Float.parseFloat(zeile[3]), zeile[4].split("_")));
		reader.schliesseDatei();
		notifyObservers();
	}

	public void schreibeStadtfuehrungenInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
		for (Stadtfuehrung stadtfuehrung : this.stadtfuehrungen) {
			aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
		}
		aus.close();
	}

	@Override
	public void addObserver(Observer obs) {
		this.observers.addElement(obs);
	}

	@Override
	public void removeObserver(Observer obs) {
		this.observers.removeElement(obs);

	}

	@Override
	public void notifyObservers() {
		for (Observer observer : this.observers) {
			observer.update();
		}
	}

}
