package br.com.jefferson.serverSocket;

import br.com.jefferson.model.Funcionario;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class DataBaseThread extends ServiceThread {

    private final ObjectOutputStream objectOutput;
    private final ObjectInputStream objectInput;
    private final PrintWriter output;

    public DataBaseThread(Socket clientSocket) throws IOException {
        super(clientSocket);
        this.output = new PrintWriter(getClientSocket().getOutputStream(), true);
        this.objectOutput = new ObjectOutputStream(getClientSocket().getOutputStream());
        this.objectInput = new ObjectInputStream(getClientSocket().getInputStream());
        
    }

    @Override
    public void run() {
        while(true){
           try {
            String mensagemRetorno = (String) objectInput.readObject();
            System.out.println(mensagemRetorno);
           } catch (ClassNotFoundException | IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
           } 
        }
        
    }

    public void cadastrarFuncionario(Funcionario funcionario) throws IOException{
        objectOutput.writeObject(funcionario);
        objectOutput.flush();
    }

    public void enviarComando(String comando) throws IOException{
        objectOutput.writeObject(comando);
    }

    public List<Funcionario> listarFuncionarios() throws ClassNotFoundException, IOException{
        
        return  (List<Funcionario>) objectInput.readObject();
    }
}
