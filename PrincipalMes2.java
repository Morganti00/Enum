package aula_enum;

public class PrincipalMes2 {

	public static void main(String[] args) {
		for(MesEnum recebeMes : MesEnum.values()) {
			System.out.println("O Mês é:" + recebeMes);
		}

	}

}
