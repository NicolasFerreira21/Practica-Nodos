package arboles;

import java.awt.Point;

public class AB {
	/*IREP :
	 * - Todos los nodos del árbol son alcanzables desde la raíz.
	 * - No hay ciclos entre los nodos.
	 */
	
	protected NodoINT raiz;

	public AB() {
		this.raiz = null;
	}
	public NodoINT getRaiz() {
		return this.raiz;
		
	}
	
	public void insertar(int elem) {
		NodoINT nuevoNodo = new NodoINT(elem);

		if (this.raiz == null)
			this.raiz = nuevoNodo;
		else
			insertar(raiz, nuevoNodo);
	}

	private void insertar(NodoINT padre, NodoINT nuevoNodo) {
		if (padre.getIzq() == null)
			padre.setIzq(nuevoNodo);
		else if (padre.getDer() == null)
			padre.setDer(nuevoNodo);
		else
			// Decisión de implementación: genera el árbol a derecha
			insertar(padre.getDer(), nuevoNodo);
	}

	public NodoINT buscar(int elem) {
		return (raiz == null) ? null : buscar(this.raiz, elem);
	}

	private NodoINT buscar(NodoINT nodo, int elem){
	
		if (nodo.getInfo() == elem) 
			return nodo;
		
		else{
		
			NodoINT izq = null;
			NodoINT der = null;
			
			if (nodo.getIzq() != null)
				izq = buscar(nodo.getIzq(), elem);
		
			if (nodo.getDer() != null)
				der = buscar(nodo.getDer(), elem);

			//Decisión de implementación: si esta en ambos lados, mostramos el
			//izquierdo primero
			if (izq != null) 
				return izq;
			else 
				return der;
		}
	}
	public boolean pertenece(int elem) {
		return (raiz == null) ? false : pertenece(this.raiz, elem);
		
	}
	
	private boolean pertenece(NodoINT actual, int elem) {
		if (actual == null)
			return false;
		if (elem == actual.getInfo())
			return true;
		return pertenece(actual.getIzq(), elem) || pertenece(actual.getDer(), elem);
	}
	
	
	
	public int cantNodos(){
		return (this.raiz == null) ? 0 : cantNodos(this.raiz);
	}

	private int cantNodos(NodoINT nodo){
		int cantIzq = (nodo.getIzq() == null) ? 0 : cantNodos(nodo.getIzq()) ;
		int cantDer = (nodo.getDer() == null) ? 0 : cantNodos(nodo.getDer()) ;
		return 1 + cantIzq + cantDer;
		}
	
	
	public int altura() {
		return (this.raiz == null) ? 0 : altura(this.raiz);
	}

	private int altura(NodoINT nodo) {
		int altIzq = (nodo.getIzq() == null) ? 0 : altura(nodo.getIzq());
		int altDer = (nodo.getDer() == null) ? 0 : altura(nodo.getDer());
		
		return 1 + Math.max(altIzq, altDer);
	}

	@Override
	//imprime InOrder
	public String toString(){
		return "{"+stringInOrder(this.raiz)+"}";
	}

	private String stringInOrder(NodoINT actual) {
	String s = "";
    if (actual!= null) {
    	s = s + stringInOrder(actual.getIzq()) + actual.toString() + stringInOrder(actual.getDer());
    }
    return s;	
    }
	public int sumaInternos() {
		if (this.raiz==null) 
			return 0;
		else{
			return sumaInternos(this.raiz.getDer())+sumaInternos(this.raiz.getIzq());
		}
	}
	private int sumaInternos(NodoINT n) {
		if (n==null)
			return 0;
		if (n.getDer()!=null || n.getIzq()!=null)
			return n.getInfo()+sumaInternos(n.getDer())+sumaInternos(n.getIzq());
		else
			return 0;
	}
	public static void main(String[] args) {
		AB unAB= new AB();
		unAB.insertar(8);
		unAB.insertar(0);
		unAB.insertar(12);		
		unAB.insertar(0);
		unAB.insertar(39);
		unAB.insertar(10);
		unAB.insertar(5);
		unAB.insertar(0);
		unAB.insertar(25);
		unAB.insertar(0);
		unAB.insertar(24);
		Point p= new Point (3,4);
		Point p2=p;
		System.out.println(p==p2);
}
}