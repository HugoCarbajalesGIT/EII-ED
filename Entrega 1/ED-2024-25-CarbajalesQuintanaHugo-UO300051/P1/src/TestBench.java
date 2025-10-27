import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Method;
/**
 * Metodo que dados unos parametros (Nombre de la clase, nombre del metodo y veces que se ejecuta)
 * crea una instancia de los parametros introducidos y se invoca en el return
 * @author Hugo Carbajales
 *
 */
public class TestBench {
	public static Object testAlgorithm(String className, String methodName, int n){

		Object obj;
		Method method;
		try {
			obj = Class.forName(className).getDeclaredConstructor().newInstance();
			method = obj.getClass().getMethod(methodName, int.class);
			return method.invoke(obj, n);
		} catch (IllegalAccessException e) {
			System.err.println("ERROR: No se puede acceder");
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			System.err.println("ERROR:El argumento es ilegal");
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			System.err.println("ERROR: No existe este metodo");
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			System.err.println("ERROR: Clase no encontrada");
			e.printStackTrace();
		}
		catch (Exception e) {
			System.err.println("ERROR: El error es desconocido");
			e.printStackTrace();
		}
		return null;
}
	/**
	 * Metodo que dados los parametros explicados posteriormente
	 * ejecuta el metodo pasado como parametro un numero de veces y escribe
	 * los resultados en el fichero indicado.
	 * @param output		Nombre del fichero de salida
	 * @param times			Numero de veces que se ejecuta
	 * @param startN		Numero en el cual comenzara el bucle para la ejecucion
	 * @param endN			Numero en el cual finaliara el bucle para la ejecucion
	 * @param className		Nombre de la clase en la que se encuentra el metodo a ejecutar
	 * @param methodName	Nombre del metodo a ejecutar
	 */
	public static void test(String output, int times, int startN, int endN, 
			String className, String methodName){
		FileWriter file=null;
		PrintWriter pw;
		try {
			file=new FileWriter(output);
			pw=new PrintWriter(file);
		
			for(int workLoad = startN ; workLoad <= endN ; workLoad++){
					long startTime = System.currentTimeMillis();	//Almacena en la variable el t inicial
					for(int time = 0 ; time < times ; time++){					
						testAlgorithm(className,methodName,workLoad); //Llama al metodo que ejecuta el
																		//metodo introducido como param
					}
					long finalTime = System.currentTimeMillis(); //Almacena en la variable el t actual 
				   pw.println(workLoad + ";"+ ((finalTime - startTime) / times));
			}
		}catch(Exception e) {
				e.printStackTrace();
			}finally {
				try {
					if (file!=null) {
						file.close();
					};
				} catch (IOException e) {
					e.printStackTrace();
				}
			}	
	}
		
}
