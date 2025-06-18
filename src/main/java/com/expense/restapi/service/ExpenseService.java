package com.expense.restapi.service;

import java.util.List;

import com.expense.restapi.dto.ExpenseDto;

public interface ExpenseService {
	
	List<ExpenseDto> getAllExpense();

}
