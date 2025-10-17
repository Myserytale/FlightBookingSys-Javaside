package org.example.FlightServiceGrpc;

import io.grpc.stub.StreamObserver;
import org.example.grpc.FlightServiceGrpc;
import org.example.grpc.FlightServiceProto;

public class FlightServiceImpl extends FlightServiceGrpc.FlightServiceImplBase {
    @Override
    public void getFlight(FlightServiceProto.FlightRequest request, StreamObserver<FlightServiceProto.FlightResponse> responseObserver) {
        // Fetch flight from your repository
        // Example:
        FlightServiceProto.FlightResponse response = FlightServiceProto.FlightResponse.newBuilder()
                .setId(request.getId())
                .setDestination("Paris")
                .setDepartureTime("2024-06-10T10:00")
                .setAirport("CDG")
                .setAvailableSeats(100)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}