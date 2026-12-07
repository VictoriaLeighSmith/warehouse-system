package com.warehousesystem.rest.order;

import com.warehousesystem.rest.customer.Customer;
import com.warehousesystem.rest.customer.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final OrderBST orderBST;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.orderBST = new OrderBST();
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order createOrder(Order order) {
        Customer customerFromRequest = order.getCustomer();

        if (customerFromRequest == null || customerFromRequest.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer ID is required.");
        }

        Long customerID = customerFromRequest.getId();

        Customer customer = customerRepository.findById(customerID).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        Order newOrder = new Order();
        newOrder.setCustomer(customer);
        newOrder.setOrderDate(LocalDate.now());
        newOrder.setPriorityLevel(order.getPriorityLevel());

        Order savedOrder = orderRepository.save(newOrder);
        orderBST.insert(savedOrder);

        return savedOrder;
    }

    public List<Order> getOrdersInPriorityOrder() {
        return orderBST.inOrder();
    }

    public Order getHighestPriorityOrder() {
        return orderBST.findHighest();
    }

    public Order getLowestPriorityOrder() {
        return orderBST.findLowest();
    }
}
