//package org.example.Server;
//
//import java.io.*;
//import java.net.*;
//import java.util.*;
//
//public class Server {
//    private static final int PORT = 12345;
//    private static final List<PrintWriter> clientWriters = Collections.synchronizedList(new ArrayList<>());
//
//    public static void main(String[] args) {
//        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
//            System.out.println("Server is running on port " + PORT);
//            while (true) {
//                Socket clientSocket = serverSocket.accept();
//                new Thread(new ClientHandler(clientSocket)).start();
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    static class ClientHandler implements Runnable {
//        private final Socket socket;
//
//        public ClientHandler(Socket socket) {
//            this.socket = socket;
//        }
//
//        @Override
//        public void run() {
//            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
//                synchronized (clientWriters) {
//                    clientWriters.add(out);
//                }
//                String message;
//                while ((message = in.readLine()) != null) {
//                    System.out.println("Received: " + message);
//                    broadcast(message);
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//
//        private void broadcast(String message) {
//            synchronized (clientWriters) {
//                for (PrintWriter writer : clientWriters) {
//                    writer.println(message);
//                }
//            }
//        }
//    }
//}