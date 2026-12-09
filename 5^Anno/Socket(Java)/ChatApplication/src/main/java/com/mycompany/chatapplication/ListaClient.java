package com.mycompany.chatapplication;
import java.io.IOException;
import java.net.Socket;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ListaClient  {
    private ArrayList<Socket> listaSockets;
    public ListaClient(){
        listaSockets = new ArrayList<Socket>();
    }
    public synchronized void addClient(Socket client) throws IOException{
        listaSockets.add(client);;
    }
    public synchronized void removeClient(int clientID) throws IOException{
        listaSockets.get(clientID).close();
        listaSockets.remove(clientID);
    }
    public synchronized void broadcastMessage(String messaggio, Socket client) throws IOException{
        for (Socket socket: listaSockets) {
            if(socket!=client){
                PrintWriter out = new PrintWriter(socket.getOutputStream());
                out.println(messaggio);
                out.flush();
            }
        }
    }
}
