package br.com.jefferson.serverSocket;

import java.net.Socket;

public abstract class ServiceThread extends Thread{  
   private Socket clientSocket;

    public ServiceThread(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    public void setClientSocket(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public abstract  void run();

    public Socket getClientSocket() {
        return clientSocket;
    }



}
