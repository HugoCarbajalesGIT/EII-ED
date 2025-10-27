import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.Assert;
import org.junit.jupiter.api.Test;

class GraphTest {
	
	  @Test 
	  public void testAddNode() {
      Graph<String> graph = new Graph<String>(7); 
      
      Assert.assertEquals(graph.addNode("A"),true);
	  Assert.assertEquals(graph.addNode("B"),true);
	  Assert.assertEquals(graph.addNode("C"),true);
	  Assert.assertEquals(graph.addNode("D"),true); 
	  Assert.assertEquals(4,graph.size); 
	  
	  Assert.assertEquals(graph.addNode("B"),false); //No se añade al ya existir
	  Assert.assertEquals(4,graph.size); 
	  try {
		  graph.addNode(null); //No se añade al ser el nodo null
	  }catch(NullPointerException e) {
		  Assert.assertEquals("El nodo no puede ser null",e.getMessage());
	  }
	  try {
		  graph.addNode("E"); //No se añade ya esta lleno el grafo
	  }catch(FullStructureException e) {
		  Assert.assertEquals("La estructura está llena, no se puede añadir nodos",e.getMessage());
	  }
	  System.out.println(graph.toString());
	  }
	  
	  @Test 
	  public void testGetNode() {
	  Graph<String> graph = new Graph<String>(4); 
	  
	  Assert.assertEquals(graph.addNode("A"),true);
	  Assert.assertEquals(0,graph.getNode("A"));
	  Assert.assertEquals(-1,graph.getNode("B"));
	  }
	  @Test
		public void testRemoveNode() {
			// 4 nodos
			Graph<String> graph = new Graph<String>(5);
			Assert.assertEquals(graph.addNode("A"), true);
			Assert.assertEquals(graph.addNode("B"), true);
			Assert.assertEquals(graph.addNode("C"), true);
			
			try {
				  graph.addNode(null); //No se añade al ser el nodo null
			  }catch(NullPointerException e) {
				  Assert.assertEquals("El nodo no puede ser null",e.getMessage());
			  }
			
			Assert.assertEquals(graph.removeNode("B"), true);
			Assert.assertEquals(graph.removeNode("S"), false);
			System.out.println(graph.toString());
		}
	  
	  @Test 
	  public void testExistNode() { 
	  Graph<String> graph = new Graph<String>(5); 
	  
	  Assert.assertEquals(graph.addNode("A"),true);
	  Assert.assertEquals(graph.existsNode("A"),true); //Existe el nodo
	  Assert.assertEquals(graph.existsNode("B"),false); //No existe el nodo
	  
	  System.out.println(graph.toString()); 
	  }
	  
	  @Test 
	  public void testExistEdge() { 
	  Graph<String> graph = new Graph<String>(5); 
	  
	  Assert.assertEquals(graph.addNode("A"),true);
	  Assert.assertEquals(graph.addNode("B"),true);
 
	  
	  Assert.assertEquals(graph.addEdge("A","B",5),true);
	  Assert.assertEquals(graph.existsEdge("A","B"),true);
	  
	  Assert.assertEquals(graph.existsEdge("D","J"),false); //No existe nodo
	  Assert.assertEquals(graph.existsEdge("B","A"),false); //No existe arista
	  
	  System.out.println(graph.toString()); }
	 
	@Test
	public void addEdge() {
		Graph<String> graph = new Graph<String>(4);
		
		Assert.assertEquals(graph.addNode("A"), true);
		Assert.assertEquals(graph.addNode("B"), true);
		Assert.assertEquals(graph.addNode("C"), true);
		
		try {
	          graph.addEdge("J","A",3); 
	          Assert.fail("Se esperaba una FullStructureException, pero no se lanzó.");
	      } catch (ElementNotPresentException e) {
	          Assert.assertEquals(e.getMessage(), "El nodo origen/destino no existe");
	      }
		try {
	          graph.addEdge("A","B",-2); 
	      } catch (IllegalArgumentException e) {
	          Assert.assertEquals(e.getMessage(), "El peso de la arista debe ser mayor que 0.");
	      }
		Assert.assertEquals(true, graph.addEdge("A","B",3));
		Assert.assertEquals(false, graph.addEdge("A","B",3));	
	}
	
