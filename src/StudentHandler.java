import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class StudentHandler implements HttpHandler {

	
	private Gson gson;
	
	private StudentService studentService;
	
	private Router router;
	
	public StudentHandler() {
		
		gson = new Gson();
		
		studentService = new StudentService();
		
		router = new Router();
		
		router.addRoute("GET", "/students", this::getAllStudents);
		router.addRoute("POST", "/students", this::addStudents);
		router.addRoute("DELETE", "/students", this::deleteStudents);
	}
	
	
	@Override
	public void handle(HttpExchange exchange) throws IOException {
		router.handle(exchange);
	}
	
	public void sendJson(HttpExchange exchange , int statusCode , String body) throws IOException{
		
		byte[] bytes = body.getBytes();
		
		exchange.getResponseHeaders().set("Content-Type", "application/json");
		
		exchange.sendResponseHeaders(statusCode, bytes.length);
		
		exchange.getResponseBody().write(bytes);
		exchange.close();
	}
	
	
	public void getAllStudents(HttpExchange exchange) throws IOException {
		
		List<Student> students  = studentService.getAllStudents();
		
		String body = new String(gson.toJson(students));
		
		System.out.println("Tüm öğrenciler: " + body);
		
		sendJson(exchange, 200, body);
		
	}
	
	public void addStudents(HttpExchange exchange) throws IOException {
		
		InputStream is = exchange.getRequestBody();
		
		String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
		
		Student student = gson.fromJson(body, Student.class);
		
		String error = studentService.addStudents(student);
		
		if(error != null) {
			sendJson(exchange, 400, "{\"error\":\"" + error + "\"}");
		}
		else {
			sendJson(exchange, 201,  body);
		}
		
	}
	
	public void deleteStudents(HttpExchange exchange) throws IOException {
		
		String query = exchange.getRequestURI().getQuery();
		
		if(query == null || !query.startsWith("id=")) {
			sendJson(exchange, 400, "{\"error\":\"id parametresi gerekli\"}");
		}
		
		int id = Integer.parseInt(query.split("=")[1]);
		
		String error = studentService.deleteStudents(id);
		
		if(error != null) {
			sendJson(exchange, 404, "{\"error\":\"" + error + "\"}");
		}
		else {
			sendJson(exchange, 200, "{\"message\":\"Öğrenci silindi\",\"id\":" + id + "}");
		}
		
	}
	
}
