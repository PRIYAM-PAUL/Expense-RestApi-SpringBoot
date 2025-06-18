package com.expense.restapi.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expense.restapi.dto.ExpenseDto;
import com.expense.restapi.entity.ExpenseEntity;
import com.expense.restapi.repository.ExpenseRespositroy;
import com.expense.restapi.service.ExpenseService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ExpenseServiceImpl implements ExpenseService {
	@Autowired
	private final ExpenseRespositroy expenseRespositroy=null;
	@Autowired
	private final ModelMapper modelMapper=null;

	@Override
	public List<ExpenseDto> getAllExpense() {
		List<ExpenseEntity> allExpense = expenseRespositroy.findAll();
		List<ExpenseDto> collect = allExpense.stream().map(entity -> mapEntitytoDto(entity)).collect(Collectors.toList());
		System.out.println(allExpense);
		return collect;
	}

	public ExpenseDto mapEntitytoDto(ExpenseEntity expenseEntity) {
		return modelMapper.map(expenseEntity, ExpenseDto.class);
	}

}
