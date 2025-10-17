package plswork.flightagencyserver;

import plswork.flightagencyserver.Server.Server;

public class MainServer {
    public static void main(String[] args) {
        try {
            Server.main(args); // Start the server
        } catch (Exception e) {
            System.err.println("Error starting the server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}