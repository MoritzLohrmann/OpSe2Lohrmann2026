package fileCreatorsLohrmann;

import java.io.IOException;

public abstract class ReaderCreatorLohrmann {
	public abstract ReaderProductLohrmann factoryMethod(String typ) throws IOException;

}
