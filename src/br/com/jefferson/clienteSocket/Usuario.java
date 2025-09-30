package br.com.jefferson.clienteSocket;

import br.com.jefferson.constates.TipoCliente;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Usuario extends ClienteSocket {

    public Usuario(String IP, int PORT) {
        super(IP, PORT, TipoCliente.USUARIO);
       
    }

    @Override
    public void start() {
        try(Scanner sc = new Scanner(System.in);) {
            Socket cliente = new Socket(getIP(), getPORT());
            BufferedReader input = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter output = new PrintWriter(cliente.getOutputStream(), true);

            output.println( getIDENTIFICADOR());
            
            String mensagem;
            while (true) { 

                while(!(mensagem = input.readLine()).contains("*Fim*")){
                    System.out.println(mensagem);
                }
                
                String comando = sc.nextLine();
                output.println(comando);

                switch (comando) {
                    case "1" :
                        while (true) { 
                            if((mensagem = input.readLine()).contains("*Fim*")){
                                break;
                            }
                            System.out.println(mensagem);

                        }
                        break;
                    case"2":
                
                        while (!(mensagem = input.readLine()).contains("*Fim*")) { 
                            System.out.println(mensagem);

                            if (mensagem.startsWith("Digite")) {
                                String resposta = sc.nextLine();
                                output.println(resposta);
                            }

                        }
                        break;

                    case "3":

                        break;
                    case "4":

                        break;
                    default:
                        System.out.println("Comando inválido");

                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        ClienteSocket u = new Usuario("127.0.0.1", 11000);
        u.start();
    }

}
