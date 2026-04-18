package com.devsuperior.desafio01.entities;

public class Order {

    private Integer code;
    private Double basic;
    private Double discount;

    public Order() {}

    public Order(Integer code, Double basic, Double discount) {
        this.code = code;
        this.basic = basic;
        this.discount = discount;
    }

    public Integer getCode() {
        return code;
    }

    public Order setCode(Integer code) {
        this.code = code;
        return this;
    }

    public Double getBasic() {
        return basic;
    }

    public Order setBasic(Double basic) {
        this.basic = basic;
        return this;
    }

    public Double getDiscount() {
        return discount;
    }

    public Order setDiscount(Double discount) {
        this.discount = discount;
        return this;
    }
}
