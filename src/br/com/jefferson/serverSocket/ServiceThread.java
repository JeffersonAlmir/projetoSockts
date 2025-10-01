package br.com.jefferson.serverSocket;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public abstract class ServiceThread extends Thread{  
   
    private final  ObjectOutputStream objectOutput;
    private final  ObjectInputStream objectInput;
    

   
    public ServiceThread(ObjectOutputStream objectOutput, ObjectInputStream objectInput) {
        this.objectOutput = objectOutput;
        this.objectInput = objectInput;
    }


    public ObjectOutputStream getObjectOutput() {
        return objectOutput;
    }


    public ObjectInputStream getObjectInput() {
        return objectInput;
    }


    @Override
    public abstract  void run();

   



}
