package supply_chain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import supply_chain.dto.ResponseStructure;


@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	
	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleIDNFE(IdNotFoundException exception){
		ResponseStructure<String> response = new ResponseStructure<>();
		
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage("Failure");
		response.setData(exception.getMessage());
		
		return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(NoRecordAvailableException.class)
	public ResponseEntity<ResponseStructure<String>> handleIDNFE(NoRecordAvailableException exception) {
	    ResponseStructure<String> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.NOT_FOUND.value());
	    response.setMessage("ID not found");
	    response.setData(exception.getMessage());

	    return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.NOT_FOUND);
	}	

}
