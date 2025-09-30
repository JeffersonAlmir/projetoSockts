package br.com.jefferson.serverSocket;

import java.util.Arrays;
import java.util.List;

public class ServiceMessage {


    public List<String> getMenu(){

        return Arrays.asList(
            "===== MENU =====",
            "1 - Listar Funcionario",
            "2 - Adicionar Funcionario",
            "3 - Deletar Funcionario",
            "4 - Sair",
            "Escolha uma opção: ",
            "*Fim*"

        );

    }
}
