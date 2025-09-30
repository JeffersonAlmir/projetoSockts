package br.com.jefferson.clienteSocket;

import br.com.jefferson.constates.TipoCliente;

public abstract class ClienteSocket {
    private final String IP;
    private final int PORT;
    private final TipoCliente IDENTIFICADOR;

    public ClienteSocket( String IP, int PORT,TipoCliente IDENTIFICADOR) {
        this.IP = IP;
        this.PORT = PORT;
        this.IDENTIFICADOR = IDENTIFICADOR;
    }

    public abstract void start();

    public String getIP() {
        return IP;
    }

    public int getPORT() {
        return PORT;
    }

    public String getIDENTIFICADOR() {
        return IDENTIFICADOR.toString();
    }


   
}
