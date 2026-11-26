package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsLohrmann.ConcreteReaderCreator;
import fileCreatorsLohrmann.ReaderCreatorLohrmann;
import fileCreatorsLohrmann.ReaderProductLohrmann;

public class StadtfuehrungenModel {
	private Stadtfuehrung stadtfuehrung;

	public Stadtfuehrung getStadtfuehrung() {
		return stadtfuehrung;
	}

	public void setStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		this.stadtfuehrung = stadtfuehrung;
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorLohrmann creator = new ConcreteReaderCreator();
		ReaderProductLohrmann reader = creator.factoryMethod(typ);

		String[] zeile = reader.leseAusDatei();
		this.stadtfuehrung = new Stadtfuehrung(zeile[0], Integer.parseInt(zeile[1]), zeile[2],
				Float.parseFloat(zeile[3]), zeile[4].split("_"));
		reader.schliesseDatei();
	}

	public void schreibeStadtfuehrungenInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
		aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
		aus.close();
	}

}
