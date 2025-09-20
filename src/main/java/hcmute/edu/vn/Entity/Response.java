package hcmute.edu.vn.Entity;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;

//@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class Response {
	private Boolean status;

	public Response() {
		super();
	}

	public Response(Boolean status, String message, Object body) {
		super();
		this.status = status;
		this.message = message;
		this.body = body;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getBody() {
		return body;
	}

	public void setBody(Object body) {
		this.body = body;
	}

	private String message;
	private Object body;
}