	@Test
	public void testRemoveEdge() {
		Graph<String> graph = new Graph<String>(5);
		
		Assert.assertEquals(graph.addNode("A"), true);
		Assert.assertEquals(graph.addNode("B"), true);
		
		Assert.assertEquals(graph.addEdge("A", "B", 5), true);
		Assert.assertEquals(graph.removeEdge("A", "B"),true);
		Assert.assertEquals(graph.removeEdge("A", "B"),false); //No se elimina porque no existe arista
		try {
			  graph.removeEdge("J","A"); //No borra ya que J no existe
		  }catch(ElementNotPresentException e) {
			  Assert.assertEquals("El nodo origen/destino no existe",e.getMessage());
		  }
	}
	
	@Test
	public void testGetEdge() {
		Graph<String> graph = new Graph<String>(5);
		
		Assert.assertEquals(graph.addNode("A"), true);
		Assert.assertEquals(graph.addNode("B"), true);
		Assert.assertEquals(graph.addNode("C"), true);
		
		Assert.assertEquals(graph.addEdge("A", "B", 5.0), true);
		Assert.assertEquals(graph.getEdge("A", "B"),5.0,0.0001);
		Assert.assertEquals(graph.getEdge("A", "C"),-1,0.0001); //No se obtiene arista porque no existe arista
		try {
			  graph.getEdge("J","A"); //No obtiene arista ya que J no existe
		  }catch(ElementNotPresentException e) {
			  Assert.assertEquals("El nodo origen/destino no existe",e.getMessage());
		  }
	}
	@Test
	public void TestFloydPruebaSeminario() {
		int size=5;
		Graph<String> graph = new Graph<String>(size);
		graph.addNode("A");
		graph.addNode("B");
		graph.addNode("C");
		graph.addNode("D");
		graph.addNode("E");
		
		graph.addEdge("A", "B", 5.0);
		graph.addEdge("A", "C", 1.0);
		graph.addEdge("B", "D", 3.0);
		
		graph.addEdge("D", "E", 4.0);
		
		graph.addEdge("C", "E", 2.0);
		graph.addEdge("D", "A", 6.0);
		
		double [] [] A = new double[5][5];
		int [] [] P = new int [5][5];
		
		A[0][0]=0;
		A[0][1]=5;
		A[0][2]=1;
		A[0][3]=8;
		A[0][4]=3;
		
		A[1][0]=9;
		A[1][1]=0; 
		A[1][2]=10; 
		A[1][3]=3;
		A[1][4]=7;
		
		A[2][0]=Double.POSITIVE_INFINITY; 
		A[2][1]=Double.POSITIVE_INFINITY;
		A[2][2]=0; 
		A[2][3]=Double.POSITIVE_INFINITY;
		A[2][4]=2;
		
		A[3][0]=6;
		A[3][1]=11; 
		A[3][2]=7;
		A[3][3]=0;
		A[3][4]=4;
		
		A[4][0]=Double.POSITIVE_INFINITY;
		A[4][1]=Double.POSITIVE_INFINITY;
		A[4][2]=Double.POSITIVE_INFINITY;
		A[4][3]=Double.POSITIVE_INFINITY;
		A[4][4]=0;
		
		P[0][0]=-1;
		P[0][1]=-1;
		P[0][2]=-1;
		P[0][3]=1;
		P[0][4]=2;
		
		P[1][0]=3;
		P[1][1]=-1; 
		P[1][2]=3; 
		P[1][3]=-1;
		P[1][4]=3;
		
		P[2][0]=-1; 
		P[2][1]=-1;
		P[2][2]=-1; 
		P[2][3]=-1;
		P[2][4]=-1;
		
		P[3][0]=-1;
		P[3][1]=0; 
		P[3][2]=0;
		P[3][3]=-1;
		P[3][4]=-1;
		
		P[4][0]=-1;
		P[4][1]=-1;
		P[4][2]=-1;
		P[4][3]=-1;
		P[4][4]=-1;
		
		graph.floyd();
		Assert.assertArrayEquals(P,graph.getFloydP());
		Assert.assertArrayEquals(A,graph.getFloydA());
}
	@Test
	public void testRecorridoProfundidad(){
		int size=5;
		Graph<String> graph = new Graph<String>(size);
		graph.addNode("A");
		graph.addNode("B");
		graph.addNode("C");
		graph.addNode("D");
		graph.addNode("E");
		
		graph.addEdge("A", "B", 5.0);
		graph.addEdge("A", "C", 1.0);
		graph.addEdge("B", "D", 3.0);
		
		graph.addEdge("D", "E", 4.0);
		
		graph.addEdge("C", "E", 2.0);
		graph.addEdge("D", "A", 6.0);
     	
		Assert.assertEquals("B"+"\t"+"D"+"\t"+"A"+"\t"+"C"+"\t"+"E"+"\t", graph.recorridoProfundidad("B"));
		
		Assert.assertEquals("\t", graph.recorridoProfundidad("J"));
		
		Assert.assertEquals("E	", graph.recorridoProfundidad("E"));
	}
	
