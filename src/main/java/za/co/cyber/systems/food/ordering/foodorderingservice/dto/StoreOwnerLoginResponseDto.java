package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StoreOwnerLoginResponseDto {

  private boolean isAuthenticated;
  private String message;
  private String shopSession;
  private String shopName;

}
