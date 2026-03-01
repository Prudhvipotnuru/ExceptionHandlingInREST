package com.prudhvi.ehrestapi.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ExceptionInfo {
	private String code;
	private String message;
	private LocalDateTime date;
}
