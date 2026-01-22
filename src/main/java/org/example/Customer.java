package org.example;

import java.util.Objects;

public class Customer extends Person {
    private String address;


    public Customer(int id, String name, String address) {
        super(id, name);
        this.address = address;
    }


    public String getAddress() {
        return address;
    }

    public void updateAddress(String newAddress) {
        this.address = newAddress;
        System.out.println(name + " адрес обновлён на: " + newAddress);
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer customer = (Customer) o;
        return id == customer.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
