package br.com.jefferson.serverSocket;

import br.com.jefferson.factory.FactoryThread;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor {
    private final int PORT;
    private ServerSocket servidor;
    private List<ServiceThread> clienteList; 
    private List<ServiceThread> databaseList; 
    private ServiceThread database; 
    private FactoryThread factory;

    public Servidor(){
        this.PORT = 11000;
        this.clienteList = new ArrayList<>();
        this.databaseList = new ArrayList<>();
        this.factory = new FactoryThread();
        try {
            this.servidor = new ServerSocket(PORT);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void start(){
        System.out.println("Servidor iniciado na porta: "+ PORT +". Aguardando clientes...");
        while (true) { 
            try {
                Socket clienteSocket = servidor.accept();
                System.out.println("Cliente conectado! " );
                BufferedReader input = new BufferedReader(new InputStreamReader(clienteSocket.getInputStream()));
                String id = input.readLine();


                ServiceThread cliente;
                if("DATA_BASE".equals(id)){
                    System.out.println("Cliente do Tipo Data_base.");
                    // cliente = factory.fabricarThread(TipoCliente.DATA_BASE,clienteSocket);
                    cliente = new DataBaseThread(clienteSocket);
                    this.setDatabase(cliente);
                    databaseList.add(cliente);
                }else{
                    System.out.println("Cliente do Tipo Usuário.");
                    // cliente = factory.fabricarThread(TipoCliente.USUARIO,clienteSocket);
                    cliente = new UsuarioThread(clienteSocket, this.database);
                    clienteList.add(cliente);

                }

                cliente.start();


            } catch (IOException e) {
                 e.printStackTrace();
            }
        }
    }


    public void setDatabase(ServiceThread database) {
        this.database = database;
    }

    
    public static void main(String[] args) {
        Servidor s = new Servidor();
        s.start();
    }
}
