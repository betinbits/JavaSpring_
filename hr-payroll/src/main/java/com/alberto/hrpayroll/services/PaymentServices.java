package com.alberto.hrpayroll.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.alberto.hrpayroll.entities.Payment;
import com.alberto.hrpayroll.entities.Worker;

@Service
public class PaymentServices {
	
	@Value("${hr-worker.host}")
	private String workerHost;
	

	private final RestClient restClient;

	public PaymentServices(RestClient restClient) {
		this.restClient = restClient;
	}
	
	public Payment getPayment(long workerId, int days) {
		Worker worker = restClient.get()
				.uri(workerHost + "/workers/{id}", workerId)
				.retrieve()
				.body(Worker.class);
		
		return new Payment(worker.getName(), worker.getDailyIncome(), days);
   }
}
