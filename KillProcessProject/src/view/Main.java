package view;

import javax.swing.JOptionPane;

import controller.Controller;

public class Main {
	public static void main(String[] args) {
		Controller killController = new Controller();
		String[] options = { "Listar Processos", "Matar Processo por PID", "Matar Processo por Nome", "Sair" };
		int opc;

		do {
			opc = JOptionPane.showOptionDialog(null, "Escolha uma opção:", "Kill Process Controller",
					JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);// mostra a
																											// mensagem
																											// com
																											// botões
																											// pra
																											// escolhaa

			switch (opc) {
			case 0:
				killController.listaProcessos();
				break;
			case 1:
				String pid = JOptionPane.showInputDialog("Digite o PID do processo:");
				if (pid != null && !pid.trim().isEmpty()) {
					killController.mataPid(pid);
				}
				break;
			case 2:
				String nome = JOptionPane.showInputDialog("Digite o nome do processo:");
				if (nome != null && !nome.trim().isEmpty()) {
					killController.mataNome(nome);
				}
				break;
			case 3:
				System.exit(0);
				break;
			default:
				break;
			}
		} while (opc != -1);
	}
}
