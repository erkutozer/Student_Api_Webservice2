
public class Route {

	
	private String path;
	
	private String method;
	
	private RequestHandler handler;
	
	
	public Route(String path, String method, RequestHandler handler) {
		this.path = path;
		this.method = method;
		this.handler = handler;
	}
	
	
	public String getPath() {
		return path;
	}
	
	public String getMethod() {
		return method;
	}
	
	public RequestHandler getHandler() {
		return handler;
	}
	
}
