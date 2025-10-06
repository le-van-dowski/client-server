package it.terenzi;

import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception{
        System.out.println("Hello world!");
        Scanner scanner =new Scanner(System.in);
        String ip="";
        int port =0;
        System.out.println(" ip server : ");
        ip = scanner.nextLine();
        System.out.println("porta : ");
        port =Integer.parseInt(scanner.nextLine());
        Socket s =new Socket(ip ,port);
        scanner.close();

    }
}