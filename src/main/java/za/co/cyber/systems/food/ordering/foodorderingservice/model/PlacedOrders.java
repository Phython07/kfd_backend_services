package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;

import java.util.ArrayList;
import java.util.List;


public class PlacedOrders {

    @Id
    private String id;
    private String orderNumber;
    private OrderStatusEnum orderStatusEnum;
     private List<Order> listOfOrders;

    private String date;

    public PlacedOrders(){}

    public PlacedOrders(String orderNumber, OrderStatusEnum orderStatusEnum, List<Order> listOfOrders, String date) {
        this.orderNumber = orderNumber;
        this.orderStatusEnum = orderStatusEnum;
        this.listOfOrders = listOfOrders;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public OrderStatusEnum getOrderStatus() {
        return orderStatusEnum;
    }

    public void setOrderStatus(OrderStatusEnum orderStatusEnum) {
        this.orderStatusEnum = orderStatusEnum;
    }

    public List<Order> getListOfOrders() {
        if(listOfOrders == null){
            listOfOrders = new ArrayList<>();
        }
        return listOfOrders;
    }

    public void setListOfOrders(List<Order> listOfOrders) {
        this.listOfOrders = listOfOrders;
    }


    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


}
