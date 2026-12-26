package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class StadtfuehrungenTest {

	@Test
	void testKonstruktor() {
		Stadtfuehrung stadtfuehrung = new Stadtfuehrung("Staten", 32, "gang zu Statuen der Innenstadt", 12f, "20270101_20270102_20270103".split("_"));
		BooleanSupplier titelGesetzt = () -> stadtfuehrung.getTitel().equals("Staten");
		assertTrue(titelGesetzt);
	}
	
	@Test
	void testKonstruktorOhneDaten() {
		assertThrows(IllegalArgumentException.class, () -> new Stadtfuehrung("Staten", 32, "Gang zu Statuen der Innenstadt", 12f, null));
	}
}
