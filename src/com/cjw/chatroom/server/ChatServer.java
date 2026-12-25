package com.cjw.chatroom.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ChatServer {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(8888);
        List<ClientHandler> clients = Collections.synchronizedList(new ArrayList<>());
        int clientNumber=0;
        BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("服务器启动，正在等待客户端连接");

        Thread adminThread = new Thread(()-> {
            try {
                String message;

                while((message = consoleReader.readLine())!=null) {

                    synchronized (clients) {
                        for (ClientHandler  client : clients) {
                            client.sendMessage("管理员:"+message);
                        }
                    }

                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        adminThread.start();

        while(true) {

            Socket socket = serverSocket.accept();

            clientNumber++;
            char clientName = (char)('A'+clientNumber-1);

            System.out.println("客户端"+clientName+"连接成功！");

            ClientHandler handler = new ClientHandler(socket, clients, clientName);

            Thread thread = new Thread(handler);

            thread.start();

        }
    }
}