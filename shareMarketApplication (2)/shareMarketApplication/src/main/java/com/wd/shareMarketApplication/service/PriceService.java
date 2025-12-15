package com.wd.shareMarketApplication.service;

import java.util.List;

import com.wd.shareMarketApplication.entity.Price;
import com.wd.shareMarketApplication.model.StockPrice;

public interface PriceService {

	void addPrice(Price price ,String companyId) ;

	void getPrice();
	
	List<StockPrice> assignCurrentPrice() ;

}
