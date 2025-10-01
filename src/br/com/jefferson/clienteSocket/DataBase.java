package br.com.jefferson.clienteSocket;

import br.com.jefferson.constates.TipoCliente;
import br.com.jefferson.model.Funcionario;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class DataBase extends ClienteSocket {

    private  List<Funcionario> funcionarioList;

   

    public DataBase(String IP, int PORT) {
        super(IP, PORT, TipoCliente.DATA_BASE);
        this.funcionarioList = new ArrayList<>();
    }
    
    public List<Funcionario> getFuncionarioList() {
    return funcionarioList;
    }
    
    public void setFuncionarioList(List<Funcionario> lista) {
        this.funcionarioList = lista;
    }

    @Override
    public void start(){
        try( Socket cliente = new Socket(getIP(), getPORT());) {
           


            ObjectOutputStream objectOutput = new ObjectOutputStream(cliente.getOutputStream());
            ObjectInputStream objectInput = new ObjectInputStream(cliente.getInputStream());

            objectOutput.writeObject(getIDENTIFICADOR());
            objectOutput.flush();
            System.out.println("Database conectado ao servidor. Aguardando dados...");
            
            while (true) { 
                String comando =(String) objectInput.readObject();

                switch (comando) {
                    case "1" :
                        objectOutput.reset();
                        objectOutput.writeObject( this.getFuncionarioList());
                        System.out.println(getFuncionarioList().size());
                        objectOutput.flush();
                        break;

                    case"2":

                        Funcionario funcionario = (Funcionario) objectInput.readObject();
                        funcionarioList.add(funcionario);
                        System.out.println("Recebido: " + funcionario.getNome());
                        // objectOutput.writeObject("status:201");

                       
                        break;
                    case "3":

                        List<Funcionario> lista = (List<Funcionario>) objectInput.readObject();
                        setFuncionarioList(lista);
                        
                        break;
                    case "4":

                        break;
                    default:
                    break;
                }
                
               
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        

    }

    public static void main(String[] args) {
        ClienteSocket d = new DataBase("127.0.0.1", 11000);
        d.start();
    }
}
