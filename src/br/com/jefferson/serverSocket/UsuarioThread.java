package br.com.jefferson.serverSocket;

import br.com.jefferson.model.Funcionario;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class UsuarioThread extends ServiceThread {

    private ServiceThread database;

    

    public UsuarioThread(ObjectOutputStream objectOutput, ObjectInputStream objectInput, ServiceThread database) {
        super(objectOutput, objectInput);
        this.database = database;
    }



    @Override
    public void run() {
        ServiceMessage servicoMenu = new ServiceMessage();

         try{
            while (true) { 
                

                getObjectOutput().writeObject(servicoMenu.getMenu());
                getObjectOutput().flush();
                // getObjectOutput().writeObject("*Fim*");
                // getObjectOutput().flush();

                String comando = (String)getObjectInput().readObject();
                System.out.println("comando escolhico: "+ comando);
                
                switch (comando) {
                    case "1" :

                        List<Funcionario> listaFuncionarios;
                        try {
                            ((DataBaseThread)database).enviarComando(comando);
                            listaFuncionarios = ((DataBaseThread)database).listarFuncionarios();

                            if(listaFuncionarios.isEmpty()){
                                enviarMensagem("** Lista vazia! **");

                            }else{

                                getObjectOutput().writeObject(listaFuncionarios);
                                getObjectOutput().flush();        
                                
                            }
                            
                        } catch (ClassNotFoundException e) {
                            
                            e.printStackTrace();
                        }
                        
                        
                        break;
                    case"2":
                        cadastro(comando);
                        break;
                    case "3":
                      
                        int index = 0;
                        ((DataBaseThread)database).enviarComando("1");
                        List<Funcionario> lista = ((DataBaseThread)database).listarFuncionarios();
                        if(lista.isEmpty()){
                            enviarMensagem("Lista vazia!");
                        }else{
                            enviarMensagem("Digite o cpf do Funcionario:");
                            String cpf = getMensagemRecebida();
                            for(Funcionario f : lista){
                                if(f.getCpf().equals(cpf)){
                                    index = lista.indexOf(f);
                                    break;
                                }
                
                            }
    
                           
                            if(index < 0){
                                enviarMensagem("**Esse CPF não se encontra na lista.**");
    
                            }
                            lista.remove(index);
                            ((DataBaseThread)database).enviarComando(comando);
                            ((DataBaseThread)database).salvarRemocao(lista);
                            enviarMensagem("**Funcionario removido da lista.**");
                            // era para ser uma confirmaçao do database para thread database
                            // para ela enviar para thread do usuario para assim chegar no usuário
                        }
                        break;
                    case "4":

                        break;
                    default:
                    break;
                }
                
            }
            
        } catch (IOException |ClassNotFoundException e) {
            e.printStackTrace();
        }
    }



    public ServiceThread getDatabase() {
        return database;
    }

    public void setDatabase(ServiceThread database) {
        this.database = database;
    }

    public void cadastro( String comando) throws IOException, ClassNotFoundException{
        
        enviarMensagem("Digite o CPF do funcionario:");
        String cpf = getMensagemRecebida();

        
        enviarMensagem("Digite o nome do funcionario:");
        String nome = getMensagemRecebida();

        
        enviarMensagem("Digite a idade do funcionario:");
        String idadeStr = getMensagemRecebida();
        enviarMensagem("*Fim*");

        int idade = Integer.parseInt(idadeStr);
        
        Funcionario funcionario = new Funcionario(cpf, nome, idade);

        ((DataBaseThread)database).enviarComando(comando);
        ((DataBaseThread)database).cadastrarFuncionario(funcionario);
    }

    public void enviarMensagem(String mensagem) throws IOException{
        getObjectOutput().writeObject(mensagem);
        getObjectOutput().flush();
    }
    public String getMensagemRecebida() throws ClassNotFoundException, IOException{
        return (String) getObjectInput().readObject();
    }

}
