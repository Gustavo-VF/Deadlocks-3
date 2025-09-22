package controller;

public class metodos {

	public metodos() {
		super();
	}

	public void processo(int[] alocado, int[] necessario, int disponivel) {
		int feitos = 0;
		String ordem = "";

		while (feitos < alocado.length) {
			for (int j = 0; j < alocado.length; j++) {

				if (necessario[j] > alocado[j] + disponivel) {

					System.out.println(" insegro. " + "erro no processo: " + (j + 1));
					return;
				} else {

					System.out.println(
							"alocado: " + alocado[j] + " necessario: " + necessario[j] + " disponivel: " + disponivel);
					disponivel += alocado[j];
					alocado[j] = 0;

					feitos += 1;
					ordem = ordem + "p" + (j + 1) + " ";

					System.out.println(disponivel);
				}
			}

		}
		System.out.println(feitos);
		if (feitos == alocado.length) {

			System.out.println(ordem);
		}

	}

}
