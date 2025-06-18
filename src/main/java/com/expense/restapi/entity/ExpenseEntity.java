package com.expense.restapi.entity;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="expenses")
public class ExpenseEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(unique = true)
	private String expenseId;
	private String name;

	private String note;
	private String category;
	
	private Date date;
	private BigDecimal amount;
	@CreationTimestamp
	@Column(nullable = false,updatable = false)
	private Timestamp createAt;
	@UpdateTimestamp
	private Timestamp updateAt;
	@Override
	public String toString() {
		return "ExpenseEntity [id=" + id + ", expenseId=" + expenseId + ", name=" + name + ", note=" + note
				+ ", category=" + category + ", date=" + date + ", amount=" + amount + ", createAt=" + createAt
				+ ", updateAt=" + updateAt + "]";
	}
	public ExpenseEntity(long id, String expenseId, String name, String note, String category, Date date,
			BigDecimal amount, Timestamp createAt, Timestamp updateAt) {
		super();
		this.id = id;
		this.expenseId = expenseId;
		this.name = name;
		this.note = note;
		this.category = category;
		this.date = date;
		this.amount = amount;
		this.createAt = createAt;
		this.updateAt = updateAt;
	}
	public ExpenseEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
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
}
