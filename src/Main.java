import java.util.ArrayList;



/*
 *	Tenemos una lista de personas <Persona> que fuimos anotando, puede tener nombres repetidos porque la persona cambió el teléfono y lo 
	fuimos agregando al final. Queremos	Implementar una solución utilizando árboles (no se permite ninguna otra estructura)
	
	-dameNombres(...):
	Muestra las personas en orden alfabético, sin nombres repetidos (pero que el valor del teléfono del nombre repetido sea el del 
	último teléfono que habiamos agregado)

	dameTel(...)
	- Dado un nombre que me devuelva el nombre y teléfono de la persona con ese nombre o, si no pertenece,el de alguna persona cercana ("cercana" lexicograficamente hablando),
	Puede ser de la persona a la izquierda o a la derecha, por ejemplo:

	El orden lexicográfico es ordenar alfabeticamente como hacíamos en la primaria, por ejemplo tenemos esta lista:
	
	<carlos,maria, agustina,mariel,agustin,mario>

	si la ordenamos nos queda

	<agustin, agustina, carlos, maria, mariel, mario>
	
	
	Si busco a Mario, está y nos tiene que devoler el teléfono:

	dameTel("Mario") -> devuelve <mario, 1579451109>
	
	Si busco "Mariela", no está en la lista -> devuelvo alguno de los más cercanos. 
	Los más cercanos serian los que estarian pegados a mariela si estuviese en la lista, por ej.:
	
	(esto es por órden alfabético)
	
	<...mariel, MARIELA, mario...>
	
	Entonces: 
	
	dameTel("Mariela") -> no existe, devuelve <mariel, 1572794026> o puede devolver <Mario, 1579451109> 
	
	
	Pensarlo con estos ejemplos:
	dameTel("Cristian") -> no existe, devuelve lo más cercano <carlos, 1568687846>
	dameTel("Miriam") -> no existe, devuelve lo más cercano <Mario, 1579451109>

	Si la lista original está vacia pueden devolver excepcion o el string vacio.
 * 
 * */



public class Main {

	public static void main(String[] args) {
		
		Persona mario = new Persona("mario",52543245, 1568687846);
		Persona carlos = new Persona("carlos",52543245, 1568687846);
		Persona agustin = new Persona("agustin",234234234, 1598673365);
		Persona maria = new Persona("maria",324234, 1578439912);
		Persona agustina = new Persona("agustina",234234, 1500993485);
		Persona mariel = new Persona("mariel",2345255, 1572794026);
		Persona mario1 = new Persona("mario",34234324, 1579451109);
		Persona maria1 = new Persona("maria",23423434, 1589527710);
		
		ArrayList<Persona> agendaHorrible = new ArrayList<Persona>();

		agendaHorrible.add(mario);
		agendaHorrible.add(carlos);
		agendaHorrible.add(agustin);
		agendaHorrible.add(maria);
		agendaHorrible.add(agustina);
		agendaHorrible.add(mariel);
		agendaHorrible.add(mario1);
		agendaHorrible.add(maria1);
			
		System.out.println(agendaHorrible.toString());

		/*
		 * UNA SOLUCIÓN
		 * 
		 * - Hago un ABB<Persona>, si el compareTo de Persona está por el nombre, cuando los meta en un árbol de personas estas van a 
		 * quedar ordenadas por el nombre! (si está por DNI quedaria por este valor y no nos serviria)
		 * - Recorro el ArrayList agendaHorrible de atrás para adelante insertando las personas en el ABB que acabo de crear. (si lo recorro 
		 * de esta forma el último número agregado de, por ejemplo, Maria va a ser el que queda en el árbol, cuando quiera agregar un repetido
		 * el insertar lo ignora) -> Tenemos un árbol sin personas repetidas solamente recorriendo la lista e insertando.
		 * 
		 * - Tenemos un ABB con personas, ¿qué necesitamos para mostrarlo ordenado? simplemente recorrerlo inOrder, que casualmente es la forma 
		 * más común (y que ya vimos que tiene el toString de ABB del taller anterior). Así que simplemente hacemos un System.out del toString del
		 * árbol y nos muestra a todas las personas ordenadas, sin repetidos y con el último telefono que tenian (Y) 
		 * 
		 * 
		 * -Ya vimos que en nuestro ABB las personas ya están ordenadas lexicograficamente simplemente por construcción.
		 * para devolver el nombre o alguno de los más cercanos simplemente tenemos que recorrer el árbol y si no podemos avanzar más devolver el 
		 * nodo actual.
		 * 
		 */
		
		
	}

}
