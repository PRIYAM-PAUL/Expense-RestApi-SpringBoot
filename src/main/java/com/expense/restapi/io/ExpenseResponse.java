package com.expense.restapi.io;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import org.springframework.web.bind.annotation.ResponseBody;


@ResponseBody
public class ExpenseResponse {
	public ExpenseResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ExpenseResponse(String expenseId, String name, String note, String category, Date date, BigDecimal amount,
			Timestamp createAt, Timestamp updateAt) {
		super();
		this.expenseId = expenseId;
		this.name = name;
		this.note = note;
		this.category = category;
		this.date = date;
		this.amount = amount;
		this.createAt = createAt;
		this.updateAt = updateAt;
	}
	public String getExpenseId() {
		return expenseId;
	}
	public void setExpenseId(String expenseId) {
		this.expenseId = expenseId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public Timestamp getCreateAt() {
		return createAt;
	}
	public void setCreateAt(Timestamp createAt) {
		this.createAt = createAt;
	}
	public Timestamp getUpdateAt() {
		return updateAt;
	}
	public void setUpdateAt(Timestamp updateAt) {
		this.updateAt = updateAt;
	}
	private String expenseId;
	private String name;
	private String note;
	private String category;
	private Date date;
	private BigDecimal amount;
	private Timestamp createAt;
	private Timestamp updateAt;


}
