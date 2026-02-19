package CadAluno;

import java.util.Scanner;

public class Estrutura {

	static Scanner sc = new Scanner(System.in);

	static final int qtdAlunos = 200;

	static int totalCadastrados = 0;

	static String[] alunoNomes = new String[qtdAlunos];
	static String[] alunoMatriculas = new String[qtdAlunos];
	static String[] alunoNota1 = new String[qtdAlunos];
	static String[] alunoNota2 = new String[qtdAlunos];
	static String[] alunoNota3 = new String[qtdAlunos];

	public static void main(String[] args) {
		inicio();
	}

	static void centralizar(String texto, int larguraTela) {
		if (texto.length() >= larguraTela) {
			System.out.println(texto);
			return;
		}

		int espacos = (larguraTela - texto.length()) / 2;

		for (int i = 0; i < espacos; i++) {
			System.out.print(" ");
		}
		System.out.println(texto);
	}

	static void inicio() {

		centralizar("Sistema de Cadastro de Alunos", 41);
		System.out.println();

		centralizar("Menu", 38);
		System.out.println();

		centralizar("1 - Cadastrar aluno.", 38);
		centralizar("2 - Listar aluno.", 35);
		centralizar("3 - Buscar Aluno.", 35);
		centralizar("4 - Calcular média.", 37);
		centralizar("5 - Aprovados/Reprovados", 42);
		centralizar("6 - Sair.", 27);
		System.out.println();

		String resp;
		do {
			centralizar("Qual operação deseja realizar?", 40);
			System.out.print("     ➙ ");
			resp = sc.nextLine();
			System.out.println();

			switch (resp) {
			case "1":
				cadastrarAlunos();
				return;
			case "2":
				listarAluno();
				return;
			case "3":
				buscarAluno();
				return;
			case "4":
				calcularMedia();
				return;
			case "5":
				aprovadosEreprovados();
				return;
			case "6":
				centralizar("Encerrando...", 41);
				return;
			default:
				centralizar("Digite opções de 1 a 6.", 39);
			}

		} while (!resp.equals("1") && !resp.equals("2") && !resp.equals("3") && !resp.equals("4") && !resp.equals("5")
				&& !resp.equals("6"));
	}

	static void cadastrarAlunos() {

		if (totalCadastrados >= qtdAlunos) {
			centralizar("Limite de alunos atingido.", 41);
			return;
		}

		centralizar("ʚ──────────────────────────────ɞ", 40);
		centralizar("Cadastro", 40);
		centralizar("ʚ──────────────────────────────ɞ", 40);

		String nome;
		boolean valido;

		do {
			valido = true;

			centralizar("Insira o nome do aluno:", 40);
			System.out.print("        ➙ ");
			nome = sc.nextLine().trim();
			System.out.println();
			
			if (nome.isEmpty()) {
			    valido = false;
			}

			for (int i = 0; i < nome.length(); i++) {
				char c = nome.charAt(i);

				if (!(c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || c == ' ')) {
					valido = false;
					break;
				}
			}

			if (!valido) {
				centralizar("Digite apenas letras.", 40);
			}

		} while (!valido);

		alunoNomes[totalCadastrados] = nome;

		String matricula;
		do {
			centralizar("Insira o número de matrícula:", 41);
			System.out.print("      ➙ ");
			matricula = sc.nextLine();
			System.out.println();

			if (!matricula.matches("\\d+")) {
				centralizar("Digite apenas números.", 40);
			}

		} while (!matricula.matches("\\d+"));

		alunoMatriculas[totalCadastrados] = matricula;

		String nota1, nota2, nota3;
		boolean notasValidas;
		
		do {
			notasValidas = true;
			
			centralizar("Insira as três notas:", 41);

			System.out.print("          ➙ ");
			nota1 = sc.nextLine().replace(",", ".");
			System.out.print("          ➙ ");
			nota2 = sc.nextLine().replace(",", ".");
			System.out.print("          ➙ ");
			nota3 = sc.nextLine().replace(",", ".");
			System.out.println();

			if (!(nota1.matches("\\d+(\\.\\d+)?") && nota2.matches("\\d+(\\.\\d+)?")
					&& nota3.matches("\\d+(\\.\\d+)?"))) {
				centralizar("Digite apenas valores numéricos.", 42);
				notasValidas = false;
				continue;
			}

			double n1 = Double.parseDouble(nota1);
			double n2 = Double.parseDouble(nota2);
			double n3 = Double.parseDouble(nota3);

			if (n1 < 0 || n1 > 10 || n2 < 0 || n2 > 10 || n3 < 0 || n3 > 10) {
				centralizar("Digite apenas valores entre 0 e 10.", 43);
				notasValidas = false;
			}

		} while (!notasValidas);

		alunoNota1[totalCadastrados] = nota1;
		alunoNota2[totalCadastrados] = nota2;
		alunoNota3[totalCadastrados] = nota3;

		totalCadastrados++;

		centralizar("Aluno cadastrado com sucesso!", 42);
		System.out.println();

		retornoMenu();
	}

