//package org.example.FlightServiceGrpc;
//
//import io.grpc.ManagedChannel;
//import io.grpc.ManagedChannelBuilder;
//import org.example.grpc.FlightServiceGrpc;
//import org.example.FlightServiceGrpc.FlightRequest;
//import org.example.FlightServiceGrpc.FlightResponse;
//
//public class GrpcClient {
//    public static void main(String[] args) {
//        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
//                .usePlaintext()
//                .build();
//        FlightServiceGrpc.FlightServiceBlockingStub stub = FlightServiceGrpc.newBlockingStub(channel);
//
//        FlightRequest request = FlightRequest.newBuilder().setId(1).build();
//        FlightResponse response = stub.getFlight(request);
//
//        System.out.println("Flight: " + response.getDestination());
//        channel.shutdown();
//    }
//}