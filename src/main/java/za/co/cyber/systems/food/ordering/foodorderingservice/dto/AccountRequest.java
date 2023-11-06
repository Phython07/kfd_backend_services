package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import lombok.*;

@Builder
@ToString
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequest {

    private String sessionId;
    private String accNumber;
}
