package com.nit.service;

import java.util.Arrays;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service("custService")
public class CustBillGenerateServiceImpl implements ICustBillGenerateService {

	@Autowired
	private JavaMailSender sender;

	@Value("{spring.mail.username}")
	private String fromMail;

	@Override
	public String itemPurchase(String[] items, Double[] prices, String[] mails) throws Exception {

		double tBill = 0;
		for (Double d : prices) {
			tBill += d;
		}

		String msg = Arrays.toString(items) + " With Prices :: " + Arrays.toString(prices)
				+ " Purchesed WIthh BillAmount of ::" + tBill;

		String status = sendMail(msg, mails);
		return msg + "---->" + status;
	}

	private String sendMail(String msg, String[] mails) throws Exception {
		MimeMessage message = sender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message, true);
		helper.setFrom(fromMail);
		helper.setCc(mails);
		helper.setSubject("Open It To See It...");
		helper.setSentDate(new Date());
		helper.setText(msg);
		helper.addAttachment("mailBill.jpg", new ClassPathResource("mailBill.jpg"));
		sender.send(message);
		return "Mail Sent SuccessFully";
	}

}
