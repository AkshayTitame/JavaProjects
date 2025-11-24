package com.customer;

import java.util.Comparator;

public class Customer
{
    private Integer customerNumber;
    private String customerName;
    private Double customerBill;

    public Customer(Integer customerNumber, String customerName, Double customerBill)
    {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerBill = customerBill;
    }


    @Override
    public String toString() {
        return "Customer{" +
                "customerNumber=" + customerNumber +
                ", customerName='" + customerName + '\'' +
                ", customerBill=" + customerBill +
                '}';
    }

    public Integer getCustomerNumber() {
        return customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Double getCustomerBill() {
        return customerBill;
    }
}
