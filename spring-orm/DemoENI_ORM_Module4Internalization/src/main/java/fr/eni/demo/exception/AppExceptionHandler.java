package fr.eni.demo.exception;

import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@ControllerAdvice
public class AppExceptionHandler {

	private MessageSource messageSource;
	@ExceptionHandler(value = {Exception.class})
	public ResponseEntity<String> captureException(Exception ex)
	{
		return new ResponseEntity<String>(ex.getMessage(), HttpStatus.NOT_ACCEPTABLE);
	}
	
//	@ExceptionHandler(value = {MethodArgumentNotValidException.class})
//	public ResponseEntity<?> captureMethodArgumentNotNull(MethodArgumentNotValidException ex, Locale locale)
//	{
//	String titlemessage= messageSource.getMessage("notvalidexception", null,locale);	
//		List<String> errors = ex.getBindingResult()
//	            .getAllErrors()
//	            .stream()
//	            .map(err -> {
//	                if (err instanceof FieldError fe) {
//	                    return fe.getField() + ": " + fe.getDefaultMessage();
//	                }
//	                return err.getDefaultMessage();
//	            })
//	            .toList();
//
//	    Map<String, Object> body = new LinkedHashMap<>();
//	    body.put(titlemessage, errors);
//
//	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
//		}
	
	@ExceptionHandler(value = { MethodArgumentNotValidException.class })
	public ResponseEntity<String> capturerMethodArgumentNotValidException(
	        MethodArgumentNotValidException ex, Locale locale) {

		String titreMsg = messageSource.getMessage("notvalidexception", null, locale);

	    String details = ex.getBindingResult()
	            .getFieldErrors()
	            .stream()
	            .map(err -> "  - " + err.getDefaultMessage())
	            .collect(Collectors.joining("\n"));

	    String message = titreMsg + "\n" + details;
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
	}
}
