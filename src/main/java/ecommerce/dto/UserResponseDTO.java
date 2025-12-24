package ecommerce.dto;

import ecommerce.data.models.UserRole;
import lombok.Data;

@Data
public class UserResponseDTO {
    private String id;

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private UserRole userRole;
    private AddressDTO addressDTO;
}
