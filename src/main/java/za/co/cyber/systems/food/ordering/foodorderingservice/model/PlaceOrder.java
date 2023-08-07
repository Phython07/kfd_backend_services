package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;



public class PlaceOrder {
    
    @Id
    private String id;
    private String orderNumber;
    private OrderStatus orderStatus;
    private ArrayList<String> listOfOrders;
    private List<Order> listOfOrdersObj;
    private String shopId;
    private String userId;
    private String categoryId;
    private Date date;
    private String  errorMessage;




    public PlaceOrder(String id,OrderStatus orderStatus,String orderNumber, ArrayList<String> listOfOrders, String shopId, String userId,String categoryId) {
        this.orderNumber = orderNumber;
        this.listOfOrders = listOfOrders;
        this.orderStatus = orderStatus;
        this.id = id;
        this.shopId = shopId;
        this.userId = userId;
        this.categoryId = categoryId;
     }

    public PlaceOrder(OrderStatus orderStatus,String orderNumber, ArrayList<String> listOfOrders, String shopId, String userId,String categoryId) {
        this.orderNumber = orderNumber;
        this.listOfOrders = listOfOrders;
        this.orderStatus = orderStatus;
        this.shopId = shopId;
        this.userId = userId;
        this.categoryId = categoryId;

    }

    public PlaceOrder(){

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrderNumber(){
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber){
        this.orderNumber = orderNumber;
    }

    public List<String> getListOfOrders() {
        return listOfOrders;
    }

    public void setListOfOrders(ArrayList<String> listOfOrders) {
        this.listOfOrders = listOfOrders;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getShopId() {
        return shopId;
    }

    public void setShopId(String shopId) {
        this.shopId = shopId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public PlaceOrder(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Date getDate() {
        return new Date();
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public List<Order> getListOfOrdersObj() {
        return listOfOrdersObj;
    }

    public void setListOfOrdersObj(List<Order> listOfOrdersObj) {
        this.listOfOrdersObj = listOfOrdersObj;
    }


}
