package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.*;
import org.bson.types.Binary;

@Builder
@ToString
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderHistoryDto {
 private String id;
 private String orderDate;
 private String storeName;
 private String menuCategoryName;
 private String menuDescription;
 private String menuName;
 private String menuPrice;

 @JsonDeserialize
 private Binary image;

}
