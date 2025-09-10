package aula_enum;

public class PrincipalNomesPessoas {

	public static void main(String[] args) {
		for (NomesPessoas recebeNomes : NomesPessoas.values()) {
			System.out.println("Os nomes são:" + recebeNomes);
		}

	}

}
