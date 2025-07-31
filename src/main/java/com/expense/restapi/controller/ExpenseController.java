package com.expense.restapi.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.expense.restapi.dto.ExpenseDto;
import com.expense.restapi.impl.ExpenseServiceImpl;
import com.expense.restapi.io.ExpenseRequest;
import com.expense.restapi.io.ExpenseResponse;
import com.expense.restapi.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
public class ExpenseController {

    private final ExpenseServiceImpl expenseServiceImpl;
	@Autowired
	private  ExpenseService expenseService;
	@Autowired
	private ModelMapper mapper;

    ExpenseController(ExpenseServiceImpl expenseServiceImpl) {
        this.expenseServiceImpl = expenseServiceImpl;
    }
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
	@PutMapping("/expenses/{expenseId}")
	public ExpenseResponse updateExpenseDetails(@RequestBody ExpenseRequest updateRequest,@PathVariable String expenseId) {
		ExpenseDto mapToExpenseDto = mapToExpenseDto(updateRequest);
		ExpenseDto updateExpenseDetails = this.expenseService.updateExpenseDetails(mapToExpenseDto, expenseId);
		ExpenseResponse mapDtoToResponse = mapDtoToResponse(updateExpenseDetails);
		return mapDtoToResponse;
	}
	@ResponseStatus(HttpStatus.OK)
	@GetMapping("/expenses/{expenseId}")
	public ExpenseResponse getExpenseByExpenseId(@PathVariable String expenseId) {
		ExpenseDto expenseById = expenseService.getExpenseById(expenseId);
		return mapDtoToResponse(expenseById);
	}
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@DeleteMapping("/expenses/{expenseId}")
	public void deleteExpenseByExpenseId(@PathVariable String expenseId) {
		System.out.println("checking");
		this.expenseService.deleteExpenseByExpenseId(expenseId);
	}
	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping("/expenses")
	public ExpenseResponse createExpense(@Valid @RequestBody ExpenseRequest expenseRequest) {
		ExpenseDto expenseDto =mapToExpenseDto(expenseRequest);
		 ExpenseDto expense = this.expenseServiceImpl.createExpense(expenseDto);
		return this.mapDtoToResponse(expense);
	}
	private ExpenseDto mapToExpenseDto(ExpenseRequest req) {
		return this.mapper.map(req,ExpenseDto.class);
	}
}
