package business;

import java.util.ArrayList;

public class Stadtfuehrung {
	
    private String titel;
    private int identnummer;
    private String kurzbeschreibung;
    private float startuhrzeit;
    private ArrayList<String> daten;
    
    public Stadtfuehrung(String titel, int identnummer, String kurzbeschreibung,
       	float startuhrzeit, String[] daten){
    	if (daten == null) {
    		throw new IllegalArgumentException("Darf nicht null sein");
    	}
    	this.titel = titel;
      	this.identnummer = identnummer;
       	this.kurzbeschreibung = kurzbeschreibung;
       	this.startuhrzeit = startuhrzeit;
       	this.setDatenAusStringArray(daten);
    }

	public String getTitel() {
		return titel;
	}

	public void setTitel(String titel) {
		this.titel = titel;
	}

	public int getIdentnummer() {
		return identnummer;
	}

	public void setIdentnummer(int identnummer) {
		this.identnummer = identnummer;
	}

	public String getKurzbeschreibung() {
		return kurzbeschreibung;
	}

	public void setKurzbeschreibung(String kurzbeschreibung) {
		this.kurzbeschreibung = kurzbeschreibung;
	}

	public float getStartuhrzeit() {
		return startuhrzeit;
	}

	public void setStartuhrzeit(float startuhrzeit) {
		this.startuhrzeit = startuhrzeit;
	}

	public ArrayList<String> getDaten() {
		return daten;
	}

	public void setDaten(ArrayList<String> daten) {
		this.daten = daten;
	}

	private void setDatenAusStringArray(String[] daten) {
		this.daten = new ArrayList<String>();
		for (int i = 0; i < daten.length; i++) {
			this.daten.add(daten[i]);
		}
	}
	
 	public String getDatenAlsString(char trenner) {
		String ergebnis = "";
		int i = 0;
		for(i = 0; i < this.getDaten().size() - 1; i++) {
			ergebnis = ergebnis + this.getDaten().get(i) + trenner; 
		}
		return ergebnis	+ this.getDaten().get(i);
	}
	
	public String gibStadtfuehrungZurueck(char trenner){
  		return this.getTitel() + trenner 
  			+ this.getIdentnummer() + trenner
  			+ this.getKurzbeschreibung() + trenner
  		    + this.getStartuhrzeit() + trenner + "\n"
  		    + this.getDatenAlsString(trenner) + "\n";
  	}
}

