package com.cjw.chatroom.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(8888);
        System.out.println("服务器启动，正在等待客户端连接");

        while(true) {

            Socket socket = serverSocket.accept();
            System.out.println("客户端连接成功！");

            ClientHandler handler = new ClientHandler(socket);

            Thread thread = new Thread(handler);

            thread.start();

        }
    }
}