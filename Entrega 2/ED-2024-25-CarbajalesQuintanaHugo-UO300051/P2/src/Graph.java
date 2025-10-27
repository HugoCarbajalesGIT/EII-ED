/**
 * @author Nestor y Puerto 
 * @version 2024-25 distribuible
 */
public class Graph<T> extends GraphAbstract<T> {

	/**
	 * Constructor de la clase Graph.
	 * Se le pasa el numero maximo de nodos del grafo
	 * Se inicializan las matrices:
	 * -Weights (Matriz de pesos)
	 * -Edges (Matriz de aristas)
	 * -A (Matriz de costes de Floyd)
	 * -P (Matriz que almacena la secuencia de nodos que forman el camino en Floyd)
	 */
	public Graph(int dimension) {
		super(dimension);
		this.weights = new double[dimension][dimension];
		this.edges = new boolean[dimension][dimension];
		this.A=new double[dimension][dimension];
		this.P=new int[dimension][dimension];
	}

	/**
	 * Obtiene el indice de un nodo en el vector de nodos
	 * Se le pasa el nodo y devuelve la posicion en el vector de nodos o -1 si no existe
	 */
	protected int getNode(T node) {
		for (int i=0;i<size;i++) {
			if (nodes[i].equals(node)) {
				return i;
			}
		}
		return -1;
	}

	/**
	 * 
	 * Inserta un nuevo nodo que se le pasa como parametro.
	 * Si ya existe, no lo inserta y devuelve false. 
	 * Si recibe un nodo nulo, no lo inserta y lanza una NullPointerException
	 * Si no cabe, no lo inserta y lanza una FullStructureException.
	 * 
	 */
	public boolean addNode(T node) {
		if (node==null) {
			throw new NullPointerException("El nodo no puede ser null");
		}
		if (size==nodes.length) {
			throw new FullStructureException("La estructura está llena, no se puede añadir nodos");
		}
		if (getNode(node)!=-1) {
			return false;
		}
		this.nodes[size]=node; //Añade el nodo al array de nodos
		for (int i=0;i<=size;i++) {
			this.weights[i][size]=0; //Inicializa los pesos del nodo a 0 con respecto a los demas
			this.weights[size][i]=0;
			
			this.edges[i][size]=false; //Inicializa la arista del nodo a 0 con respecto a los demas
			this.edges[size][i]=false;
		}
		size++; //Incrementa size al añadir un nuevo nodo
		return true;
	}

	/**
	 * Si existe, borra el nodo deseado del vector de nodos asi como las aristas en
	 * las que forma parte y duvuelve true. 
	 * Si el nodo no existe devuelve false.
	 * Si recibe un nodo nulo, lanza una NullPointerException
	 * 
	 */
	public boolean removeNode(T node) {
		if (node==null) {
			throw new NullPointerException("El nodo no puede ser null");
		}
		if (!existsNode(node)) {
			return false;
		}
		
		int posBorrar=getNode(node); //Obtiene el indice del nodo a borrar
		size--; //Decrementa el numero de nodos en 1
		nodes[posBorrar]=nodes[size]; //Mueve el ultimo nodo a la posicion del nodo que se quiere borrar
		for (int i=0;i<=size;i++) {
			this.edges[i][posBorrar]=this.edges[i][size]; 
			this.edges[posBorrar][i]=this.edges[size][i];

			this.weights[i][posBorrar]=this.weights[i][size];
			this.weights[posBorrar][i]=this.weights[size][i];	
		}
		this.weights[posBorrar][posBorrar]=this.weights[size][size];  
		this.edges[posBorrar][posBorrar]=this.edges[size][size];
		
		return true;
	}

	/**
	 * Si existe devuelve true
	 * Si no existe devuelve false
	 */
	public boolean existsNode(T node) {
		return (getNode(node)!=-1);
	}

	/**
	 * Comprueba si existe una arista entre dos nodos que se pasan como parametro
	 * 
	 * Devuelve true si existe la arista entre los dos nodos que se le pasan
	 * Devuelve false si no existe la arista o no existen ambos nodos
	 */
	public boolean existsEdge(T source, T target) {
		int sourceIndex=getNode(source);
		int targetIndex=getNode(target);
		if (sourceIndex==-1 || targetIndex==-1) {
			return false;
		}
		return (this.edges[sourceIndex][targetIndex]);
	}

	/**
	 * Inserta una arista con el peso indicado (> 0) entre dos nodos, uno origen y
	 * otro destino. 
	 * Devuelve true si la inserta
	 * Devuelve falso si ya existe el arco (arista)
	 * Lanza una excepcion ElementNotPresentException si no existe el nodo origen o destino
	 * Lanza una IllegalArgumentException si el peso es invalido.
	 * 
	 */
	public boolean addEdge(T source, T target, double edgeWeight) {
		 if (edgeWeight <= 0) {
		        throw new IllegalArgumentException("El peso de la arista debe ser mayor que 0.");
		    }
		int sourceIndex=getNode(source);
		int targetIndex=getNode(target);
		
		if (sourceIndex==-1 || targetIndex==-1) {
			throw new ElementNotPresentException("El nodo origen/destino no existe");
		}
		if(existsEdge(source,target)) {
			return false;
		}
		
		this.edges[sourceIndex][targetIndex]=true;
		this.weights[sourceIndex][targetIndex]=edgeWeight;
	
		return true;
	}

