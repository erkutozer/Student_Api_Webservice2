import java.io.IOException;
import com.sun.net.httpserver.HttpExchange;

@FunctionalInterface
public interface RequestHandler {

	void handle(HttpExchange exchange) throws IOException;
	
}
