package za.co.cyber.systems.food.ordering.foodorderingservice.dto;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class WithdrawalRequestDto {
    private String shopId;
    private String balance;
    private String withdrawalAmount;
    private String accountNumber;
    private String dateCreated;
    private String dateModified;
    private String dateExpired;
    private boolean isDebited;
    private boolean isProcessed;
    private String currentStatus;
    private String reference;




}
