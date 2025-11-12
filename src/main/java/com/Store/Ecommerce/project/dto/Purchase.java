package com.Store.Ecommerce.project.dto;

import com.Store.Ecommerce.project.entity.Address;
import com.Store.Ecommerce.project.entity.Customer;
import com.Store.Ecommerce.project.entity.OrderItem;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.Store.Ecommerce.project.entity.Order;

import java.util.Set;

@Data
public class Purchase {
    private Customer customer;
    private Address shippingAddress;
    private Address billingAddress;
    private Order order;
    private Set<OrderItem> orderItems;
}
