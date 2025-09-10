package aula_enum;

public class PrincipalRoupas {

	public static void main(String[] args) {
		for(MarcaRoupas recebeRoupas : MarcaRoupas.values()) {
			System.out.println("A marca é:" + recebeRoupas);
		}

	}

	}
