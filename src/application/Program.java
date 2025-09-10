package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Aluno;
import entities.Gestor;
import entities.Pessoa;
import entities.Reclamar;
import entities.Sala;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int opc;
		Pessoa userLog = null;

		List<Pessoa> users = new ArrayList<>();

		List<Sala> sala = new ArrayList<>();
		
		List<Reclamar> reclamacoes = new ArrayList<>();

		// instanciando salas
		sala.add(new Sala(0, false)); // preenchendo espaço da sala 0 (inexistente)
		sala.add(new Sala(1, false));
		sala.add(new Sala(2, false));
		sala.add(new Sala(3, false));
		sala.add(new Sala(4, false));
		sala.add(new Sala(5, false));

		// adicionando algumas entidades para realizar testes
		users.add(new Aluno("Bernardo Fernandes", 17, "0001138441", "bernardofpdev@gmail.com", "Aluno"));
		users.add(new Aluno("Maria Eduarda", 18, "000114321", "mariaeduarda@gmail.com", "Aluno"));

		users.add(new Gestor("Paula", 24, 57, "paula@fiemg.com", "Pedagoga"));
		users.add(new Gestor("Henrique", 46, 69, "henrique@fiemg.com", "Docente"));
		users.add(new Gestor("Flavio Roscoe", 53, 1, "roscoe@fiemg.com", "Dono"));

		System.out.println("===Login===");
		System.out.println("Digite seu nome: ");
		String tempName = sc.nextLine();

		for (int i = 0; i < users.size(); i++) {
			if (users.get(i).getName().equalsIgnoreCase(tempName)) {
				userLog = users.get(i);
				break;
			}
		}

		if (userLog.getRole().equalsIgnoreCase("pedagoga")) {
			do {
				System.out.println("====Menu de Gestão====");
				System.out.println("1- Resevar Sala");
				System.out.println("2- Liberar Sala");
				System.out.println("3- Mostrar reclamações");
				System.out.println("0- Sair");
				System.out.print("Selecione uma opção: ");
				opc = sc.nextInt();
				sc.nextLine();

				System.out.println();

				switch (opc) {
				case 1:
					System.out.print("Digite o numero da sala para reservar ");
					int salaTest = sc.nextInt();
					sc.nextLine();

					if (salaTest < 0 || salaTest >= sala.size()) {
						System.out.println("Número de sala inválido!");
					} else {
						Sala salaEscolhida = sala.get(salaTest);

						if (salaEscolhida.isReserved()) {
							System.out.println("Sala já está reservada!");
						} else {
							System.out.print("Reservar sala para: ");
							String reser = sc.nextLine();

							boolean achou = false;
							for (Pessoa p : users) {
								if (p.getName().equalsIgnoreCase(reser)) {
									salaEscolhida.setReserved(true);
									System.out.println("Sala " + salaEscolhida.getNumber() + " reservada para " + p.getName() + "!");
									achou = true;
									break;
								}
							}
							if (!achou) {
								System.out.println("Usuário não encontrado!");
							}
						}
					}
					break;

				case 2:
					System.out.print("Digite o numero da sala para liberar");
					int salaRemo = sc.nextInt();
					sc.nextLine();

					if (salaRemo < 0 || salaRemo >= sala.size()) {
						System.out.println("Número de sala inválido!");
					} else {
						Sala salaEscolhida = sala.get(salaRemo);

						if (!salaEscolhida.isReserved()) {
							System.out.println("Sala já está livre!");
						} else {
							salaEscolhida.setReserved(false);
							System.out.println("Sala " + salaEscolhida.getNumber() + " liberada!");
						}
					}
				case 3:
					System.out.println("==Reclamações==");
					for (int i = 0; i < reclamacoes.size(); i++) {
						System.out.println(reclamacoes.get(i).getUser());
						System.out.println(reclamacoes.get(i).getText());
					}
				}
			} while (opc != 0);
		} else if(userLog.getRole().equalsIgnoreCase("Docente")) {
			System.out.println("====Menu de Docente====");
			System.out.println("1- Solicitar Sala");
			System.out.println("2- Verificar sala ocupada");
			System.out.println("0- Sair");
			System.out.print("Selecione uma opção: ");
			opc = sc.nextInt();
			sc.nextLine();
			
			switch (opc) {
			
			case 1:
				System.out.print("Qual sala deseja solicitar: ");
				String msg = sc.nextLine();
				
				System.out.println("\nSolicitação Enviada para gestão!\n");
				break;
			case 2:
				for (int i = 1; i < sala.size(); i++) {
					System.out.println();
					System.out.println(sala.get(i).toString());
				}
				break;
			}
		} else if(userLog.getRole().equalsIgnoreCase("aluno")) {
			do {
				System.out.println("====Menu do Aluno====");
				System.out.println("1- Ver salas");
				System.out.println("2- Registrar reclamações");
				System.out.println("0- Sair");
				System.out.print("Selecione uma opção: ");
				opc = sc.nextInt();
				sc.nextLine();
				
				switch (opc) {
				case 1:
					for (int i = 1; i < sala.size(); i++) {
						System.out.println();
						System.out.println(sala.get(i).toString());
					}
					break;
					
				case 2: 
					System.out.println("Digite seu nome para registrar uma reclamação: ");
					String reclam = sc.nextLine();
					System.out.println("Deixe aqui sua reclamação: ");
					String reclamText = sc.nextLine();
					reclamacoes.add(new Reclamar(reclamText, reclam));
				}
			} while (opc != 0);
		}

		sc.close();
	}

}
