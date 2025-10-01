package br.com.jefferson.serverSocket;

import br.com.jefferson.model.Funcionario;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class DataBaseThread extends ServiceThread {

    public DataBaseThread(ObjectOutputStream objectOutput, ObjectInputStream objectInput) {
        super(objectOutput, objectInput);
    }

    
   


    @Override
    public void run() {
        // while(true){
        //    try {
        //     String mensagemRetorno = (String)  getObjectInput().readObject();
        //     System.out.println(mensagemRetorno);
        //    } catch (ClassNotFoundException | IOException e) {
        //     e.printStackTrace();
        //    } 
        // }
        
    }

    public void cadastrarFuncionario(Funcionario funcionario) throws IOException{
        getObjectOutput().writeObject(funcionario);
        getObjectOutput().flush();
    }

    public void enviarComando(String comando) throws IOException{
        getObjectOutput().writeObject(comando);
    }

    public List<Funcionario> listarFuncionarios() throws ClassNotFoundException, IOException{
        
        return  (List<Funcionario>) getObjectInput().readObject();
    }

    public void salvarRemocao(List<Funcionario> lista) throws IOException{
        getObjectOutput().writeObject(lista);
        getObjectOutput().flush();
    }
}
