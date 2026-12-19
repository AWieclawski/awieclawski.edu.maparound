package edu.awieclawski.maparound.entity;

import lombok.Getter;

@Getter
public class DeliveryAddress {

    private String forename;
    private String surname;
    private String street;
    private String postalcode;
    private String county;

    public DeliveryAddress setForename(String forename) {
        this.forename = forename;
        return this;
    }

    public DeliveryAddress setSurname(String surname) {
        this.surname = surname;
        return this;
    }

    public DeliveryAddress setStreet(String street) {
        this.street = street;
        return this;
    }

    public DeliveryAddress setPostalcode(String postalcode) {
        this.postalcode = postalcode;
        return this;
    }

    public DeliveryAddress setCounty(String county) {
        this.county = county;
        return this;
    }
}
