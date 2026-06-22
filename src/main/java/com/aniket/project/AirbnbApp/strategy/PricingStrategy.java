package com.aniket.project.AirbnbApp.strategy;

import com.aniket.project.AirbnbApp.entities.Inventory;

import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
