package com.wd.shareMarketApplication.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wd.shareMarketApplication.entity.Company;
import com.wd.shareMarketApplication.entity.Price;
import com.wd.shareMarketApplication.model.StockPrice;
import com.wd.shareMarketApplication.repository.CompanyRepository;
import com.wd.shareMarketApplication.repository.PriceRepository;
import com.wd.shareMarketApplication.service.PriceService;

@Service
public class PriceServiceImpl implements PriceService  {

	@Autowired
	private PriceRepository priceRepository;
	
	@Autowired
	private CompanyRepository companyRepository;
	
	@Override
	public void addPrice(Price price ,String companyId) {
		
		Random random = new Random();
		int randomNumber = random.nextInt(999);
		String priceId=companyId +randomNumber;
		price.setId(priceId);
		price.setCompany_id(companyId);
		price.setCreatedAt(LocalDateTime.now());
		priceRepository.save(price) ;
	}
	
	public void updatePrice(String priceID, double price) {
		
	}

	@Override
	public void getPrice() {
		
	}

	@Override
	public List<StockPrice> assignCurrentPrice() {

	    List<Company> companies = companyRepository.findAll();
	    List<Price> prices = priceRepository.findAll();

	    List<StockPrice> result = new ArrayList<>();

	    for (Company company : companies) {

	        Price latestPrice = null;

	        for (Price price : prices) {

	            if (price.getCompany_id().equals(company.getCompany_id())) {

	                if (latestPrice == null) {
	                    latestPrice = price;
	                }
	                else if (price.getCreatedAt().isAfter(latestPrice.getCreatedAt())) {
	                    latestPrice = price;
	                }
	            }
	        }
	        if (latestPrice != null) {
	            StockPrice stockPrice = new StockPrice();
	            stockPrice.setCompanyId(company.getCompany_id());
	            stockPrice.setCompanyName(company.getCompany_name());
	            stockPrice.setPrice(latestPrice.getPrice());

	            result.add(stockPrice);
	        }
	    }
	    return result;
	}


	

}
