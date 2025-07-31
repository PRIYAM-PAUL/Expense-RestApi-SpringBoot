package com.expense.restapi.error;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	
	@ResponseStatus(HttpStatus.NOT_FOUND)
	@ExceptionHandler(ResourcesNotFoundException.class)
	public ErrorObject handleNoSuchElementException(ResourcesNotFoundException ex,WebRequest req) {
		
		return new  ErrorObject(HttpStatus.NOT_FOUND.value(),ex.getMessage(),new Date(),"DATA_NOT_FOUND");		
		
	}
	
@Override
@ResponseStatus(HttpStatus.BAD_REQUEST)
protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
		HttpHeaders headers, HttpStatusCode status, WebRequest request) {

	Map<String, Object> responseErrorBody =new HashMap<>();
	List<String> errors = ex.getBindingResult().getFieldErrors().stream().map(errorField ->errorField.getDefaultMessage()).collect(Collectors.toList());
	
	responseErrorBody.put("Status_Code", HttpStatus.BAD_REQUEST.value());
	responseErrorBody.put("message",errors);
	responseErrorBody.put("timeStamp",new Date() );
	responseErrorBody.put("errorCode", "VALIDAITON_FAILED");
	return new ResponseEntity<Object>(responseErrorBody,HttpStatus.BAD_REQUEST);
}

}
