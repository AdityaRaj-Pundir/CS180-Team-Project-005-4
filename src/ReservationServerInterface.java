import java.io.IOException;
import java.net.Socket;

public interface ReservationServerInterface {
    void startServer(int port) throws IOException;
    void stopServer() throws IOException;
    void handleClient(Socket clientSocket);
}
