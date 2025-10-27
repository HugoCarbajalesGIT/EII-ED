package p3Arboles;

/** 
* Clase derivada de BSTree añadiendo funcionalidad de AVL 
* @author Profesores ED (Español) 
* @version 2024-25 distribuible 
*/ 
public class AVLTree <T extends Comparable<T> >extends BSTree <T>{ 
 
/** 
* Constructor  
*/ 
public AVLTree() {
	super();
} 
 
 
/* (non-Javadoc) 
* @see BSTree#addNode(java.lang.Comparable) 
* Redefine inserción para funcionalidad AVL 
*/ 
public boolean addNode (T node){
	if(node==null) {
		throw new NullPointerException("Element to insert is null.");
	}
	try{
		setRoot(addAvlRecursivo(node,(AVLNode<T>)getRoot()));
		return true;
	}catch(RuntimeException e) {
		return false;
	}
} 
 
 
private AVLNode<T> addAvlRecursivo(T node, AVLNode<T> root) {
	if(root==null) {
		return new AVLNode<T>(node);
	}else {
		if(node.compareTo(root.getInfo())>0) {
			root.setRight(addAvlRecursivo(node, root.getRight()));
		}else if(node.compareTo(root.getInfo())<0){
			root.setLeft(addAvlRecursivo(node, root.getLeft()));
		}else {
			throw new RuntimeException("Los nodos son iguales");
		}
	}
	return updateAndBalanceIfNecesary(root);
}


/** 
* se le pasa el arbol que se quiere actualizar Height, BF  
*      y balancear si fuese necesario 
* y devuelve la raiz del arbol por si ha cambiado 
*/ 
private AVLNode<T> updateAndBalanceIfNecesary (AVLNode<T> root){
	root.updateHeight();
	if(root.getBF()==2) {
		if(root.getRight().getBF()==1 || root.getRight().getBF()==0) {
			root=singleRightRotation(root);
		}
		if(root.getRight().getBF()==-1) {
			root=doubleRightRotation(root);
		}
	}else if(root.getBF()==-2) {
		if(root.getLeft().getBF()==-1 || root.getLeft().getBF()==0) {
			root=singleLeftRotation(root);
		}
		if(root.getLeft().getBF()==1) {
			root=doubleLeftRotation(root);
		}
	}
	return root;
} 
 
 
/** 
* Se le pasa la raiz del arbol a balancear con rotacion simple 
* devuelve la raiz del nuevo arbol que ha cambiado 
*/ 
private AVLNode<T> singleRightRotation (AVLNode<T> root ){
	AVLNode<T> aux=root.getRight(); //Guardo la raiz
	root.setRight(aux.getLeft());
	aux.setLeft(root);
	root.updateHeight();
	aux.updateHeight();
	return aux;
	
} 
 
 
/** 
* Se le pasa la raiz del arbol a balancear con rotacion doble 
* devuelve la raiz del nuevo arbol que ha cambiado 
*/ 
private AVLNode<T> doubleLeftRotation(AVLNode<T> root) {
	AVLNode<T>aux=root.getLeft().getRight();
	
	root.getLeft().setRight(aux.getLeft());
	aux.setLeft(root.getLeft());
	root.setLeft(aux.getRight());
	aux.setRight(root);

	aux.getLeft().updateHeight();
	aux.getRight().updateHeight();
	aux.updateHeight();
	
	return aux;
} 
 
 
/** 
* Se le pasa la raiz del arbol a balancear con rotacion simple 
* devuelve la raiz del nuevo arbol que ha cambiado 
*/ 
private AVLNode<T> singleLeftRotation (AVLNode<T> root ){
	AVLNode<T> aux=root.getLeft(); //Guardo la raiz
	root.setLeft(aux.getRight());
	aux.setRight(root);
	root.updateHeight();
	aux.updateHeight();
	return aux;
}
 
 
/** 
//* Se le pasa la raiz del arbol a balancear con rotacion doble 
//* Devuelve la raiz del nuevo arbol que ha cambiado 
//*/ 
private AVLNode<T> doubleRightRotation(AVLNode<T> root) {
	AVLNode<T>aux=root.getRight().getLeft();
	
	root.getRight().setLeft(aux.getRight());
	aux.setRight(root.getRight());
	root.setRight(aux.getLeft());
	aux.setLeft(root);
	
	aux.getLeft().updateHeight();
	aux.getRight().updateHeight();
	aux.updateHeight();
	return aux;
	
} 
 
 
/* (non-Javadoc) 
* @see BSTree#removeNode(java.lang.Comparable) 
* Redefinición para incluir características AVL 
*/ 
public boolean removeNode (T node){
	if(node==null) {
		throw new NullPointerException("Element to remove is null.");
	}
	try {
		setRoot(removeNodeRecursivoAVL(node,(AVLNode<T>) getRoot()));
        return true; 
    } catch (NullPointerException e) {
        return false; 
    }
	
	
}


private AVLNode<T> removeNodeRecursivoAVL(T node, AVLNode<T> root) {
	if(root==null) {
		throw new NullPointerException("Element to insert is null");
	}else {
		if(node.compareTo(root.getInfo())>0) {
			root.setRight(removeNodeRecursivoAVL(node, root.getRight()));
		}else if(node.compareTo(root.getInfo())<0) {
			root.setLeft(removeNodeRecursivoAVL(node, root.getLeft()));
		}else { //Lo ha encontrado
			if(root.getLeft()==null && root.getRight()==null) { //Si no tiene hijos
				return null;
			}else if(root.getRight()!=null && root.getLeft()==null) { //Solo tiene hijo derecho
				return root.getRight();
			}else if(root.getLeft()!=null && root.getRight()==null) {
				return root.getLeft();
			}//El nodo tiene dos hijos
	        else {
	        	T mayorMenores=getMax(root.getLeft());
	        	root.setInfo(mayorMenores);
	        	root.setLeft(removeNodeRecursivoAVL(mayorMenores, root.getLeft()));
			
		}
		}
	}
	return updateAndBalanceIfNecesary(root);
}
 
} 
