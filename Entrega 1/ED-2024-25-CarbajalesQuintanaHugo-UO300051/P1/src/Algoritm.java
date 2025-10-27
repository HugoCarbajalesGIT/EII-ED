import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Algoritm {
	/**
	 * Las pruebas que he desarrollado consisten generalmente en 3 casos diferentes:
	 * 1.Un caso base, el cual no requiere ninguna otra llamada al metodo recursivo.
	 * 2.Casos genericos, los cuales realizan llamadas al metodo recursivo un numero N de veces
	 * 3.Caso que puede producir "stack overflow".
	 */

	@Test
	void factorialRec() {
		//Caso base
		assertEquals(1,Algoritmos.recursiveFactorial(0));
		
		assertEquals(1,Algoritmos.recursiveFactorial(1));
		assertEquals(120,Algoritmos.recursiveFactorial(5));
		assertEquals(6.2270208E9,Algoritmos.recursiveFactorial(13));
	}
	@Test
	void factorialIte() {
		//Caso base
		assertEquals(1,Algoritmos.iterativeFactorial(0));
		
		assertEquals(1,Algoritmos.iterativeFactorial(1));
		assertEquals(120,Algoritmos.iterativeFactorial(5));
		assertEquals(6.2270208E9,Algoritmos.iterativeFactorial(13));
	}
	
	@Test
	void potenciaRec() {
		//Caso base
		assertEquals(1,Algoritmos.potenciaRec(3,0));
		
		assertEquals(3,Algoritmos.potenciaRec(3,1));
		assertEquals(9,Algoritmos.potenciaRec(3,2));
		assertEquals(1594323.0,Algoritmos.potenciaRec(3,13));
	}
	
	@Test
	void potenciaIte() {
		//Caso base
		assertEquals(1,Algoritmos.iterativePow(2,0));
		
		assertEquals(2,Algoritmos.iterativePow(2,1));
		assertEquals(4,Algoritmos.iterativePow(2,2));
		assertEquals(8,Algoritmos.iterativePow(2,3));
		assertEquals(8192.0,Algoritmos.iterativePow(2,13));
	}
	@Test
	void recursivePow() {
		//Caso base
		assertEquals(1,Algoritmos.recursivePow(0));
		
		assertEquals(2,Algoritmos.recursivePow(1));
		assertEquals(4,Algoritmos.recursivePow(2));
		assertEquals(8,Algoritmos.recursivePow(3));
		assertEquals(8192.0,Algoritmos.recursivePow(13));
	}
	
	@Test
	void iterativeFibonacci() {
		//Caso base
		assertEquals(0, Algoritmos.iterativeFibonacci(0));
	    
	    assertEquals(1, Algoritmos.iterativeFibonacci(1)); 
	    assertEquals(1, Algoritmos.iterativeFibonacci(2)); 
	    assertEquals(2, Algoritmos.iterativeFibonacci(3));
	    assertEquals(3, Algoritmos.iterativeFibonacci(4));
	}
	@Test
	void recursiveFibonacci() {
		//Caso base
		assertEquals(0, Algoritmos.iterativeFibonacci(0));
	    assertEquals(1, Algoritmos.iterativeFibonacci(1)); 
	    assertEquals(1, Algoritmos.iterativeFibonacci(2)); 
	    assertEquals(2, Algoritmos.iterativeFibonacci(3));
	    assertEquals(3, Algoritmos.iterativeFibonacci(4));
	}
	@Test
	void recursivePow1() {
		//Caso base
		assertEquals(1, Algoritmos.recursivePow1(0));
		
	    assertEquals(2, Algoritmos.recursivePow1(1)); 
	    assertEquals(4, Algoritmos.recursivePow1(2)); 
	    assertEquals(8, Algoritmos.recursivePow1(3));
	    
	    assertEquals(32, Algoritmos.recursivePow1(5));
	}
	@Test
	void recursivePow2() {
		//Caso base
		assertEquals(1, Algoritmos.recursivePow1(0));
		
	    assertEquals(2, Algoritmos.recursivePow1(1)); 
	    assertEquals(4, Algoritmos.recursivePow1(2)); 
	    assertEquals(16, Algoritmos.recursivePow1(4));
	    
	    assertEquals(32, Algoritmos.recursivePow1(5));
	}
	@Test
	void recursivePow3() {
		//Caso base
		assertEquals(1, Algoritmos.recursivePow1(0));
		
	    assertEquals(2, Algoritmos.recursivePow1(1)); 
	    assertEquals(4, Algoritmos.recursivePow1(2)); 
	    assertEquals(8, Algoritmos.recursivePow1(3));
	    
	    assertEquals(32, Algoritmos.recursivePow1(5));
	}
	
	

}
