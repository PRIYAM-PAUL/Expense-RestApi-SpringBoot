package com.expense.restapi.io;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExpenseRequest {

	@NotBlank( message ="Name should not be blank")
	@Size(min = 3,message = "name should be greater than 3")
	private String name;
	
	private String note;
	@NotNull(message = "Category shouldn't be Null")
	private String category;
	@NotNull(message = "Date shouldn't be Null")
	private Date date;
	@NotNull(message = "Amount shouldn't be Null")
	private BigDecimal amount;
	
}
