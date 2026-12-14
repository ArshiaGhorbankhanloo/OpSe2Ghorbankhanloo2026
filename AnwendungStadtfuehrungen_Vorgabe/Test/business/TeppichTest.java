package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.Test;

class TeppichTest {
	
	//10,Esszimmerteppich,160,250,grau,blau

	@Test
	void test() {
		Teppich test=new Teppich("10", "Esszimmerteppich", 160, 250,new  String[] {"grau","blau"});
		BooleanSupplier pruefen=()-> test.getArtikelnummer().equals("10");
		assertTrue (pruefen,"Falsche Artikelnummer !");
	}
	@Test
	void testNull() {
		
		assertThrows(IllegalArgumentException.class,()->
		new Teppich("10", null, 0, 0, null)
				);
	}

}
