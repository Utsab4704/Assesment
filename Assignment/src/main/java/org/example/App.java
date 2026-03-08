package org.example;

import org.example.dao.CustomerDAO;
import org.example.model.Customer;
import org.example.model.Order;

import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        CustomerDAO customerDAO = new CustomerDAO();
        Customer customer = new Customer("Utsab", "utsab.mahato20072003@gmail.com", "Male", 8637399246L, LocalDate.now());
        Order order = new Order("ORD4704", "Lenovo", 1, 150000, LocalDate.now());

        customer.setOrder(order);
        order.setCustomer(customer);

        customerDAO.insertCustomer(customer);

        Customer c = customerDAO.getCustomerById(1);
        System.out.println(c.getCustomerName());

        Customer c_email = customerDAO.getCustomerByEmail("utsab.mahato20072003@gmail.com");
        System.out.println(c_email.getCustomerName());

    }
}