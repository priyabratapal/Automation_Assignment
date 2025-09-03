package Pojo;

import Pojo.*;

public class data {
	private currentPrice current_price;
    private currentPrice market_cap;
    private currentPrice total_volume;
    private double price_change_percentage_24h;

    public currentPrice getCurrent_price() {
        return current_price;
    }

    public void setCurrent_price(currentPrice current_price) {
        this.current_price = current_price;
    }

    public currentPrice getMarket_cap() {
        return market_cap;
    }

    public void setMarket_cap(currentPrice market_cap) {
        this.market_cap = market_cap;
    }

    public currentPrice getTotal_volume() {
        return total_volume;
    }

    public void setTotal_volume(currentPrice total_volume) {
        this.total_volume = total_volume;
    }

    public double getPrice_change_percentage_24h() {
        return price_change_percentage_24h;
    }

    public void setPrice_change_percentage_24h(double price_change_percentage_24h) {
        this.price_change_percentage_24h = price_change_percentage_24h;
    }

}
