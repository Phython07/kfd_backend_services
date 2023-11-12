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
    private String depositAmount;
    private String creditAmount;
    private String debitAmount;
    private String accountId;
    private String userid;
    private boolean searchUserId = true;
}
