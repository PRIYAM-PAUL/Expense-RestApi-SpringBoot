package com.expense.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.expense.restapi.entity.ExpenseEntity;

@Repository
public interface ExpenseRespositroy extends JpaRepository<ExpenseEntity, Long> {

}
