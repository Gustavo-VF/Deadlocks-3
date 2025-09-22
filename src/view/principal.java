package view;
import controller.metodos;
public class principal {

	public static void main(String[] args) {
	
		metodos m = new metodos();
		
		int[] alocado = {5,4,2,0};
		int[] necessario = {6,7,4,2};
		int disponivel =1;

		


		
		
		m.processo(alocado, necessario, disponivel);
		
		}

}
