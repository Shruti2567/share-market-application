package com.wd.shareMarketApplication.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wd.shareMarketApplication.entity.Company;
import com.wd.shareMarketApplication.repository.CompanyRepository;
import com.wd.shareMarketApplication.service.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService{

	@Autowired
	private CompanyRepository companyRepository ;
	@Override
	public List<Company> getAllCompany() {
		
		List<Company> companies =companyRepository.findAll() ;
		if (companies!=null) {
			return companies ;
		}
		throw new RuntimeException("No Companies") ;
	}

}
