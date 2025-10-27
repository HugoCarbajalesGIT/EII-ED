
public class Algoritmos {
	
	private static final long SLEEP_TIME = 250;
	/**
	 * Metodo que de manera recursiva realiza la operacion matematica 
	 * de factorial
	 * @param n		Numero del cual se quiere el factorial
	 * @return		Factorial calculado
	 */
	public static double recursiveFactorial(int n) {
		if (n==0) {
			return 1;
		}
		return n*recursiveFactorial(n-1);
	}
	/**
	 * Metodo que realiza de forma iterativa la operacion
	 * matematica del factorial
	 * @param n		Numero del que se quiere calcular el factorial
	 * @return		Factorial calculado
	 */
	public static double iterativeFactorial(int n) {
		double factorial=1;
		for (int i=1;i<n+1;i++) {
			factorial*=i;
		}
		return factorial;
	}
	/**
	 * Metodo que calcula de forma recursiva 
	 * la potencia de un numero
	 * @param base			Base de la potencia
	 * @param exponente		Exponente de la potencia
	 * @return				Potencia calculada
	 */
	public static double potenciaRec(int base,int exponente) {
		if (exponente==0) {
			return 1;
		}
		return base*(potenciaRec(base, exponente-1));
	}
	/**
	 * Metodo que calcula de forma iterativa la 
	 * potencia de un numero
	 * @param base		Base de la potencia
	 * @param exp		Exponente de la potencia
	 * @return			Potencia calculada
	 */
	public static double iterativePow(int base,int exp) {
		double potencia=1;
		for (int i=0;i<exp;i++) {
			potencia*=base;
		}
		return potencia;
	}
	/**
	 * Metodo que calcula de forma iterativa la 
	 * sucesion de Fibonacci
	 * @param n		Umbral de Fibonacci
	 * @return		Fibonacci calculado
	 */
	 public static int iterativeFibonacci(int n) {
	        if (n <= 1) {
	            return n;
	        }
	        int num1 = 0;
	        int num2 = 1;
	        int var;
	        for (int i = 2; i <= n; i++) {
	        	var = num1 + num2;
	            num1 = num2;
	            num2 = var;
	        }
	        return num2;
	    }
	 /**
		 * Metodo que calcula de forma recursiva la 
		 * sucesion de Fibonacci
		 * @param n		Umbral de Fibonacci
		 * @return		Fibonacci calculado
		 */
	 public static int recursiveFibonacci(int n) {
		 if (n<=1) {
			 return n;
		 }
		 return recursiveFibonacci(n-1)+recursiveFibonacci(n-2);
	 }
	 /**
	  * Metodo que contiene un bucle para calcular
	  * cuanto tiempo tardará en ejecutarse (Complejidad O(n))
	  * llamando a la funcion doNothing()
	  * @param n		Veces que se ejecuta
	  */
	 public static void lineal(int n) {
		 for (int i=0;i<n;i++) { 
			 try {
				doNothing();
			} catch (InterruptedException e) {
				System.err.print("Se ha interrumpido el proceso");
				e.printStackTrace();
			}
			 
		 }
	 }
	 
