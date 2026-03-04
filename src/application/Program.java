package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Funcionarios;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Quantos funcionários serão registrados?: ");
		int n = sc.nextInt();

		List<Funcionarios> list = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			System.out.println("Funcionário #" + (i + 1) + "°: ");

			System.out.print("Id: ");
			int id = sc.nextInt();

			while (temId(list, id)) {
				System.out.print("Id já utilizada, tente outra: ");
				id = sc.nextInt();
			}

			System.out.print("Nome: ");
			sc.nextLine();
			String nome = sc.nextLine();

			System.out.print("Salário: ");
			double salario = sc.nextDouble();
			list.add(new Funcionarios(id, nome, salario));
		}

		System.out.println();

		System.out.print("Entre com o id do funcionário que terá o aumento de salário: ");
		int id = sc.nextInt();

		Funcionarios func = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null); // Busca a ID e vê se
																									// ela existe

		System.out.println();
		
		if (func == null) {
			System.out.println("Esse id não existe!");
		} else {
			System.out.print("Digite a porcentagem: ");
			double porcentagem = sc.nextDouble();
			func.aumentarSalario(porcentagem);
		}

		for (Funcionarios obj : list) {
			System.out.println(obj);
		}

		
		
		sc.close();
	}

	public static boolean temId(List<Funcionarios> list, int id) {
		Funcionarios func = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		return func != null;
	}
}
