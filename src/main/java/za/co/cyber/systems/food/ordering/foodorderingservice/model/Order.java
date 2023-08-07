package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import org.springframework.data.annotation.Id;


public class Order {
    @Id
    private String id;
    private String quantity;
    private String price;
    private String menuItemId;

    public Order(){}

    public Order(String quantity, String price, String menuItemId) {
        this.quantity = quantity;
        this.price = price;
        this.menuItemId = menuItemId;
     }

    public String getId() {
        return id;
    }


    public String getQuantity() {
        return quantity;
    }

    public String getPrice() {
        return price;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(String menuItemId) {
        this.menuItemId = menuItemId;
    }


}
