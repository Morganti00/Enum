package aula_enum;

public class PrincipalSupermercado {

	public static void main(String[] args) {
		for (Supermercado recebePrincipalSupermercado : Supermercado.values()) {
			System.out.println("Os produtos da lista de compra são:" + recebePrincipalSupermercado);
		}

	}

}
