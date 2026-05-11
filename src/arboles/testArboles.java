package arboles;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class testArboles {
	
	private AB unAB;
	private ABB unABB, unABB2;
	
	@Before
	public void setUp() throws Exception {
//por si se quiere usar 
		unAB = new AB();
		unAB.insertar(1);
		unAB.insertar(3);
		unAB.insertar(5);
		unAB.insertar(2);
		unAB.insertar(4);
	
		unABB = new ABB();
		unABB.insertar(4);
		unABB.insertar(2);
		unABB.insertar(8);
		unABB.insertar(1);
		unABB.insertar(3);
		unABB.insertar(7);
		unABB.insertar(9);
		unABB.insertar(6);
		unABB.insertar(5);
		
	/*
	 unABB = 

	  4
	/   \
   2     8
  / \   / \
 1   3 7   9
	  /
	 6
	/
   5	
	 
	 */
		unABB2 = new ABB();
		unABB2.insertar(7);
		unABB2.insertar(5);
		unABB2.insertar(10);
		unABB2.insertar(4);
		unABB2.insertar(8);
		unABB2.insertar(22);
/*
  unABB2 = 
      7
    /   \
   5    10
  /    /  \
 4    8   22	

*/		
	}



	@Test
	public void testNodosPorNivel() {
		assertEquals(unABB.nodosPorNivel(0), "{4}");
		assertEquals(unABB.nodosPorNivel(1), "{28}");
		assertEquals(unABB.nodosPorNivel(2), "{1379}");
		assertEquals(unABB.nodosPorNivel(3), "{6}");
		assertEquals(unABB.nodosPorNivel(4), "{5}");
		assertEquals(unABB.nodosPorNivel(5), "{}");
	}
	@Test
	public void testElemsEnSubrama() {
		assertEquals(unABB.elemsEnSubrama(33), 0);
		assertEquals(unABB.elemsEnSubrama(6), 4);
		assertEquals(unABB.elemsEnSubrama(5), 5);		
		assertEquals(unABB.elemsEnSubrama(1), 3);
		assertEquals(unABB.elemsEnSubrama(4), 1);
	}
	@Test	
	public void testElemsPasandoPorRaiz() {
		assertEquals(unABB.elemsPasandoPorRaiz(6, 2), 3);
		assertEquals(unABB.elemsPasandoPorRaiz(1, 5), 5);
		assertEquals(unABB.elemsPasandoPorRaiz(2, 4), 0);
		assertEquals(unABB.elemsPasandoPorRaiz(2, 8), 1);
		assertEquals(unABB.elemsPasandoPorRaiz(4, 4), 0);
		//si estan en la misma rama tienen que pasar por la raiz
		assertEquals(unABB.elemsPasandoPorRaiz(6, 17), 0);		
	}
	@Test	
	public void testElemsEntre() {
		assertEquals(unABB.elemsEntre(10, 20),"{}");
		assertEquals(unABB.elemsEntre(1, 2),"{12}");
		assertEquals(unABB.elemsEntre(1, 3),"{123}");
		assertEquals(unABB.elemsEntre(1, 5),"{12345}");
		assertEquals(unABB.elemsEntre(1, 9),"{123456789}");
		assertEquals(unABB.elemsEntre(9, 9),"{9}");
		//arbol con elementos no todos consecutivos
		assertEquals(unABB2.elemsEntre(5, 7),"{57}");
		assertEquals(unABB2.elemsEntre(4, 22),"{45781022}");
		assertEquals(unABB2.elemsEntre(8, 22),"{81022}");
		assertEquals(unABB2.elemsEntre(5, 22),"{5781022}");
		
	}
}
