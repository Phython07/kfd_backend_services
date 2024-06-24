package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import lombok.*;

@Builder
@ToString
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderStatusDetailsDto {
 private String id;
 private String orderDate;
 private String orderNumber;
 private String orderStatus;
 private String orderDescription;
 private String storeName;

 private String orderMessage;
 private String menuCategoryName;
 private String menuDescription;
 private String menuName;
 private String orderPrice;

}
