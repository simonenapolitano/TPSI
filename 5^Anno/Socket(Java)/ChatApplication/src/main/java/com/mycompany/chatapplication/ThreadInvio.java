package com.mycompany.chatapplication;
import java.io.IOException;
import java.util.Scanner;
import java.net.Socket;
import java.io.PrintWriter;

public class ThreadInvio implements Runnable {
    Scanner sc ;
    PrintWriter out;
    public ThreadInvio (Socket socket) throws IOException {
        sc = new Scanner(System.in);
        out = new PrintWriter(socket.getOutputStream(), true);
    }
    
    @Override
    public void run(){
        String messaggio = "";
        boolean primo = true;
        while(!Thread.interrupted()){
            if(primo){
                System.out.print("Inserisci il tuo username: ");
            }
            messaggio = sc.nextLine();
            out.println(messaggio);
            out.flush();
            if(primo){
                System.out.println("benvenuto. Inizia a scrivere messaggi!\n");
                primo = false;
            }
        }
    }
}
