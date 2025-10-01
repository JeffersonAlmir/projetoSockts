package br.com.jefferson.clienteSocket;

import br.com.jefferson.constates.TipoCliente;
import br.com.jefferson.model.Funcionario;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Scanner;

public class Usuario extends ClienteSocket {

    private ObjectOutputStream objectOutput;
    private ObjectInputStream objectInput;
    public Usuario(String IP, int PORT) {
        super(IP, PORT, TipoCliente.USUARIO);
       
    }

    @Override
    public void start() {
        try(Scanner sc = new Scanner(System.in);
        
            Socket cliente = new Socket(getIP(), getPORT());
        ) {


            this.objectOutput = new ObjectOutputStream(cliente.getOutputStream());
            this.objectInput = new ObjectInputStream(cliente.getInputStream());

            objectOutput.writeObject(getIDENTIFICADOR());
            objectOutput.flush();
            
            String mensagem;
            while (true) { 

                
                try {
                    mensagem = (String) objectInput.readObject();
                    System.out.print(mensagem);
                } catch (ClassNotFoundException ex) {
                }
                
                
                String comando = sc.nextLine();
                enviarMensagem(comando);

                switch (comando) {
                    case "1" :

                    List<Funcionario> listaFuncionarios; 
                    try {
                            Object objeto = objectInput.readObject();

                            if(objeto.getClass().equals(String.class)){

                                mensagem = (String) objeto;
                                System.out.println(mensagem);

                            }else{

                                listaFuncionarios = (List<Funcionario>) objeto;
                                System.out.println("\n===== Lista =====");
                                for(Funcionario f : listaFuncionarios){
                                    System.out.println(f.toString());
                                }
                                System.out.println("================\n");
                            }
                            

                        } catch (ClassNotFoundException ex) {
                        }
                                    
                        break;
                    case"2":
                
                        while (true) { 
                            
                            mensagem = (String) objectInput.readObject();

                            if(mensagem.contains("*Fim*")){
                                break;
                            }
                            System.out.println(mensagem);

                            if (mensagem.startsWith("Digite")) {
                                String resposta = sc.nextLine();
                                enviarMensagem(resposta);
                            }
                            
                        }
                        break;

                    case "3":
                        String mensagemRecebida = getMensagemRecebida();
                        if(!mensagemRecebida.equals("Lista vazia!")){
                            System.out.println(mensagemRecebida);
                            String cpf = sc.nextLine();
                            enviarMensagem(cpf);
                            System.out.println(getMensagemRecebida());
                        }
                        System.out.println(mensagemRecebida);
                        break;
                    case "4":

                        break;
                    default:
                        System.out.println("Comando inválido");

                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void enviarMensagem(String mensagem) throws IOException{
        objectOutput.writeObject(mensagem);
        objectOutput.flush();
    }
    public String getMensagemRecebida() throws ClassNotFoundException, IOException{
        return (String) objectInput.readObject();
    }

    public static void main(String[] args) {
        ClienteSocket u = new Usuario("127.0.0.1", 11000);
        u.start();
    }

}
