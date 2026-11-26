package fileCreatorsLohrmann;

import java.io.IOException;

public class ConcreteReaderCreator extends ReaderCreatorLohrmann {

	@Override
	public ReaderProductLohrmann factoryMethod(String typ) throws IOException {
		if ("csv".equals(typ)) {
			return new ConcreteCsvReaderProduct();
		} else {
			return new ConcreteTxtReaderProduct();
		}
	}

}
