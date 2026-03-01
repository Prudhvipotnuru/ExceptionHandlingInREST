package com.prudhvi.ehrestapi.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptHandler {
	@ExceptionHandler(exception = StudentNotFoundException.class)
	public ResponseEntity<ExceptionInfo> exception(StudentNotFoundException snfe){
		ExceptionInfo info=new ExceptionInfo();
		info.setCode("ER001");
		info.setMessage(snfe.getMessage());
		info.setDate(LocalDateTime.now());
		return new ResponseEntity<>(info, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(exception = Exception.class)
	public ResponseEntity<ExceptionInfo> exception2(Exception ex){
		ExceptionInfo info=new ExceptionInfo();
		info.setCode("ER022");
		info.setMessage(ex.getMessage());
		info.setDate(LocalDateTime.now());
		return new ResponseEntity<>(info, HttpStatus.BAD_REQUEST);
	}
}
