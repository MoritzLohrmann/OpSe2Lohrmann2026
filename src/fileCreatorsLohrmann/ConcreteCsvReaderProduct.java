package fileCreatorsLohrmann;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteCsvReaderProduct extends ReaderProductLohrmann {
	BufferedReader ein;

	public ConcreteCsvReaderProduct() throws IOException {
		this.ein = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		return ein.readLine().split(";");
	}

	@Override
	public void schliesseDatei() throws IOException {
		ein.close();
	}

}
