package com.fabiha.sms.model;

public class Address {
    private String street;
    private String city;
    private String country;

    public Address(String street, String city, String country) {
        this.street = street;
        this.city = city;
        this.country = country;
    }

    public Address(String addressString){
       if (addressString != null && !addressString.isBlank()){
           String[] parts = addressString.split(",");
           if (parts.length == 3){
               this.street = parts[0].trim();
               this.city = parts[1].trim();
               this.country = parts[2].trim();
           }
       }
    }

    @Override
    public String toString() {
        return street + "," + city + "," + country;
    }
}
