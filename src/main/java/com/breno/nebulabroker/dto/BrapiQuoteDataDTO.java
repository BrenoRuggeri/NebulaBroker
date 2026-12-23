package com.breno.nebulabroker.dto;

import java.math.BigDecimal;

public record BrapiQuoteDataDTO(String shortName, String longName, BigDecimal regularMarketPrice) {

}
