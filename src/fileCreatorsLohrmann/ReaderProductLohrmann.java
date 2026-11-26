package fileCreatorsLohrmann;

import java.io.IOException;

public abstract class ReaderProductLohrmann {
	public abstract String[] leseAusDatei() throws IOException;

	public abstract void schliesseDatei() throws IOException;

}
