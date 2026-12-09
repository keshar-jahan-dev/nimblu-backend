package com.nimblu.auth.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nimblu.auth.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
	
	@ExceptionHandler(EmailAlreadyExistsException.class)
	 public ResponseEntity<ApiResponse<Void>> handleEmailAlreadyExists(
	            EmailAlreadyExistsException ex) 
	{

	        ApiResponse<Void> response =
	                new ApiResponse<>(false, ex.getMessage(), null);

	        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	    }
	
	
	
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(
            ResourceNotFoundException ex) 
	{

        ApiResponse<Void> response =
                new ApiResponse<>(false, ex.getMessage(), null);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
	
	
	
	
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiResponse<Void>> handleGeneralException(
	            Exception ex) {

	        ApiResponse<Void> response = new ApiResponse<>(
	                false,
	                "Something went wrong",
	                null
	        );

	        return new ResponseEntity<>(
	                response,
	                HttpStatus.INTERNAL_SERVER_ERROR
	        );
	    }
	 
	 
	 
	 

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<ApiResponse<Void>> handleValidationException(
        MethodArgumentNotValidException ex) {

    FieldError fieldError = ex.getBindingResult().getFieldErrors()
            .get(0);

    String errorMessage = fieldError.getField()
            + ": " + fieldError.getDefaultMessage();

    ApiResponse<Void> response = new ApiResponse<>(
            false,
            errorMessage,
            null
    );

    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(response);
}


	
}
