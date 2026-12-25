package com.cjw.chatroom.server;

import java.net.Socket;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.List;

//专门处理一个客户端的通信
public class ClientHandler implements Runnable {

    private Socket socket;
    private List<ClientHandler> clients;
    private PrintWriter writer;
    private String clientName;

    public ClientHandler(Socket socket, List<ClientHandler> clients, char clientName) {
        this.socket=socket;
        this.clients=clients;
        this.clientName="客户端"+clientName;
    }

    public void sendMessage(String message) {
        writer.println(message);
    }

    @Override
    public void run() {
        boolean registered=false;
        try {
            //外层try-catch：处理可能出现的IOException

            try (
                    //内层try-with-resources：负责自动关闭资源

                    Socket clientSocket = socket;       //把客户端持有的Socket也交给try-with-resources管理
                    BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                    PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true)
                    //使用局部变量output声明输出流，让try-with-resources自动管理和关闭它
                    //不能直接使用writer=、、、，因为try-with-resources的括号内需要资源声明

            ) {

                //将同一输出流对象赋值给成员变量writer，
                //这样sendMessage（）方法也能访问它，实现服务器主动发送消息
                this.writer=output;
                clients.add(this);
                registered=true;
                writer.println("欢迎连接聊天室！");

                String message;

                while ((message = reader.readLine()) != null) {
                    System.out.println(clientName + "发送消息：" + message);
                    writer.println("你好，"+clientName);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (registered) {
                clients.remove(this);
                System.out.println(clientName + "离开聊天室，当前在线人数：" + clients.size());
            }
        }
    }

}
