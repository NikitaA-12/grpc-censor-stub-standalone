import com.alfabank.grpc.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class GrpcClientTest {
    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
            .usePlaintext()
            .build();

        CensorCheckServiceGrpc.CensorCheckServiceBlockingStub stub = 
            CensorCheckServiceGrpc.newBlockingStub(channel);

        CensorCheckResponse response = stub.censorCheck(CensorCheckRequest.newBuilder().build());
        
        System.out.println("Response from server:");
        System.out.println(response);

        channel.shutdown();
    }
}