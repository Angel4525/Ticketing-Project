package com.cydeo.entity;

import com.cydeo.service.KeycloakService;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class BaseEntityListener {

    private final KeycloakService keycloakService;

    public BaseEntityListener(KeycloakService keycloakService) {
        this.keycloakService = keycloakService;
    }

    @PrePersist
    private void onPrePersist(BaseEntity baseEntity){
        String username= keycloakService.getLoggedInUserName();

        if(username!= null && !username.equals("anonymour")){
            baseEntity.setInsertDateTime(LocalDateTime.now());
            baseEntity.setLastUpdateDateTime(LocalDateTime.now());
            baseEntity.setInsertUserUsername(username);
            baseEntity.setLastUpdateUserUsernmae(username);
        }
    }

    @PreUpdate
    private void onPreUpdate(BaseEntity baseEntity){

        String username= keycloakService.getLoggedInUserName();

        if(username!= null && !username.equals("anonymour")) {

            baseEntity.setLastUpdateDateTime(LocalDateTime.now());
            baseEntity.setLastUpdateUserUsernmae(username);
        }
    }
}
