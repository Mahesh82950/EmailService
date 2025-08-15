package com.nit.service;

public interface ICustBillGenerateService {

	public String itemPurchase(String []items,Double[] prices,String[] mails)throws Exception;
}
