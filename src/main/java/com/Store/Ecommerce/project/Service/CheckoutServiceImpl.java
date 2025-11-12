package com.Store.Ecommerce.project.Service;

import com.Store.Ecommerce.project.dao.CustomerRepository;
import com.Store.Ecommerce.project.dto.Purchase;
import com.Store.Ecommerce.project.dto.PurchaseResponse;
import com.Store.Ecommerce.project.entity.Customer;
import com.Store.Ecommerce.project.entity.OrderItem;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import com.Store.Ecommerce.project.entity.Order;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{
    private CustomerRepository customerRepository;

    @Autowired
    public CheckoutServiceImpl(CustomerRepository customerRepository){
        this.customerRepository=customerRepository;

    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        //retrieve the order info from dto
        Order order= (Order) purchase.getOrder();
        
        //generate tracking number
        String orderTrackingNumber=generateOrderTrackingNumber();
        
        //populate order with orderItems
        Set<OrderItem> orderItems=purchase.getOrderItems();
        orderItems.forEach(item->order.add(item));

        //populate order with billingAddress and shippingAddress
        order.setBillingAddress(purchase.getBillingAddress());
        order.setShippingAddress(purchase.getShippingAddress());

        //populate customer with order
        Customer customer=purchase.getCustomer();
        customer.add(order);

        //save to the database
        customerRepository.save(customer);

        //return a response
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        //genrate a random UUID number (UUID versio-4)
        return  UUID.randomUUID().toString();
    }
}
