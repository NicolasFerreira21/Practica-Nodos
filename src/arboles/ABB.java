package arboles;

public class ABB extends AB {  // usamos herencia para mostrar un ejemplo 
	
	/*IREP : Es un AB y además para todo nodo N del árbol se cumple:
	 * 	- Todos los valores de los nodos no null que cuelgan de N.getIzq() son menores o iguales que N.getInfo()
	 * 	- Todos los valores de los nodos no null que cuelgan de N.getDer() son mayores que N.getInfo()
	*/

	public ABB() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void insertar(int elem) {
		this.raiz = insertarABB(this.raiz, elem);
	}

	private NodoINT insertarABB(NodoINT actual, int elem){
	
		if (actual == null)
			return new NodoINT(elem);
	
		if (elem < actual.getInfo())
			actual.setIzq(insertarABB(actual.getIzq(), elem));
	
		else if (elem > actual.getInfo())
			actual.setDer(insertarABB(actual.getDer(), elem));
	
		return actual;
	}
	@Override
	public boolean pertenece(int elem) {
		return (raiz == null) ? false : perteneceABB(this.raiz, elem);
		
	}
	
	private boolean perteneceABB(NodoINT actual, int elem) {
		if (actual == null)
			return false;
		if (elem < actual.getInfo())
			return perteneceABB(actual.getIzq(), elem);
		if (elem > actual.getInfo())
			return perteneceABB(actual.getDer(), elem);

		return (actual.getInfo()==elem);
	}
	
	
	@Override
	public NodoINT buscar(int elem) {
		return buscarABB(this.raiz, elem);
	}

	private NodoINT buscarABB(NodoINT actual, int elem) {
		if(actual == null)
			return null;
		if(actual.getInfo()<=elem)
			return buscarABB(actual.getIzq(), elem);
		if(actual.getInfo()>elem)
			return buscarABB(actual.getDer(), elem);
		return actual;	
	
	}
///////////////// HACER
	
	// dado un valor devuelve la cantidad de elementos de la subrama a la que pertenece
	// o 0 en caso contrario
	public int elemsEnSubrama(int elem) {
		return (this.raiz==null || !this.pertenece(elem)) ? 0 : elemsEnSubrama(elem, this.raiz);
	}
	private int elemsEnSubrama(int elem, NodoINT n) {
		if (n==null)
			return 0;
		if (n.getInfo()<elem)
			return 1+elemsEnSubrama(elem, n.getDer());
		if (n.getInfo()>elem)
			return 1+elemsEnSubrama(elem, n.getIzq());
		else
			return 1;
	}
	
	// devuelve un string con los nodos por nivel entre corchetes, o {} si no corresponde el nivel, por ej
	// unABB.nodosPorNivel(2) = {1379}
	// unABB.nodosPorNivel(100) = {}
	public String nodosPorNivel(int nivel) {
		return (this.raiz==null) ? "{}" : "{"+nodosPorNivel(nivel, 0,this.raiz)+"}";
	}
	
	private String nodosPorNivel(int nivel, int nivActual, NodoINT n) {
		if (nivel==nivActual) {
			if (n==null) {
				return "";
			}
			else
				return ""+n.getInfo()+"";
		}
		else {
			if (n==null)
				return "";
			else
				return nodosPorNivel(nivel, nivActual+1, n.getIzq())+nodosPorNivel(nivel, nivActual+1,n.getDer());
		}
	}


	// Dados dos elementos devuelve la cantidad de nodos del camino de ir de un elemento hasta la raíz
	// y de ahí al otro elemento, si alguno de los elementos no pertenece devuelve 0
	// si elem1==elem2 devuelvan 0
	public int elemsPasandoPorRaiz(int elem1, int elem2) {
		return (this.raiz==null || this.pertenece(elem1)==false || this.pertenece(elem2)==false
				|| elem2==elem1) ? 0 
				: elemsPasandoPorRaiz(elem1, this.raiz)+elemsPasandoPorRaiz(elem2, this.raiz)-1;
	}
	private int elemsPasandoPorRaiz(int elem, NodoINT n) {
		if (n==null)
			return 0;
		else {
			if (n.getInfo()==elem)
				return 0;
			if (n.getInfo()>elem)
				return 1+elemsPasandoPorRaiz(elem, n.getIzq());
			else
				return 1+elemsPasandoPorRaiz(elem, n.getDer());
			}
		
	}

	// Dados dos elementos devuelve los valores de los nodos que hay entre ellos (incluidos los bordes) o {}
	// si alguno no pertenece
	// x ej 
	// unABB.elemsEntre(1, 5) = {12345}
	public String elemsEntre(int elem1, int elem2) {
		return (this.raiz==null || !this.pertenece(elem1) || !this.pertenece(elem2)) ? "{}" : 
					"{"+elemsEntre(elem1, elem2, this.raiz)+"}";
	}
	private String elemsEntre(int elem1, int elem2, NodoINT n) {
		if (n==null)
			return "";
		else if (n.getInfo()>=elem1 && n.getInfo()<=elem2)
			return ""+n.getInfo()+
					elemsEntre(elem1, elem2, n.getDer())+elemsEntre(elem1, elem2, n.getIzq());
		else
			return elemsEntre(elem1, elem2, n.getDer())+elemsEntre(elem1, elem2, n.getIzq());
	}
	public boolean esABB() {
		if (this.raiz==null)
			return false;
		else
			return (esABB(this.raiz));
	}
	private boolean esABB(NodoINT n) {
		if(n!=null) {
			if (n.getIzq().getInfo()>n.getInfo() || n.getDer().getInfo()<n.getInfo())
				return false;
			else
				return true && esABB(n.getDer())&& esABB(n.getIzq());
		}
		return true;
	}
		public static void main(String[] args) {
		ABB unABB = new ABB();
		unABB.insertar(18);
		unABB.insertar(12);
		unABB.insertar(39);
		unABB.insertar(5);
		unABB.insertar(3);
		unABB.insertar(10);
		unABB.insertar(45);
		unABB.insertar(40);
//		unABB.insertar(5);
		
		System.out.println(unABB.esABB());
//		System.out.println(unABB.elemsPasandoPorRaiz(6, 2));
//		System.out.println(unABB.elemsEnSubrama(6));
//		System.out.println(unABB.elemsEntre(9, 9));
		
	}
}