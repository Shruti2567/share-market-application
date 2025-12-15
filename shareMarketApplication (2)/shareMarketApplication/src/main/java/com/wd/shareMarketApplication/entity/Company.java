package com.wd.shareMarketApplication.entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "Company")
public class Company {

	@Id
	private String company_id;
	private String company_name;
	private String address;
	private String ceo_name;
	private long number_of_employee;
	private int number_of_branches;
	private LocalDateTime date_of_establishment;
}
