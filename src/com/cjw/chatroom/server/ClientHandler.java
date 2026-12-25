package com.cjw.chatroom.server;

import java.net.Socket;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

//专门处理一个客户端的通信
public class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket=socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter writer = new PrintWriter(socket.getOutputStream(),true);
            String message;

            while((message=reader.readLine())!=null) {
                System.out.println("收到客户端消息：" + message);
                writer.println("你好，客户端");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
