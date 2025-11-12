package com.Store.Ecommerce.project.Service;

import com.Store.Ecommerce.project.dto.Purchase;
import com.Store.Ecommerce.project.dto.PurchaseResponse;

public interface CheckoutService {
    PurchaseResponse placeOrder(Purchase purchase);
}
