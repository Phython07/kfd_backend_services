package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class LoginResponseDto {

  private boolean isAuthenticated;
  private String message;
  private String sessionId;
  private String username;
  private String validTill;//todo valid for 30minutes session fix

}
