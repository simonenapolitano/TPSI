package com.mycompany.chatapplication;
import java.io.IOException;
import java.net.Socket;

public class ClientMain {
    public ClientMain(){
        Socket clientSocket;
        try {
            clientSocket = new Socket("127.0.0.1", 5500);
            Thread invioThread = new Thread(new ThreadInvio(clientSocket));
            Thread riceviThread = new Thread(new ThreadRicevi(clientSocket));
            invioThread.start();
            riceviThread.start();
        } catch(IOException e){
            System.out.println("<!> Impossibile connettersi al server. Prova un altro indirizzo ip! <!>");
        }
    }
    
    public static void main(String[] args) {
        new ClientMain();
    }
}
