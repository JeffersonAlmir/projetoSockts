package br.com.jefferson.factory;

import br.com.jefferson.constates.TipoCliente;
import br.com.jefferson.serverSocket.DataBaseThread;
import br.com.jefferson.serverSocket.ServiceThread;
import java.io.IOException;
import java.net.Socket;

public class FactoryThread {


    public ServiceThread fabricarThread(TipoCliente tipo,Socket socket ) throws IOException{
       if (tipo == TipoCliente.DATA_BASE) {
            return new DataBaseThread(socket);
        } else {
            // return new UsuarioThread(socket);
            return new DataBaseThread(socket); 
        }
    }

} 
