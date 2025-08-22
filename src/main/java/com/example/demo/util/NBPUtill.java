package com.example.demo.util;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

public class NBPUtill {

	private static final String NBP_TODAY_URL = "https://api.nbp.pl/api/exchangerates/rates/c/usd/today?format=json";
	private static final String NBP_DATE_URL_TEMPLATE = "https://api.nbp.pl/api/exchangerates/rates/c/usd/%s/?format=json";

	private static UsdPlnRate currentRate;
	private static LocalDate dateOfCurrentRate;

	public static UsdPlnRate getUsdToPlnRate() {
		LocalDate today = LocalDate.now();
		if (currentRate != null && dateOfCurrentRate != null && dateOfCurrentRate.equals(today)) {
			return currentRate;
		}
		return fetchAndCacheRate();
	}

	private static UsdPlnRate fetchAndCacheRate() {
		RestTemplate restTemplate = new RestTemplate();
		try {
			UsdPlnRate rate = fetchRate(restTemplate, NBP_TODAY_URL);
			currentRate = rate;
			dateOfCurrentRate = LocalDate.now();
			return rate;
		} catch (HttpClientErrorException.NotFound notFound) {
			// Fallback to yesterday's rate when today's table is not published yet
			String yesterday = LocalDate.now().minusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE);
			String url = String.format(NBP_DATE_URL_TEMPLATE, yesterday);
			UsdPlnRate rate = fetchRate(restTemplate, url);
			currentRate = rate;
			dateOfCurrentRate = LocalDate.now().minusDays(1);
			return rate;
		} catch (RestClientException ex) {
			throw new IllegalStateException("Failed to fetch NBP USD/PLN rate", ex);
		}
	}

	private static UsdPlnRate fetchRate(RestTemplate restTemplate, String url) {
		NbpResponse response = restTemplate.getForObject(url, NbpResponse.class);
		if (response == null || response.getRates() == null || response.getRates().isEmpty()) {
			throw new IllegalStateException("NBP response empty or missing rates");
		}
		BigDecimal bid = response.getRates().get(0).getBid();
		BigDecimal ask = response.getRates().get(0).getAsk();
		if (bid == null || ask == null) {
			throw new IllegalStateException("NBP bid/ask rate is missing");
		}
		return new UsdPlnRate(bid, ask);
	}

	public record UsdPlnRate(BigDecimal bid, BigDecimal ask) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	static class NbpResponse {
		private List<NbpRate> rates;

		public List<NbpRate> getRates() {
			return rates;
		}

		public void setRates(List<NbpRate> rates) {
			this.rates = rates;
		}
	}

	@JsonIgnoreProperties(ignoreUnknown = true)
	static class NbpRate {
		private BigDecimal bid;
		private BigDecimal ask;

		public BigDecimal getBid() {
			return bid;
		}

		public void setBid(BigDecimal bid) {
			this.bid = bid;
		}

		public BigDecimal getAsk() {
			return ask;
		}

		public void setAsk(BigDecimal ask) {
			this.ask = ask;
		}
	}
}


