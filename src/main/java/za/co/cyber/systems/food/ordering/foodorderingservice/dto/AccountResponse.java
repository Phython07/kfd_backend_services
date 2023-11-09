package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import lombok.*;

@Builder
@ToString
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponse {

    private String balance;
    private String cashin;
    private String accNumber;
    private String dateCreated;
    private String dateExpired;
    private String dateModified;
    private String message;
}
