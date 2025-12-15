package com.wd.shareMarketApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.wd.shareMarketApplication.service.PriceService;

@Controller
public class PriceController {

	@Autowired
	private PriceService priceService ;
	
	
	@GetMapping("/home")
	public String getHome(Model model) {
		model.addAttribute("listOfStockprice",priceService.assignCurrentPrice() ) ;
		return "home" ;
	}
	
	@GetMapping("/update-price/{id}")
	public String getUpdatePricePage(@PathVariable(value = "id") String id,Model model)
	{
		model.addAttribute("id", id) ;
		return "update-price" ;
	}
}
