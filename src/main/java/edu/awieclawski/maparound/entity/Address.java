package edu.awieclawski.maparound.entity;

import lombok.Getter;

@Getter
public class Address {

    private String street;
    private String postalcode;
    private String county;

    public Address setStreet(String street) {
        this.street = street;
        return this;
    }

    public Address setPostalcode(String postalcode) {
        this.postalcode = postalcode;
        return this;
    }

    public Address setCounty(String county) {
        this.county = county;
        return this;
    }
}