	/**
	 * Borra la arista del grafo que conecta dos nodos.
	 * Si la arista existe, se borra y devuelve true.
	 * Si los nodos source o target no existen, lanza una excepcion de tipo ElementNotPresentException
	 * Si tanto source como target existen, pero la arista a eliminar no, devuelve false.
	 * 
	 */
	public boolean removeEdge(T source, T target) {
		int sourceIndex=getNode(source);
		int targetIndex=getNode(target);
		
		if (sourceIndex==-1 || targetIndex==-1) {
			throw new ElementNotPresentException("El nodo origen/destino no existe");
		}
		if (existsNode(source) && existsNode(target) && 
				this.edges[sourceIndex][targetIndex]==false) {
			return false;
		}
		if (existsEdge(source,target)) {
			this.edges[sourceIndex][targetIndex]=false;
			this.weights[sourceIndex][targetIndex]=0;
		}
		return true;
	}

	/**
	 * Devuelve el peso de la arista que conecta dos nodos.
	 * Si los nodos source o target no existen, lanza una excepcion de tipo ElementNotPresentException
	 * Si tanto source como target existen, pero la arista a eliminar no, devuelve -1
	 * 
	 */

	public double getEdge(T source, T target) {
		int sourceIndex=getNode(source);
		int targetIndex=getNode(target);
		
		if (sourceIndex==-1 || targetIndex==-1) {
			throw new ElementNotPresentException("El nodo origen/destino no existe");
		}
		if (existsNode(source) && existsNode(target) && 
				this.edges[sourceIndex][targetIndex]==false) {
			return -1;
		}
		return this.weights[sourceIndex][targetIndex];
	}

	/**
	 * Aplica el algoritmo de Floyd al grafo actual
	 * Devuelve true si lo aplica y false en caso contrario (no hay nodos en el grafo) 
	 */
	public boolean floyd() {
		//Inicializo P
		inicializeP();
		//Inicializo A
		inicializeA();
		
		for (int pivote=0;pivote<size;pivote++) {
			for (int i=0;i<size;i++) {
				for(int j=0;j<size;j++) {
					if(A[i][pivote]+A[pivote][j]<A[i][j]) {
						A[i][j]=A[i][pivote]+A[pivote][j];
						P[i][j]=pivote;
					}
				}
			}
		}
		return true;
	}

	private void inicializeA() {
		//Crea la matriz A con dimension size
		this.A=new double[size][size]; 
		for (int i=0;i<size;i++){
			for (int j=0;j<size;j++) {
				if(edges[i][j]) { //Si existe arista entre i y j
					this.A[i][j]=weights[i][j]; //A la matriz A se le añade el peso de la matriz weights
				}else if(i==j) {
					this.A[i][j]=0; //Si la posicion es la diagonal principal, lo inicializa a 0
				}else {
					this.A[i][j]=Double.POSITIVE_INFINITY; //Si no existe arista y no es la diag. principal lo inicializa a infinito
				}
			}
		}
	}

	private void inicializeP() {
		//Crea la matriz P con dimension size
		this.P=new int[size][size];
		for (int i=0;i<size;i++){
			for (int j=0;j<size;j++) {
				this.P[i][j]=-1; //Se inicializa toda a -1
			}
		}
	}
	protected double[][] getFloydA() {
		return this.A; //Devuelve la matriz A
	}
	
	protected int[][] getFloydP() {
		return this.P; //Devuelve la matriz P
	}

	/**
	 * Lanza el recorrido en profundidad de un grafo desde un nodo determinado, No
	 * necesariamente recorre todos los nodos. Al recorrer cada nodo hace un
	 * tratamiento del mismo que consiste en un concatenar el toString del nodo y un
	 * tabulador detras
	 * 
	 */
	
	public String recorridoProfundidad(T nodo) {
		boolean [] alcanzados=new boolean[size];
		if(!existsNode(nodo)) { //Si no existe nodo devuelve un tabulador
			return "\t";
		}
		this.recorrido="";
		return profundidadRecursivo(alcanzados,getNode(nodo));
	}

	/**
	 * Metodo recursivo que va calculando el recorrido en profundidad a traves de las llamadas
	 * @param alcanzados Array de booleanos que marca a true cuando los nodos son alcanzados
	 * @param IndexNodo  Posicion del nodo del que se parte en el camino
	 * @return
	 */
	private String profundidadRecursivo(boolean[] alcanzados, int IndexNodo ) {
		alcanzados[IndexNodo]=true;
		this.recorrido+=nodes[IndexNodo]+"\t";
		for(int i=0;i<size;i++) {
			if(!alcanzados[i] && existsEdge(nodes[IndexNodo], nodes[i])) {
				this.recorrido=profundidadRecursivo(alcanzados, i);
			}
		}
		return getRecorrido();
	}
	/**
	 * Metodo que devuelve el String del recorrido.
	 * @return recorrido
	 */
	private String getRecorrido() {
		return this.recorrido;
	}

