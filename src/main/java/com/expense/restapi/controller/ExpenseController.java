package com.expense.restapi.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.restapi.dto.ExpenseDto;
import com.expense.restapi.io.ExpenseResponse;
import com.expense.restapi.service.ExpenseService;

@RestController
@CrossOrigin("*")
public class ExpenseController {
	@Autowired
	private  ExpenseService expenseService;
	@Autowired
	private ModelMapper mapper;
	@GetMapping("/expenses")
	public List<ExpenseResponse> getExpense() {
		List<ExpenseDto> allExpense = expenseService.getAllExpense();
		List<ExpenseResponse> collect = allExpense.stream().map(expenseDto-> mapDtoToResponse(expenseDto)).collect(Collectors.toList());
		System.out.println("Mic check");
		return collect;
	}
	private ExpenseResponse mapDtoToResponse(ExpenseDto dto) {
		return mapper.map(dto, ExpenseResponse.class);
	}

}
