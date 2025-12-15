package com.wd.shareMarketApplication.model;

public class StockPrice {

	private String companyId;

	private String companyName;

	private double price;

	public StockPrice() {
		super();
	}

	public StockPrice(String companyId, String companyName, double price) {
		super();
		this.companyId = companyId;
		this.companyName = companyName;
		this.price = price;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "StockPrice [companyId=" + companyId + ", companyName=" + companyName + ", price=" + price + "]";
	}

}
