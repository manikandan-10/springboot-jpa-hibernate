package com.ebrain.jpa.entity;


import java.sql.Date;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "t_user1")
public class User {

	@Id
	@GeneratedValue(generator = "UUID")
	@GenericGenerator(name = "UUID", strategy ="org.hibernate.id.UUIDGenerator")
	@JdbcTypeCode(SqlTypes.CHAR) 
	@Column(name = "id",updatable = false, nullable = false)
	private UUID id;
	
	@Column(name = "user_name")
	private String userName;
	
	@Column(name = "email")
	private String emailId;
	
	@Column(name = "create_date")
	private LocalDateTime createDate;
	
	@Column(name = "modified_date")
	private LocalDateTime modifiedDate;

	public UUID getId() {
		return id;
	}

	public String getUserName() {
		return userName;
	}

	public String getEmailId() {
		return emailId;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	
	
	
	
	
//	CREATE TABLE t_user1(id CHAR(36) NOT NULL,
//			user_name VARCHAR(30),
//			email VARCHAR(200),
//			create_date DATETIME,
//			modified_date DATETIME );

	
}
