package com.wd.shareMarketApplication.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;


@Data
@Entity
@Table(name = "price")
public class Price {

	@Id
	private String id ;
	
	private String company_id ;
	
	private double price ;
	
	@Column( nullable = false, updatable = false)
	private LocalDateTime createdAt;
}

