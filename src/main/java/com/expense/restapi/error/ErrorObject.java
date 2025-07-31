package com.expense.restapi.error;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
public class ErrorObject{

	private Integer statusCode;
	private String message;
	private Date timeStamp;
	private String errorCode;
	public ErrorObject(Integer statusCode, String message, Date timeStamp, String errorCode) {
		super();
		this.statusCode = statusCode;
		this.message = message;
		this.timeStamp = timeStamp;
		this.errorCode = errorCode;
	}
	
}
