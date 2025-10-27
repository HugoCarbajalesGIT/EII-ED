
public class Main {

	public static void main(String[] args) {
		System.out.println(TestBench.testAlgorithm("Algoritmos", "iterativeFactorial", 6));
		/**
		 * Metodo que escribe en un fichero .csv los resultados de ejecutar 
		 * el metodo que se encuentra en el cuarto campo un numero de veces.
		 */
		
		  TestBench.test("lineal.csv",5,1,11, "Algoritmos", "lineal");
		  TestBench.test("quadratic.csv",5,1,11, "Algoritmos", "quadratic");
		  TestBench.test("cubic.csv",5,1,15, "Algoritmos", "cubic");
		  TestBench.test("logarithmic.csv",5,1,15, "Algoritmos","logarithmic");
		  
		  TestBench.test("recursivePow.csv",5,1,12, "Algoritmos", "recursivePow");
		  TestBench.test("recursivePow1.csv",5,1,12, "Algoritmos", "recursivePow1");
		  TestBench.test("recursivePow2.csv",5,1,12, "Algoritmos", "recursivePow2");
		  TestBench.test("recursivePow3.csv",5,1,12, "Algoritmos", "recursivePow3");
		 		
	}

}
