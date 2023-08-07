package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;

import java.util.Date;
import java.util.List;


public class PlacedOrders {

    @Id
    private String id;
    private String orderNumber;
    private OrderStatus orderStatus;
     private List<Order> listOfOrders;
    private String menuCategoryName;
    private String menuItemName;
    private String menuItemDescription;
     private String price;
     private String qty;

    private Date date;

    public PlacedOrders(){}

    public PlacedOrders(String orderNumber, OrderStatus orderStatus, List<Order> listOfOrders, String menuCategoryName, String menuItemName, String menuItemDescription,String price, String qty, Date date) {
        this.orderNumber = orderNumber;
        this.orderStatus = orderStatus;
        this.listOfOrders = listOfOrders;
        this.menuCategoryName = menuCategoryName;
        this.menuItemName = menuItemName;
        this.price = price;
        this.qty = qty;
        this.date = date;
        this.menuItemDescription = menuItemDescription;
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

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public List<Order> getListOfOrders() {
        return listOfOrders;
    }

    public void setListOfOrders(List<Order> listOfOrders) {
        this.listOfOrders = listOfOrders;
    }

    public String getMenuCategoryName() {
        return menuCategoryName;
    }

    public void setMenuCategoryName(String menuCategoryName) {
        this.menuCategoryName = menuCategoryName;
    }

    public String getMenuItemName() {
        return menuItemName;
    }

    public void setMenuItemName(String menuItemName) {
        this.menuItemName = menuItemName;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getMenuItemDescription() {
        return menuItemDescription;
    }

    public void setMenuItemDescription(String menuItemDescription) {
        this.menuItemDescription = menuItemDescription;
    }
}
