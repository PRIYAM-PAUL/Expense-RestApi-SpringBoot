package com.expense.restapi.service;

import java.util.List;

import com.expense.restapi.dto.ExpenseDto;
import com.expense.restapi.entity.ExpenseEntity;

public interface ExpenseService {
	
	List<ExpenseDto> getAllExpense();
	ExpenseDto getExpenseById(String ExpenseId);
	void deleteExpenseByExpenseId(String expenseId);
	ExpenseDto createExpense(ExpenseDto expenseDto);
	ExpenseDto updateExpenseDetails(ExpenseDto expenseDto,String expenseId);
}
