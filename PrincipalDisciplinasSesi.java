package aula_enum;

public class PrincipalDisciplinasSesi {

	public static void main(String[] args) {
		for (DisciplinasSesi recebeDisciplinas : DisciplinasSesi.values()) {
			System.out.println("As disciplinas são:" + recebeDisciplinas);
		}

	}

}
