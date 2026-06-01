import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import com.sun.net.httpserver.HttpExchange;

public class Router {

	List<Route> routes = new ArrayList<>();
	
	public void addRoute(String method, String path, RequestHandler handler) {
		routes.add(new Route(path, method, handler));
	}

	
	public void handle(HttpExchange exchange) throws IOException {
		
		String method = exchange.getRequestMethod();
		String path = exchange.getRequestURI().getPath();
		
		for(Route r: routes) {
			
			boolean sameMethod = r.getMethod().equalsIgnoreCase(method);
			boolean samePath = r.getPath().equalsIgnoreCase(path);
			
			if(sameMethod && samePath) {
				r.getHandler().handle(exchange);
				return;
			}
			
		}
		
		String response = "Route not found";
		exchange.sendResponseHeaders(404, response.getBytes().length);
		exchange.getResponseBody().write(response.getBytes());
		exchange.close();
		
	}
	
}