	@Test
	public void testDijkstraPruebaSeminario() {
		int size=6;
		Graph<String> graph = new Graph<String>(size);
		graph.addNode("v1");
		graph.addNode("v2");
		graph.addNode("v3");
		graph.addNode("v4");
		graph.addNode("v5");
		graph.addNode("v6");
		
		graph.addEdge("v1", "v2", 4.0);
		graph.addEdge("v1", "v3", 2.0);
		
		graph.addEdge("v2", "v4", 5.0);
		
		graph.addEdge("v3", "v2", 1.0);
		graph.addEdge("v3", "v4", 8.0);
		graph.addEdge("v3", "v5", 10.0);
		
		graph.addEdge("v4", "v6", 6.0);
		graph.addEdge("v4", "v5", 2.0);
		
		graph.addEdge("v5", "v6", 2.0);
		
		double [] D = new double[6];
		int [] P = new int [6];
		D[0]=0;
		D[1]=3;
		D[2]=2;
		D[3]=8;
		D[4]=10;
		D[5]=12;
		
		P[0]=-1;
		P[1]=2;
		P[2]=-1;
		P[3]=1;
		P[4]=3;
		P[5]=4;
		
		assertArrayEquals(D, graph.dijkstra("v1").getdDijkstra());
		int[] resultDijkstra = graph.dijkstra("v1").getpDijkstra();
		assertArrayEquals(P, resultDijkstra);
	}	
	
	@Test
	public void testPath() {
		int size=5;
		Graph<String> graph = new Graph<String>(size);
		graph.addNode("A");
		graph.addNode("B");
		graph.addNode("C");
		graph.addNode("D");
		graph.addNode("E");
		
		graph.addEdge("A", "B", 5.0);
		graph.addEdge("A", "C", 1.0);
		graph.addEdge("B", "D", 3.0);
		
		graph.addEdge("D", "E", 4.0);
		
		graph.addEdge("C", "E", 2.0);
		graph.addEdge("D", "A", 6.0);
		
		graph.floyd();
		
		String caminoCompleto="B\t(3.0)\tD\t(6.0)\tA\t(1.0)\tC";
		String caminoCorto="A\t(1.0)\tC";
		String caminoNoExisteNodo="";
		String caminoInfinito=graph.path("E", "A");
		String caminoIguales=graph.path("A", "A");
		
		Assert.assertEquals(caminoCorto, graph.path("A", "C"));
		Assert.assertEquals(caminoCompleto, graph.path("B", "C"));
		Assert.assertEquals(caminoNoExisteNodo, graph.path("K", "D"));
		Assert.assertEquals(caminoInfinito, "E"+"\t"+"(Infinity)"+"\tA");
		Assert.assertEquals(caminoIguales, "A\t");
}
}
