package com.expense.restapi.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expense.restapi.dto.ExpenseDto;
import com.expense.restapi.entity.ExpenseEntity;
import com.expense.restapi.error.ResourcesNotFoundException;
import com.expense.restapi.io.ExpenseResponse;
import com.expense.restapi.repository.ExpenseRespositroy;
import com.expense.restapi.service.ExpenseService;

import jakarta.validation.Valid;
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

	@Override
	public ExpenseDto getExpenseById(String expenseId) {
		ExpenseEntity byExpenseId = expenseRespositroy.findByExpenseId(expenseId).orElseThrow(()->new ResourcesNotFoundException("No Such ELement with this ExpenseId :"+expenseId));
		return mapEntitytoDto(byExpenseId);
	}

	@Override
	public void deleteExpenseByExpenseId(String expenseId) {
		// TODO Auto-generated method stub
		ExpenseEntity byExpenseId = expenseRespositroy.findByExpenseId(expenseId).orElseThrow(()->new ResourcesNotFoundException("No Such ELement with this ExpenseId :"+expenseId));
		expenseRespositroy.delete(byExpenseId);
		
	}
	@Override
	public ExpenseDto createExpense(ExpenseDto expenseDto) {
		ExpenseEntity entity = modelMapper.map(expenseDto,ExpenseEntity.class);
		entity.setExpenseId(UUID.randomUUID().toString());
			ExpenseEntity ExpenseEntity = expenseRespositroy.save(entity);
			
		return modelMapper.map(ExpenseEntity, ExpenseDto.class);
	}

	@Override
	public ExpenseDto updateExpenseDetails(ExpenseDto expenseDto, String expenseId) {
		ExpenseEntity byExpenseId = this.expenseRespositroy.findByExpenseId(expenseId).orElse(null);
		ExpenseEntity entity = modelMapper.map(expenseDto, ExpenseEntity.class);
		entity.setId(byExpenseId.getId());
		entity.setExpenseId(byExpenseId.getExpenseId());
		entity.setCreateAt(byExpenseId.getCreateAt());
		entity.setUpdateAt(byExpenseId.getUpdateAt());
		ExpenseEntity save = this.expenseRespositroy.save(entity);
		return mapEntitytoDto(save);
	}

}
