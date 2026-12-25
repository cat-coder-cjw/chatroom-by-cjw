package com.cjw.chatroom.client;

import java.io.IOException;
import java.net.Socket;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ChatClient {
    public static void main(String[] args) throws IOException{

        Socket socket = new Socket("127.0.0.1",8888);
        System.out.println("成功连接服务器！");

        BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader serverReader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
        String message;

        while((message=consoleReader.readLine())!=null) {

            if(message.equals("exit")) {
                break;
            }

            writer.println(message);

            String reply = serverReader.readLine();

            System.out.println("服务器回复："+reply);
        }
        socket.close();
        System.out.println("已断开服务器连接！");

    }
}
