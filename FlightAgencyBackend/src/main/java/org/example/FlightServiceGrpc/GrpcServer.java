package org.example.FlightServiceGrpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class GrpcServer {
    public static void main(String[] args) throws Exception {
        Server server = ServerBuilder.forPort(9090)
                .addService(new FlightServiceImpl())
                .build()
                .start();
        System.out.println("gRPC server started on port 9090");
        server.awaitTermination();
    }
}