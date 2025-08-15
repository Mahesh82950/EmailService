package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.service.CustBillGenerateServiceImpl;
import com.nit.service.ICustBillGenerateService;

@SpringBootApplication
public class SpringBootMailProj001SendMailsApplication {

	public static void main(String[] args) {
		ApplicationContext ctx= SpringApplication.run(SpringBootMailProj001SendMailsApplication.class, args);
		ICustBillGenerateService service=ctx.getBean("custService", CustBillGenerateServiceImpl.class);
		
		String str;
		try {
			str = service.itemPurchase(new String[] {"pant","shirts","shoes"}, new Double[] {2100.0,1500.0,3000.0},new String[] {"mahipatil56795@gmail.com"});
			System.out.println(str);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		((ConfigurableApplicationContext) ctx).close();
	}

}
