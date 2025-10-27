package p4Hash;


/**
 * @author Profesores ED
 * @version 2024-25 distribuible
 *
 */
public class ClosedHashTable<T> extends AbstractHash<T> {
// IMPORTANTE
//	No cambiar el nombre ni visibilidad de los atributos protected
	
	protected HashNode<T> associativeArray[]; 

	protected int hashSize;	// tamaÃ±o de la tabla, debe ser un numero primo (B de teoria)
	protected int numElems;	// numero de elementos en la tabla en cada momento.

	public static final int LINEAL = 0;	// Tipo de exploracion en caso de colision, por defecto sera LINEAL
	public static final int CUADRATICA = 1;
	public static final int DOBLEHASH = 2;

	public double fcUp=0.5;
	public double fcDown=0.16;
	
	protected int exploracion; //exploracion que se realizara en caso de colision (LINEAL por defecto)

	/**
	 * Constructor para fijar el tamanio al numero primo >= que el parametro y el tipo de exploraciÃ³n al indicado
	 * el tipo de exploracion(LINEAL=0, CUADRATICA=1, ...), si invalido LINEAL
	 */
	@SuppressWarnings("unchecked")
	public ClosedHashTable(int tam, int expl) {
		hashSize=nextPrimeNumber(tam);// Establece un tamanio valido si tam no es primo
		
		associativeArray = (HashNode<T>[]) new HashNode[hashSize]; // Crea el array de HashNode's
		//			Completar lo que falta...
		this.exploracion=expl;
		rellenarTabla(tam);

	}

	private void rellenarTabla(int tam) {
		for(int i=0;i<tam;i++) {
			associativeArray[i]=new HashNode<T>();
		}
		
	}

	/**
	 * Constructor para fijar el tamanio al numero primo >= que el parametro
	 * Se le pasa el tamaÃ±o de la table Hash, si no es un numero primo lo ajusta al primo superior
	 * el factor de carga limite, por encima del cual hay que redispersar (directa)
	 * el factor de carga limite, por debajo del cual hay que redispersar (inversa)
	 * el tipo de exploracion(LINEAL=0, CUADRATICA=1, ...), si invalido LINEAL
	 */
	@SuppressWarnings("unchecked")
	public ClosedHashTable(int tam, double fcUP, double fcDOWN, int expl) { // Para la segunda clase
		//			Completar lo que falta...
		hashSize=nextPrimeNumber(tam);// Establece un tamanio valido si tam no es primo
		
		associativeArray = (HashNode<T>[]) new HashNode[hashSize]; // Crea el array de HashNode's
		//			Completar lo que falta...
		this.exploracion=expl;
		this.fcUp=fcUP;
		this.fcDown=fcDOWN;
		
		rellenarTabla(tam);

	}

	@Override
	public int getNumOfElems() {
		//			Completar lo que falta...
		return numElems;
	}

	@Override
	public int getSize() {
		//			Completar lo que falta...
		return hashSize;
	}

	@Override
	public boolean add(T elem) {
		if(elem==null) {
			throw new NullPointerException("Element to insert is null.");
		}
		if(numElems>=getSize()) {
			return false;
		}
		return addRecursivo(elem,0);
	}

	private boolean addRecursivo(T elem, int iteracion) {
		int nuevaPos=fExploracion(elem, iteracion);
		
		if(associativeArray[nuevaPos].getStatus()!=HashNode.LLENO) {
			associativeArray[nuevaPos].setInfo(elem);
			numElems++;
			double FC= (double)numElems/getSize();
			if(FC>=fcUp) {
				reDispersion();
			}
			return true;
		}
		return addRecursivo(elem, iteracion+1);
	}

	@Override
	public T find(T elem) {
	//			Completar lo que falta...
		T elemento=findRecursivo(elem,0);
		return elemento;
	}

	private T findRecursivo(T elem, int iteracion) {
		if(iteracion==getSize()-1) {
			return null;
		}
		int pos=fExploracion(elem, iteracion);
		if(associativeArray[pos].getStatus()==HashNode.LLENO && associativeArray[pos].getInfo().equals(elem)) {
			return elem;
		}else {
			return findRecursivo(elem, iteracion +1 );
		}
	}

