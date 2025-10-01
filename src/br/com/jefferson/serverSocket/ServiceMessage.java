package br.com.jefferson.serverSocket;

public class ServiceMessage {

    public String getMenu() {
        StringBuilder menu = new StringBuilder();

        menu.append("\n===== MENU =====\n");
        menu.append("1 - Listar Funcionario\n");
        menu.append("2 - Adicionar Funcionario\n");
        menu.append("3 - Deletar Funcionario\n");
        menu.append("4 - Sair\n");
        menu.append("Escolha uma opção: \n");

        return menu.toString();
    }
}
