package com.mycompany.chatapplication;
import java.io.IOException;
import java.util.ArrayList;
import java.net.ServerSocket;
import java.net.Socket;


public class ServerMain {
    public static void main(String[] args) {
        final int PORT = 5500;
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            ArrayList<Thread> listaThreadconnessioni = new ArrayList<Thread>();
            ListaClient listaClient = new ListaClient();
            System.out.println("Server aperto");
            System.out.println("In attesa di connessioni...");
            while(true){
                Socket nuovoClient = serverSocket.accept();
                listaClient.addClient(nuovoClient);
                Thread connessioniThread = new Thread(new ThreadConnessione(nuovoClient, listaClient));
                listaThreadconnessioni.add(connessioniThread);
                listaThreadconnessioni.get(listaThreadconnessioni.size()-1).start();
            }
        } catch (IOException e) {
            System.out.println("Errore di connessione");
        }
    }
}