	/**
	 * Indica el camino entre los nodos que se le pasan como parametros de esta
	 * forma: donde cada nodo (Origen, Destino, IntermedioN,...) se refiere al
	 * toString del nodo correspondiente
	 * Origen<tabulador>(coste0)<tabulador>Intermedio1<tabulador>(coste1)<tabulador>IntermedioN<tabulador>(costeN)<tabulador>Destino<tabulador>
	 * Si no hay camino: Origen<tabulador>(Infinity)<tabulador>Destino<tabulador>
	 * Si Origen y Destino coinciden: Origen<tabulador> 
	 * Si no existen los 2 nodos devuelve una cadena vacia
	 * 
	 */
	public String path(T origen, T destino) {
		if(!existsNode(origen) || !existsNode(destino)) {
			return "";
		}
		if(origen.equals(destino)) {
			return origen.toString()+"\t";
		}
		 if(minCostPath(origen, destino)==Double.POSITIVE_INFINITY) { 
			return origen.toString()+"\t"+"(Infinity)"+"\t"+destino.toString(); }
		  
		 return  nodes[getNode(origen)].toString()+pathRecursivo(getNode(origen), getNode(destino))+ nodes[getNode(destino)].toString();
	}
	/**
	 * Metodo recursivo que calcula el path entre dos nodos.
	 * @param origenIndex Indice del nodo desde el cual se parte
	 * @param destinoIndex Indice del nodo al que se pretende llegar
	 * @return String path
	 */
	private String pathRecursivo(int origenIndex,int destinoIndex) {
		int piv=P[origenIndex][destinoIndex];
		if(piv!=-1) {
			return pathRecursivo(origenIndex, piv) + nodes[piv].toString()+pathRecursivo(piv, destinoIndex);
		}else {
			return "\t"+"("+A[origenIndex][destinoIndex]+")"+"\t";
		}
		
	}

	/**
	 * Algoritmo de Dijkstra para encontrar el camino de coste minimo desde
	 * nodoOrigen hasta el resto de nodos
	 * Se le pasa el nodo origen como parametro
	 * Devuelve una DijkstraDataClass con los vectores D y P correspondientes si se aplica o null si no se puede aplicar
	 * 
	 */
	public DijkstraDataClass dijkstra(T nodoOrigen) {
		boolean [] nodosVisitados = new boolean[size];
		int posNodo=getNode(nodoOrigen);
		nodosVisitados[posNodo]=true; //Posicion del nodo de partida a true (Ya ha sido visitado)
		//Vector P a -1 inicializado
		double [] D = new double[size];
		int [] P = new int[size];
		
		for (int i=0;i<size;i++) {
			if (i==posNodo) {
				D[i]=0; //La diagonal se inicializa a 0
				P[i]=-1;
			}else if(existsEdge(nodes[posNodo],nodes[i])) { //Si existe arista entre el nodo de origen y otro nodo
				D[i]=getEdge(nodes[posNodo],nodes[i]); //Se coloca el peso en ese indice
				P[i]=-1;
			}
			else {
				D[i]=Double.POSITIVE_INFINITY; //Caso distinto a los demas se inicializa a infinito
				P[i]=-1;
				}
				
			}
		int pivote=getPivote(D,nodosVisitados);
		while (pivote!=-1) {
			nodosVisitados[pivote]=true;
			for (int i=0;i<size;i++) {
				if(!nodosVisitados[i] && existsEdge(nodes[pivote],nodes[i]) && (D[pivote] + weights[pivote][i]<D[i])) {
					D[i]=D[pivote] + weights[pivote][i];
					P[i]=pivote;
				}
			}
			pivote=getPivote(D, nodosVisitados);
		}
		DijkstraDataClass dj=new DijkstraDataClass(size, posNodo,D,P);
		return dj;
	}

	/**
	 * Metodo que devuelve el pivote entre dos nodos.
	 * @param d Vector de pesos de djikstra
	 * @param nodosVisitados Vector booleano de nodos visitados
	 * @return
	 */
	private int getPivote(double[] d, boolean[] nodosVisitados) {
		//devuelve pos del nodo mas barato
		//Si todos alcanzados devolver -1
		double masBarato=Double.POSITIVE_INFINITY;
		int pos=-1;
		
		for (int i=0;i<size;i++)
			if (!nodosVisitados[i] && d[i]<masBarato) {
				masBarato=d[i];
				pos=i;
			}
		return pos;
	}

	/**
	 * Devuelve el coste del camino de coste minimo entre origen y destino segun Floyd.
	 * Si los nodos source o target no existen, 
	 *        lanza una excepcion de tipo ElementNotPresentException
	 * Si no se ha aplicado Floyd, lo aplica. (OJO que este metodo SI lo invoca) 
	**/ 
	public double minCostPath(T origen, T destino) {
		if(!existsNode(origen) || !existsNode(destino)) {
			throw new ElementNotPresentException("El nodo origen/destino no existe");
		}
		if(!floyd()) {
			floyd();
		}
		return getFloydA()[getNode(origen)][getNode(destino)];
	}
}

