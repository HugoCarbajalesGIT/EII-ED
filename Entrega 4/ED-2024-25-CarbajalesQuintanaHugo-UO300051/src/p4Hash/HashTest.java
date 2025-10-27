package p4Hash;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HashTest {

	@Test
	void addElemHash() {
		ClosedHashTable<Integer>h=new ClosedHashTable<>(3, ClosedHashTable.LINEAL);
		h.add(5);
		System.out.println(h.toString());
		h.remove(0);
		System.out.println(h.toString());
	}
//	@Test
//	void addElemTeoriaHash() {
//		ClosedHashTable<Integer>h=new ClosedHashTable<>(13, ClosedHashTable.LINEAL);
//		h.add(5);
//		h.add(8);
//		h.add(11);
//		h.add(9);
//		h.add(5);
//		h.add(7);
//		h.add(8);
//		h.add(6);
//		h.add(14);
//		
//		System.out.println(h.toString());
//	}
//	@Test
//	void addElemTeoriaHashCuadratica() {
//		ClosedHashTable<Integer>h=new ClosedHashTable<>(13, ClosedHashTable.CUADRATICA);
//		h.add(5);
//		h.add(8);
//		h.add(10);
//		h.add(8);
//		h.add(5);
//		h.add(11);
//		h.add(6);
//		h.add(7);
//		h.add(14);
//		
//		
//		
//		System.out.println(h.toString());
//	}
	@Test
	void removeElemHash() {
		ClosedHashTable<Integer>h=new ClosedHashTable<>(7, ClosedHashTable.LINEAL);
		h.add(3);
		h.add(2);
		h.add(5);
//		h.add(-8);
//		h.add(6);
//		h.add(-5);
//		h.add(3);
		
		System.out.println(h.toString());
		h.remove(3);
		h.remove(2);
//		h.remove(7);
//		
		System.out.println(h.toString());
	}
	@Test
	void dispersionNestor() {
		ClosedHashTable<Integer>h=new ClosedHashTable<>(5, 0.5,0.16,ClosedHashTable.LINEAL);
		h.add(0);
		h.add(5);
		h.add(0);
		h.add(10);
		h.add(0);
		h.add(15);

		h.remove(0);
		h.remove(10);
		h.remove(0);
		h.remove(0);
		h.remove(1);
		System.out.println(h.toString());
	}
	@Test
	void find() {
		ClosedHashTable<Integer>h=new ClosedHashTable<>(5, 0.5,0.16,ClosedHashTable.LINEAL);
		h.add(0);
		h.add(5);
		h.add(0);
		h.add(10);
		h.add(0);
		h.add(15);

		assertEquals(0,h.find(0));
		assertEquals(null,h.find(423));
			
		System.out.println(h.toString());
	}
	@Test
    void test() {
        ClosedHashTable<Integer> tabla = new ClosedHashTable<Integer>(5, 0.5,0.16,ClosedHashTable.LINEAL);//Lineal
        tabla.add(0);
        tabla.add(5);
        tabla.add(0);
        tabla.add(10);
        tabla.add(0);
        tabla.add(15);
        tabla.remove(0);
        tabla.remove(10);
        tabla.remove(0);
        tabla.remove(10);
        tabla.remove(0);
        tabla.remove(5);
        tabla.remove(0);
        tabla.remove(15);
        System.out.println(tabla.toString());
        }
	@Test
    void test2() {
        ClosedHashTable<Integer> tabla = new ClosedHashTable<Integer>(11, 0.5,0.16,ClosedHashTable.CUADRATICA);//Lineal
        tabla.add(0);
        tabla.add(11);
        tabla.add(0);
        tabla.add(22);
        tabla.add(0);
        tabla.add(33);
        tabla.add(9);
        tabla.add(20);
        tabla.add(31);
        tabla.add(42);

        tabla.remove(0);
        tabla.remove(22);
        tabla.remove(0);
        tabla.remove(22);
        tabla.remove(0);
        tabla.remove(11);
        tabla.remove(0);
        tabla.remove(33);
        tabla.remove(42);
        tabla.remove(31);
        tabla.remove(20);
        System.out.println(tabla.toString());
    }

}
