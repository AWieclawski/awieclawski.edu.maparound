package edu.awieclawski.maparound.dto;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class UserTypeDTO {

    private final UserDTO userData;

    private final UserType userType;


    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UserTypeDTO(@JsonProperty("userData") UserDTO userData, @JsonProperty("userType") UserType userType) {
        this.userData = userData;
        this.userType = userType;
    }
}
