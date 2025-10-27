package p3Arboles;

/**
* @author Prodesores ED (Español)
* @version 2024-25 distribuible
*/
public class BSTree <T extends Comparable<T>> extends AbstractTree <T>{

/**
 * getter del nodo raiz del arbol
 */
protected BSTNode<T> getRoot() {
	return (BSTNode<T>)super.getRoot();
}


/**
 * Se le pasa el objeto comparable que hay que insertar
 * devuelve true si lo inserta
 * Si ya existe, no lo inserta y devuelve false (implementado mas tarde). 
 * Si recibe un nodo nulo, no lo inserta y lanza una NullPointerException
 */
public boolean addNode(T node) {
	if(node==null) {
		throw new NullPointerException("El nodo no puede ser null");
	}
	try{
		setRoot(addRecursivo(node,getRoot()));
		return true;
	}catch(RuntimeException e) {
		return false;
	}
}




private BSTNode<T> addRecursivo(T actual, BSTNode<T> nodo) {
	if(nodo==null) {
		return new BSTNode<T>(actual);
	}
	 if(actual.compareTo(nodo.getInfo())<0) {
		nodo.setLeft(addRecursivo(actual,nodo.getLeft()));
	 }
	if(actual.compareTo(nodo.getInfo())>0) {
		nodo.setRight(addRecursivo(actual, nodo.getRight()));
	}
	if(actual.compareTo(nodo.getInfo())==0) {
		throw new RuntimeException("Los nodos son iguales");
	}
	return nodo;
}


/**
* Se le pasa un objeto comparable que se busca
* Devuelve el objeto encontrado que cumple que es "equals" con el
* buscado, null si no lo encuentra por cualquier motivo
*/
public T searchNode(T node) {
	return searchNodeRecursivo(node,getRoot());
}


private T searchNodeRecursivo(T actual, BSTNode<T> nodo) {
	if(actual.equals(nodo.getInfo())) {
		return nodo.getInfo();
	}
	if(actual.compareTo(nodo.getInfo())<0) {
		return searchNodeRecursivo(actual,nodo.getLeft());
	 }
	if(actual.compareTo(nodo.getInfo())>0) {
		 return searchNodeRecursivo(actual,nodo.getRight());
	}
	return null;
}


/**
* Genera un String con el recorrido en pre-orden (izquierda-derecha)
* (toString de los nodos con un tabulador detras de cada nodo)
*/
public String preOrder() {
	return preOrderRecursivo(getRoot());
}


private String preOrderRecursivo(BSTNode<T> root) {
	if(root==null) {
		return "";
	}
	String camino=root.toString()+"\t";
	camino+=preOrderRecursivo(root.getLeft());
	camino+=preOrderRecursivo(root.getRight());
	return camino;
}

/**
* Genera un String con el recorrido en post-orden (izquierda-derecha)
* (toString de los nodos con un tabulador detras de cada nodo)
*/
public String postOrder() {
	return postOrderRecursivo(getRoot());
}

private String postOrderRecursivo(BSTNode<T> root) {
	if(root==null) {
		return "";
	}
	String camino="";
	camino+=postOrderRecursivo(root.getLeft());
	camino+=postOrderRecursivo(root.getRight());
	camino+=root.toString()+"\t";
	return camino;
	

}


/**
* Genera un String con el recorrido en in-orden (izquierda-derecha)
* (toString de los nodos con un tabulador detras de cada nodo)
*/
public String inOrder() {
	return inOrderRecursivo(getRoot());
}


private String inOrderRecursivo(BSTNode<T> root) {
	if(root==null) {
		return "";
	}
	String camino="";
	camino+=inOrderRecursivo(root.getLeft());
	camino+=root.toString()+"\t";
	camino+=inOrderRecursivo(root.getRight());
	return camino;
	
}


/**
* Se le pasa el objeto que se quiere borrar que coincida con equals
* Si recibe un nodo nulo, lanza una NullPointerException
* Devuelve true si lo ha borrado, false caso contrario
*/
public boolean removeNode (T node) {
	if(node==null) {
		throw new NullPointerException("Element to remove is null.");
	}
	try {
        setRoot(removeNodeRecursivo(node, getRoot()));
        return true; 
    } catch (RuntimeException e) {
        return false; 
    }
}


private BSTNode<T> removeNodeRecursivo(T node, BSTNode<T> root) {
	if(root==null) {
		throw new NullPointerException("Element to remove is null.");
	}else {
		if(node.compareTo(root.getInfo())<0) {
			root.setLeft(removeNodeRecursivo(node, root.getLeft()));
		}
		if(node.compareTo(root.getInfo())>0) {
			root.setRight(removeNodeRecursivo(node, root.getRight()));
		}else {
			//Nodo no tiene hijos
			if(root.getLeft()==null && root.getRight()==null && node.equals(root.getInfo())) {
				return null;
			} else {
		        // Encontramos el nodo a eliminar
		        // El nodo no tiene hijos
		        if (root.getLeft() == null && root.getRight() == null) {
		            return null;
		        }
		        //El nodo tiene un solo hijo (derecho o izquierdo)
		        else if (root.getLeft() == null) {
		            return root.getRight();
		        } else if (root.getRight() == null) {
		            return root.getLeft();
		        }
		        //El nodo tiene dos hijos
		        else {
		        	T mayorMenores=getMax(root.getLeft());
		        	root.setInfo(mayorMenores);
		        	root.setLeft(removeNodeRecursivo(mayorMenores, root.getLeft()));
				
			}
			}
		}	
	return root;
}
}

/**
 * Se le pasa el nodo desequilibrado y calcula el nodo mayor de sus menores 
 * @param theRoot
 * @return el nodo mayor de los menores del parametro pasado
 */
public T getMax(BSTNode<T> theRoot) {
 if (theRoot == null) {
	 return null;
 }else
	 return getMaxRec(theRoot);
 }

 private T getMaxRec(BSTNode<T> theRoot) {
	 if (theRoot.getRight () == null){
		 return theRoot.getInfo();
	 }else
		 return getMaxRec(theRoot.getRight());
 }
}
 