package p3Arboles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TreeTest {

	@Test
	void addNodeTree() {
		BSTree<Integer>tree=new BSTree<Integer>();
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(14));
		assertTrue(tree.addNode(2));
		assertTrue(tree.addNode(16));
		assertFalse(tree.addNode(3));
		//System.out.println(tree);
		
	}

	@Test
	void searchNodeTree() {
		BSTree<Integer>tree=new BSTree<Integer>();
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(14));
		assertTrue(tree.addNode(2));
		assertTrue(tree.addNode(16));
		
		//System.out.println(tree);
		
		assertEquals(3, tree.searchNode(3));
		assertEquals(16, tree.searchNode(16));
		
	}
	@Test
	void preOrdenTest() {
		BSTree<Integer>tree=new BSTree<Integer>();
		assertTrue(tree.addNode(6));
		assertTrue(tree.addNode(4));
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(12));
		assertTrue(tree.addNode(9));
		assertTrue(tree.addNode(15));
		assertTrue(tree.addNode(8));
		assertTrue(tree.addNode(11));
		
		//System.out.println(tree);
		
		assertEquals("6	4	3	5	12	9	8	11	15	", tree.preOrder());
		
	}
	@Test
	void postOrdenTest() {
		BSTree<Integer>tree=new BSTree<Integer>();
		assertTrue(tree.addNode(6));
		assertTrue(tree.addNode(4));
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(12));
		assertTrue(tree.addNode(9));
		assertTrue(tree.addNode(15));
		assertTrue(tree.addNode(8));
		assertTrue(tree.addNode(11));
		
		//System.out.println(tree);
		
		assertEquals("3	5	4	8	11	9	15	12	6	", tree.postOrder());
		
	}
	@Test
	void inOrderTest() {
		BSTree<Integer>tree=new BSTree<Integer>();
		assertTrue(tree.addNode(6));
		assertTrue(tree.addNode(4));
		assertTrue(tree.addNode(3));
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(12));
		assertTrue(tree.addNode(9));
		assertTrue(tree.addNode(15));
		assertTrue(tree.addNode(8));
		assertTrue(tree.addNode(11));
		
		//System.out.println(tree);
		
		assertEquals("3	4	5	6	8	9	11	12	15	", tree.inOrder());
		
		
	}
	@Test
	void removeNodeTest() {
		BSTree<Integer>tree=new BSTree<Integer>();
		assertTrue(tree.addNode(6));
		assertTrue(tree.addNode(3));
		System.out.println(tree);
		assertEquals(true, tree.removeNode(3));
		System.out.println(tree);
		
		
	}
	@Test
	void addAVLNodeConRotacionSimpleIzq() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(20));
		System.out.println(tree);
		assertTrue(tree.addNode(15));
		System.out.println(tree);
		assertTrue(tree.addNode(25));
		System.out.println(tree);
		assertTrue(tree.addNode(30));
		System.out.println(tree);
		assertTrue(tree.addNode(22));
		System.out.println(tree);
		assertTrue(tree.addNode(31));
		System.out.println(tree);
		assertTrue(tree.addNode(29));
		System.out.println(tree);
		
	}
	@Test
	void addAVLNodeAñado1Nodo() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(20));
		System.out.println(tree);
	}
	@Test
	void addAVLNodeAñado2Nodo() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(20));
		System.out.println(tree);
		assertTrue(tree.addNode(30));
		System.out.println(tree);
	}
	@Test
	void addAVLNodeConRotacionSimpleDerecha() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(50));
		//System.out.println(tree);
		assertTrue(tree.addNode(75));
		//System.out.println(tree);
		assertTrue(tree.addNode(25));
		//System.out.println(tree);
		assertTrue(tree.addNode(90));
		//System.out.println(tree);
		assertTrue(tree.addNode(10));
		//System.out.println(tree);
		assertTrue(tree.addNode(30));
		System.out.println(tree);
		assertTrue(tree.addNode(95));
		System.out.println(tree);
	}
	@Test
	void addAVLNodeConRotacionSimpleIzquierda() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(50));
		//System.out.println(tree);
		assertTrue(tree.addNode(75));
		//System.out.println(tree);
		assertTrue(tree.addNode(25));
		//System.out.println(tree);
		assertTrue(tree.addNode(10));
		assertTrue(tree.addNode(5));
		System.out.println(tree);
	}
	@Test
	void addAVLNodeConRotacionDobleIzquierda1() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(30));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(25));
     	assertTrue(tree.addNode(31));
		assertTrue(tree.addNode(26));
		assertTrue(tree.addNode(22));
		assertTrue(tree.addNode(19));
		System.out.println(tree);
	}
	
	@Test
	void addAVLNodeConRotacionDobleIzquierda2() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(50));
		assertTrue(tree.addNode(74));
		assertTrue(tree.addNode(20));
     	assertTrue(tree.addNode(14));
		assertTrue(tree.addNode(32));
		assertTrue(tree.addNode(30));
		assertTrue(tree.addNode(35));
		System.out.println(tree);
	}
	
	@Test
	void addAVLNodeConRotacionDobleDerecha1() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(50));
		assertTrue(tree.addNode(25));
		assertTrue(tree.addNode(75));
     	assertTrue(tree.addNode(30));
		assertTrue(tree.addNode(27));
		assertTrue(tree.addNode(28));
		assertTrue(tree.addNode(26));
		System.out.println(tree);
	}
	@Test
	void addAVLNodeConRotacionDobleDerecha2() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(101));
		assertTrue(tree.addNode(80));
     	assertTrue(tree.addNode(107));
		assertTrue(tree.addNode(60));
		assertTrue(tree.addNode(90));
		assertTrue(tree.addNode(106));
		System.out.println(tree);
	}
	@Test
	void pruebaNestor() {
		Integer[] nodos=new Integer[]{100,200,300,400,500,600,700,800,900,1000}; 
		AVLTree<Integer> t; 

		t = new AVLTree<Integer> (); 
		int k=1;
		
		for (int i=0; i<nodos.length;i++) { 
			assertTrue(t.addNode(nodos[i]),"Falla addNode("+nodos[i]+")");  
		} 
		
		for (int i=nodos.length-1;i>=0;i--) { 
			assertTrue(t.addNode(nodos[i]/100),"Falla addNode("+(nodos[i]/100)+")"); 
			System.out.println("Arbol:"+(k++)+"\n"+t); 
		} 
	
}
	@Test
	void removeAVLNodeSinHijos() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(101));
		System.out.println(tree);
		assertTrue(tree.removeNode(101));
		System.out.println(tree);
	}
	@Test
	void removeAVLNode1Hijos() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(10));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(5));
		assertTrue(tree.addNode(30));
		System.out.println(tree);
		assertTrue(tree.removeNode(20));
		System.out.println(tree);
	}
	@Test
	void removeAVLNode2Hijos() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(10));
		assertTrue(tree.addNode(20));
		assertTrue(tree.addNode(8));
		assertTrue(tree.addNode(30));
		assertTrue(tree.addNode(15));
		System.out.println(tree);
		assertTrue(tree.removeNode(20));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrio2Y0() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(105));
		assertTrue(tree.addNode(70));
		assertTrue(tree.addNode(104));
		assertTrue(tree.addNode(107));
		System.out.println(tree);
		assertTrue(tree.removeNode(70));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrioMenos2Y0() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(103));
		assertTrue(tree.addNode(90));
		assertTrue(tree.addNode(80));
		assertTrue(tree.addNode(95));
		System.out.println(tree);
		assertTrue(tree.removeNode(103));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrio2Y1() { 
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(105));
		assertTrue(tree.addNode(90));
		assertTrue(tree.addNode(102));
		assertTrue(tree.addNode(80));
		assertTrue(tree.addNode(107));
		assertTrue(tree.addNode(106));
		assertTrue(tree.addNode(108));
		System.out.println(tree);
		assertTrue(tree.removeNode(80));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrio2YMenos1() {
		AVLTree<Integer>tree=new AVLTree<Integer>();
		assertTrue(tree.addNode(150));
		assertTrue(tree.addNode(169));
		assertTrue(tree.addNode(147));
		assertTrue(tree.addNode(160));
		assertTrue(tree.addNode(170));
		assertTrue(tree.addNode(140));
		assertTrue(tree.addNode(148));
		assertTrue(tree.addNode(172));
		assertTrue(tree.addNode(157));
		assertTrue(tree.addNode(165));
		assertTrue(tree.addNode(130));
		assertTrue(tree.addNode(163));
		System.out.println(tree);
		assertTrue(tree.removeNode(160));
		System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrioMenos2YMenos1() { 
		 AVLTree<Integer> tree = new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(150));
		assertTrue(tree.addNode(80));
		assertTrue(tree.addNode(82));
	    assertTrue(tree.addNode(130));
	    assertTrue(tree.addNode(160));
		assertTrue(tree.addNode(60));
		assertTrue(tree.addNode(50));
		System.out.println(tree);
		assertTrue(tree.removeNode(80));
	    System.out.println(tree);
	}
	@Test
	void removeAVLNodeDesequilibrioMenos2Y1() { 
		 AVLTree<Integer> tree = new AVLTree<Integer>();
		assertTrue(tree.addNode(100));
		assertTrue(tree.addNode(130));
		assertTrue(tree.addNode(150));
		assertTrue(tree.addNode(70));
	    assertTrue(tree.addNode(60));
	    assertTrue(tree.addNode(72));
		assertTrue(tree.addNode(120));
		assertTrue(tree.addNode(114));
		System.out.println(tree);
		assertTrue(tree.removeNode(150));
	    System.out.println(tree);
	}
	
	
	
	
}
