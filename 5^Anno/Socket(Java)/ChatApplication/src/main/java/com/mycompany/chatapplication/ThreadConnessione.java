package com.mycompany.chatapplication;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class ThreadConnessione implements Runnable {
    Socket client;
    BufferedReader in;
    ListaClient listaClient;
    String username;
    
    public ThreadConnessione(Socket client, ListaClient listaClient) throws IOException {
        this.client = client;
        this.listaClient = listaClient;
        in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        username = "null";
    }
    @Override
    public void run(){
       String messaggio;
       boolean primo = true;
       
       try{
           while(!Thread.interrupted()) {
               messaggio = in.readLine();
               if(primo){
                   username = messaggio;
                   System.out.println("[" + username + "]" + " connesso");
                   primo = false;
               } else{
                   listaClient.broadcastMessage("[" + username + "]" + ": " + messaggio, client);
               }
           }
       } catch(IOException e){
           System.out.println("Connessione interrotta con " + "[" + username + "]");
       }
    }
}
