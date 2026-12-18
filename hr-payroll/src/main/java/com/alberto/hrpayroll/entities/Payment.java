package com.alberto.hrpayroll.entities;

public class Payment {

	private String workerName;
	private Double dailyIncome;
	private Integer days;

	public Payment(String workerName, Double dailyIncome, Integer days) {
		this.workerName = workerName;
		this.dailyIncome = dailyIncome;
		this.days = days;
	}

	public String getWorkerName() {
		return workerName;
	}

	public double getDailyIncome() {
		return dailyIncome;
	}

	public int getDays() {
		return days;
	}

	public double getTotal() {
		return dailyIncome * days;
	}

}
