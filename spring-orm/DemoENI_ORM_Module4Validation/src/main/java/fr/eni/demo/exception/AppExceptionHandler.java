package fr.eni.demo.exception;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class AppExceptionHandler {

	@ExceptionHandler(value = {Exception.class})
	public ResponseEntity<String> captureException(Exception ex)
	{
		return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_ACCEPTABLE);
	}
	
	@ExceptionHandler(value = {MethodArgumentNotValidException.class})
	public ResponseEntity<?> captureMethodArgumentNotNull(MethodArgumentNotValidException ex)
	{
		List<String> errors = ex.getBindingResult()
	            .getAllErrors()
	            .stream()
	            .map(err -> {
	                if (err instanceof FieldError fe) {
	                    return fe.getField() + ": " + fe.getDefaultMessage();
	                }
	                return err.getDefaultMessage();
	            })
	            .toList();

	    Map<String, Object> body = new LinkedHashMap<>();
	    body.put("status", HttpStatus.BAD_REQUEST.value());
	    body.put("errors", errors);

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
		}
}
