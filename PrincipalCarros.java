package aula_enum;

public class PrincipalCarros {

	public static void main(String[] args) {
		for (MarcasCarros recebeCarros : MarcasCarros.values()) {
			System.out.println("A marca é:" + recebeCarros);
		}

	}

}
