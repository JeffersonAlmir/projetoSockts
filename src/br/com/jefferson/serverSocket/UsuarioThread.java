package br.com.jefferson.serverSocket;

import br.com.jefferson.model.Funcionario;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class UsuarioThread extends ServiceThread {

    private ServiceThread database;

    public UsuarioThread(Socket clientSocket,ServiceThread database) {
        super(clientSocket);
        this.database = database;
        
    }

    @Override
    public void run() {
        ServiceMessage servicoMenu = new ServiceMessage();

        try( BufferedReader input = new BufferedReader(new InputStreamReader(getClientSocket().getInputStream()));
            PrintWriter output = new PrintWriter(getClientSocket().getOutputStream(), true);
            ) 
            
            {
                while (true) { 
                    for(String linha: servicoMenu.getMenu()){
                        output.println(linha);
                    }
                    String comando = input.readLine();
                    System.out.println("comando escolhico: "+comando);
                    
                    switch (comando) {
                        case "1" :

                            List<Funcionario> listaFuncionarios;
                            try {
                                ((DataBaseThread)database).enviarComando(comando);
                                listaFuncionarios = ((DataBaseThread)database).listarFuncionarios();

                                if(listaFuncionarios.isEmpty()){
                                    output.println("Lista vazia!");
                                }else{
                                    for(Funcionario f : listaFuncionarios){
                                        output.println(f.toString());
                                    }
                                }
                                output.println("*Fim*");
                            } catch (ClassNotFoundException e) {
                                // TODO Auto-generated catch block
                                e.printStackTrace();
                            }
                            
                            
                            break;
                        case"2":
                            cadastro(input, output,comando);
                            break;
                        case "3":

                            break;
                        case "4":

                            break;
                        default:
                        break;
                    }
                    
                }
            
        } catch (IOException  e) {
            e.printStackTrace();
        }
    }



    public ServiceThread getDatabase() {
        return database;
    }

    public void setDatabase(ServiceThread database) {
        this.database = database;
    }

    public void cadastro(BufferedReader input,PrintWriter output, String comando) throws IOException{
        output.println("Digite o CPF do funcionario:");
        String cpf = input.readLine();

        output.println("Digite o nome do funcionario:");
        String nome = input.readLine();

        output.println("Digite a idade do funcionario:");
        String idadeStr = input.readLine();
        output.println("*Fim*");
        int idade = Integer.parseInt(idadeStr);
        
        Funcionario funcionario = new Funcionario(cpf, nome, idade);

        ((DataBaseThread)database).enviarComando(comando);
        ((DataBaseThread)database).cadastrarFuncionario(funcionario);
    }

}