	@Override
	public boolean remove(T elem) {
	//			Completar lo que falta...
		if(elem==null) {
			throw new NullPointerException("Element to remove is null.");
		}
		return removeRecursivo(elem,0);
	}

	private boolean removeRecursivo(T elem, int iteracion) {
		int nuevoPos=fExploracion(elem, iteracion);
		
		if(iteracion==getSize()-1) {
			return false;
		}
		
		if(associativeArray[nuevoPos].getStatus()==HashNode.LLENO && associativeArray[nuevoPos].getInfo().equals(elem)) {
			
			associativeArray[nuevoPos].remove();
			numElems--;
			double FC= (double)numElems/getSize();
			if(FC<fcDown) {
				inverseReDispersion();
			}
			return true;
		}
		return removeRecursivo(elem, iteracion+1);
	}

	/**
	 * Devuelve la posicion que le corresponde a la iteracion indicada en el parametro "iteracion",
	 * de la funcion de exploracion definida en la tabla (atributo exploracion), que le corresponde al elemento del parametro "elem".
	 * Notese que si la iteracion es 0, el resultado seria fHash(elem)
	 */
	protected int fExploracion(T elem, int iteracion){
		switch(exploracion) {
			case LINEAL:
				if(iteracion<getSize()) {
					return (fHash(elem)+iteracion)%getSize();
				}
			case CUADRATICA:
				if(iteracion<getSize()) {
					return (fHash(elem)+iteracion*iteracion)%getSize();
				}
			case DOBLEHASH:
				if(iteracion<getSize()) {
				 return (fHash(elem)+iteracion*h(elem)) % getSize();
				}
		}
		return -1;	
		}
	
	protected int h(T x){ 
			int R=previousPrimeNumber(getSize()-1); 
			int positiveValue=fHash(x)%R; 
			return R-positiveValue; 

		} 
	

	@SuppressWarnings("unchecked")
	protected boolean reDispersion () { // Para la segunda clase
		int nuevoTamaño=nextPrimeNumber(getSize()*2);
		
		HashNode<T>[] nuevaTabla = (HashNode<T>[]) new HashNode[nuevoTamaño] ; // Crea el array de HashNode's
		HashNode<T>[] antiguaTabla = associativeArray;
		int tamañoAntigua=getSize();
		
		this.associativeArray=nuevaTabla;
		this.numElems=0;
		this.hashSize=nuevoTamaño;
		
		rellenarTabla(nuevoTamaño);
		
		for(int i=0;i<tamañoAntigua;i++) {
			if(antiguaTabla[i].getStatus()==HashNode.LLENO){
				add(antiguaTabla[i].getInfo());
			}
		}
		
		this.hashSize=nuevoTamaño;
		//this.associativeArray=nuevaTabla;
		return true;
	}

	@SuppressWarnings("unchecked")
	protected boolean inverseReDispersion() { // Para la segunda clase
		int nuevoTamaño=previousPrimeNumber(getSize()/2);
		
		HashNode<T>[] nuevaTabla = (HashNode<T>[]) new HashNode[nuevoTamaño] ; // Crea el array de HashNode's
		HashNode<T>[] antiguaTabla = associativeArray;
		int tamañoAntigua=getSize();
		
		this.associativeArray=nuevaTabla;
		this.numElems=0;
		this.hashSize=nuevoTamaño;
		
		rellenarTabla(nuevoTamaño);
		
		for(int i=0;i<tamañoAntigua;i++) {
			if(antiguaTabla[i].getStatus()==HashNode.LLENO){
				add(antiguaTabla[i].getInfo());
			}
		}
		this.hashSize=nuevoTamaño;
		//this.associativeArray=nuevaTabla;
		return true;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString (){
		StringBuilder cadena=new StringBuilder();
		for (int i=0;i< getSize();i++){
			cadena.append(associativeArray[i]);
			cadena.append(";");
		}
		cadena.append("[Size: ");
		cadena.append(getSize());
		cadena.append(" Num.Elems.: ");
		cadena.append(getNumOfElems());
		cadena.append("]");
		return cadena.toString();
	}
}