	static void listarAluno() {

		if (totalCadastrados == 0) {

			centralizar("ʚ─────────────────────────────────────ɞ", 41);
			centralizar("Listagem de alunos", 40);
			centralizar("ʚ─────────────────────────────────────ɞ", 41);

			System.out.println("       Nome      : Não informado.");
			System.out.println("       Matrícula : Não informado.");
			System.out.println("       1ª Nota   : Não informado.");
			System.out.println("       2ª Nota   : Não informado.");
			System.out.println("       3ª Nota   : Não informado.");
			centralizar("ʚ─────────────────────────────────────ɞ", 41);
			System.out.println();

			retornoMenu();
			return;

		} else {
			centralizar("ʚ─────────────────────────────────────ɞ", 41);
			centralizar("Listagem de alunos", 40);
			centralizar("ʚ─────────────────────────────────────ɞ", 41);

			for (int i = 0; i < totalCadastrados; i++) {

				System.out.println("  Nome      : " + alunoNomes[i]);
				System.out.println("  Matrícula : " + alunoMatriculas[i]);
				System.out.println("  1ª Nota   : " + alunoNota1[i]);
				System.out.println("  2ª Nota   : " + alunoNota2[i]);
				System.out.println("  3ª Nota   : " + alunoNota3[i]);
				System.out.println("  -------------------------------------");
			}
			centralizar("ʚ─────────────────────────────────────ɞ", 41);
			System.out.println();

			retornoMenu();
			return;
		}
	}

	static void buscarAluno() {

		if (totalCadastrados == 0) {
			centralizar("Nenhum aluno cadastrado.", 40);
			System.out.println();
			retornoMenu();
			return;
		}

		String buscaNome;
		boolean encontrado = false;

		centralizar("ʚ──────────────────────────────ɞ", 40);
		centralizar("Procurar", 40);
		centralizar("ʚ──────────────────────────────ɞ", 40);
		System.out.println();

		centralizar("Digite o nome do aluno: ", 42);
		System.out.print("         ➙ ");
		buscaNome = sc.nextLine().toLowerCase().trim();
		System.out.println();

		for (int i = 0; i < totalCadastrados; i++) {

			if (alunoNomes[i].toLowerCase().contains(buscaNome)) {

				centralizar("  -------------------------------------", 40);
				System.out.println("   Nome      : " + alunoNomes[i]);
				System.out.println("   Matrícula : " + alunoMatriculas[i]);
				System.out.println("   1ª Nota   : " + alunoNota1[i]);
				System.out.println("   2ª Nota   : " + alunoNota2[i]);
				System.out.println("   3ª Nota   : " + alunoNota3[i]);
				centralizar("  -------------------------------------", 40);
				System.out.println();

				encontrado = true;
				break;
			}
		}
		if (!encontrado) {
			centralizar("Nome informado não localizado.", 40);
			System.out.println();
		}
		retornoMenu();
		return;
	}