	 /**
	  * Metodo que contiene dos bucles anidados para calcular
	  * cuanto tiempo tardará en ejecutarse (Complejidad O(n^2))
	  * llamando a la funcion doNothing()
	  * @param n		Veces que se ejecuta
	  */
	 public static void quadratic(int n) {
		 for (int i=0;i<n;i++) {
			 for (int j=0;j<n;j++) {
				 try {
					 doNothing();
				} catch (InterruptedException e) {
					System.err.print("Se ha interrumpido el proceso");
					e.printStackTrace();
					}
			 } 
		 }
	 }
	 /**
	  * Metodo que contiene tres bucles anidados para calcular
	  * cuanto tiempo tardará en ejecutarse (Complejidad O(n^3))
	  * llamando a la funcion doNothing()
	  * @param n		Veces que se ejecuta
	  */
	 public static void cubic(int n) {
		 for (int i=0;i<n;i++) {
			 for (int j=0;j<n;j++) {
				 for (int z=0;z<n;z++) {
					 try {
						doNothing();
					} catch (InterruptedException e) {
						System.err.print("Se ha interrumpido el proceso");
						e.printStackTrace();
						}
				 } 
			 } 
		 }
	 }
	 /**
	  * Metodo que contiene un bucle para calcular
	  * cuanto tiempo tardará en ejecutarse (Complejidad O(log n))
	  * llamando a la funcion doNothing()
	  * @param n		Veces que se ejecuta
	  */
	 public static void logarithmic(int n){
	 		for(int i=1; i<= n ;i *=2) {
	 			try {
					doNothing();
				} catch (InterruptedException e) {
					System.err.print("Se ha interrumpido el proceso");
					e.printStackTrace();
					}
	 		}
	 	}
	 /**
	  * Metodo que contiene un hilo con un determinado
	  * sleep time que sera utilizado para la ayuda de medir tiempos
	  * en otras funciones
	  * @throws InterruptedException
	  */
	 private static void doNothing() throws InterruptedException{

	 		Thread.sleep(SLEEP_TIME);
	 }	
	 
	 /**
	  * Metodo que calcula la potencia de 2 de un expotente dado
	  * y que llama a la funcion doNothing() para la ayuda de medir
	  * cuanto tarda en ejecutarse
	  * @param exp		Exponente a calcular
	  * @return			Valor de la operacion
	  */
	 public static double recursivePow(int exp) {
		 try {
				doNothing();
			} catch (InterruptedException e) {
				System.err.print("Se ha interrumpido el proceso");
				e.printStackTrace();
				}
			if (exp==0) {
				return 1;
			}
			return 2*recursivePow(exp-1);
		}
	 /**
	  * Metodo que calcula la potencia de 2 de un expotente dado
	  * y que llama a la funcion doNothing() para la ayuda de medir
	  * cuanto tarda en ejecutarse
	  * @param exp		Exponente a calcular
	  * @return			Valor de la operacion
	  */
	 public static long recursivePow1(int exponent)	{
		 try {
				doNothing();
			} catch (InterruptedException e) {
				System.err.print("Se ha interrumpido el proceso");
				e.printStackTrace();
				}
			if(exponent == 0)
				return 1;		     
			return recursivePow1(exponent-1) + recursivePow1(exponent-1);	
		}
	 /**
	  * Metodo que calcula la potencia de 2 de un expotente dado
	  * y que llama a la funcion doNothing() para la ayuda de medir
	  * cuanto tarda en ejecutarse
	  * @param exp		Exponente a calcular
	  * @return			Valor de la operacion
	  */
	public static long recursivePow2(int exponent) {
		try {
			doNothing();
		} catch (InterruptedException e) {
			System.err.print("Se ha interrumpido el proceso");
			e.printStackTrace();
			}
		
		if(exponent == 0) 	return 1;
		if (exponent % 2 == 0)
			return (recursivePow2(exponent/2) * recursivePow2(exponent/2));
		else
			return (recursivePow2(exponent/2) * recursivePow2(exponent/2) * 2);
		}
	/**
	  * Metodo que calcula la potencia de 2 de un expotente dado
	  * y que llama a la funcion doNothing() para la ayuda de medir
	  * cuanto tarda en ejecutarse
	  * @param exp		Exponente a calcular
	  * @return			Valor de la operacion
	  */
	public static long recursivePow3(int exponent) {
		try {
			doNothing();
		} catch (InterruptedException e) {
			System.err.print("Se ha interrumpido el proceso");
			e.printStackTrace();
			}
		
		if(exponent == 0) 	return 1;
		long result = recursivePow3(exponent/2); 
		if (exponent % 2 == 0) 	return (result * result);
		else 	return (result * result * 2);
	}
}