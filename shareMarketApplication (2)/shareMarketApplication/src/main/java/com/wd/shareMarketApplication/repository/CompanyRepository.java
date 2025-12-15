package com.wd.shareMarketApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wd.shareMarketApplication.entity.Company;

public interface CompanyRepository extends JpaRepository<Company,String> {

}