	static void calcularMedia() {

		if (totalCadastrados == 0) {
			centralizar("Nenhum aluno cadastrado.", 40);
			System.out.println();
			retornoMenu();
			return;
		}

		String buscaNome;
		boolean encontrado = false;

		centralizar("ʚ──────────────────────────────ɞ", 40);
		centralizar("Média por aluno", 40);
		centralizar("ʚ──────────────────────────────ɞ", 40);
		System.out.println();

		centralizar("Digite o nome do aluno: ", 42);
		System.out.print("         ➙ ");
		buscaNome = sc.nextLine().toLowerCase().trim();
		System.out.println();

		for (int i = 0; i < totalCadastrados; i++) {

			if (alunoNomes[i].toLowerCase().contains(buscaNome)) {

				Double nota1 = Double.parseDouble(alunoNota1[i]);
				Double nota2 = Double.parseDouble(alunoNota2[i]);
				Double nota3 = Double.parseDouble(alunoNota3[i]);

				double media = (nota1 + nota2 + nota3) / 3;

				centralizar("  -------------------------------------", 40);
				System.out.println("   Nome      : " + alunoNomes[i]);
				System.out.printf("   Média     : %.1f%n", media);
				centralizar("  -------------------------------------", 40);
				System.out.println();
				encontrado = true;
				break;
			}
		}
		if (!encontrado) {
			centralizar("Nome informado não localizado.", 40);
			System.out.println();
		}
		retornoMenu();
		return;
	}

	static void aprovadosEreprovados() {

		if (totalCadastrados == 0) {
			centralizar("Nenhum aluno cadastrado.", 40);
			System.out.println();
			retornoMenu();
			return;
		}

		String buscaNome;
		boolean encontrado = false;

		centralizar("ʚ──────────────────────────────ɞ", 40);
		centralizar("Aprovados/Reprovados", 40);
		centralizar("ʚ──────────────────────────────ɞ", 40);
		System.out.println();

		centralizar("Digite o nome do aluno: ", 42);
		System.out.print("         ➙ ");
		buscaNome = sc.nextLine().toLowerCase();
		System.out.println();

		for (int i = 0; i < totalCadastrados; i++) {

			if (alunoNomes[i].toLowerCase().contains(buscaNome)) {

				double nota1 = Double.parseDouble(alunoNota1[i]);
				double nota2 = Double.parseDouble(alunoNota2[i]);
				double nota3 = Double.parseDouble(alunoNota3[i]);

				double media = (nota1 + nota2 + nota3) / 3;

				if (media >= 6) {

					centralizar("  -------------------------------------", 40);
					System.out.println("   Nome      : " + alunoNomes[i]);
					System.out.printf("   Média     : %.1f%n", media);
					System.out.println("   Situação  : APROVADO");
					centralizar("  -------------------------------------", 40);
					System.out.println();
					encontrado = true;
					break;

				} else {

					centralizar("  -------------------------------------", 40);
					System.out.println("   Nome      : " + alunoNomes[i]);
					System.out.printf("   Média     : %.1f%n", media);
					System.out.println("   Situação  : Reprovado");
					centralizar("  -------------------------------------", 40);
					System.out.println();
					encontrado = true;
					break;
				}
			}
		}
		if (!encontrado) {
			centralizar("Nome informado não localizado.", 40);
			System.out.println();
		}
		retornoMenu();
		return;

	}

	static void retornoMenu() {

		String resp;
		do {
			centralizar("Deseja encerrar as operações?", 41);
			System.out.print("      ➙ ");
			resp = sc.nextLine().trim().toLowerCase();
			System.out.println();

			if (resp.equals("sim")) {
				centralizar("Encerrando...", 41);
				return;
			} else if (resp.equals("nao") || resp.equals("não")) {
				inicio();
				return;
			} else {
				centralizar("Digite sim ou não.", 40);
			}

		} while (true);
	}
}
