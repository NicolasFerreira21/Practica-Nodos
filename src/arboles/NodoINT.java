package arboles;

public class NodoINT {
	/*IREP :
	 * - True
	 */


	private int info;
	private NodoINT izq;
	private NodoINT der;
	
public NodoINT(int info){
	this.info = info;
	this.izq = null;
	this.izq = null;
}

public void setInfo(int info){
	this.info = info;
}

public void setIzq(NodoINT nodo){
	this.izq = nodo;
}

public void setDer(NodoINT nodo){
	this.der = nodo;
}

public int getInfo(){
	return this.info;
}

public NodoINT getIzq(){
	return this.izq;
}

public NodoINT getDer(){
	return this.der;
}

@Override
public String toString(){
	return String.valueOf(this.info);
}


}
