//package com.itp.shopping.exception;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import com.itp.shopping.util.APIError;
//
//@ControllerAdvice
//public class GlobalExcpetionHandler {
//
//	@ExceptionHandler(RuntimeException.class)
//	public ResponseEntity<String> handleRuntimeException(RuntimeException ex) 
//	{
//		return new ResponseEntity<>("GEH-"+ex.getMessage(), HttpStatus.BAD_REQUEST);
//	}
//	
//	@ExceptionHandler(MethodArgumentNotValidException.class)
//	public ResponseEntity<List<APIError>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) 
//	{
//	    List<APIError> errors = new ArrayList<>();	//[{},{}]
//
//	    ex.getBindingResult().getFieldErrors().forEach(error -> {
//	        APIError apiError = new APIError(		//{}
//	                error.getDefaultMessage(),
//	                error.getField(),
//	                error.getRejectedValue()
//	        );
//	        errors.add(apiError);
//	    });
//
//	    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
//
//	}
//}
