package za.co.cyber.systems.food.ordering.foodorderingservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    private String id;
    private String userId;
    private String userType;
    private String accNumber;
    private String secret;
    private String dateCreated;
    private String dateExpired;
    private String dateModified;
    private String balance;
    private String cashin;
    private boolean withdrawable;

}
