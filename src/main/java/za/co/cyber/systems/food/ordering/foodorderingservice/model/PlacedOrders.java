package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;

import java.util.ArrayList;
import java.util.List;


public class PlacedOrders {

    @Id
    private String id;
    private String orderNumber;
    private String orderStatusEnum;
     private List<Order> listOfOrders;

     private boolean isDeliveryIncluded;

    private String date;

    public PlacedOrders(){}

    public PlacedOrders(String orderNumber, String orderStatusEnum, List<Order> listOfOrders, String date,boolean isDeliveryIncluded) {
        this.orderNumber = orderNumber;
        this.orderStatusEnum = orderStatusEnum;
        this.listOfOrders = listOfOrders;
        this.date = date;
        this.isDeliveryIncluded = isDeliveryIncluded;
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

    public String getOrderStatus() {
        return orderStatusEnum;
    }

    public void setOrderStatus(String orderStatusEnum) {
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

    public String getOrderStatusEnum() {
        return orderStatusEnum;
    }

    public void setOrderStatusEnum(String orderStatusEnum) {
        this.orderStatusEnum = orderStatusEnum;
    }

    public boolean isDeliveryIncluded() {
        return isDeliveryIncluded;
    }

    public void setDeliveryIncluded(boolean deliveryIncluded) {
        isDeliveryIncluded = deliveryIncluded;
    }
}
