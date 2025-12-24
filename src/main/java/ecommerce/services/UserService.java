package ecommerce.services;

import ecommerce.data.models.User;
import ecommerce.data.models.Address;
import ecommerce.data.models.UserRole;
import ecommerce.data.repositories.UserRepository;
import ecommerce.dto.AddressDTO;
import ecommerce.dto.UserRequestDTO;
import ecommerce.dto.UserResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // LIST USERS
    public List<UserResponseDTO> users() {
        List<User> users = userRepository.findAll();
        List<UserResponseDTO> response = new ArrayList<>();

        for (User user : users) {
            response.add(mapToResponseDTO(user));
        }

        return response;
    }


    // ADD USER
    public UserResponseDTO addUser(UserRequestDTO requestDTO) {
        User user = mapToEntity(requestDTO);
        user.setUserRole(UserRole.CUSTOMER);   // set BEFORE save
        User savedUser = userRepository.save(user);
        return mapToResponseDTO(savedUser);
    }

    // FIND USER BY ID
    public UserResponseDTO findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToResponseDTO(user);
    }

    // UPDATE USER
    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setFirstName(requestDTO.getFirstName());
        existingUser.setLastName(requestDTO.getLastName());
        existingUser.setEmail(requestDTO.getEmail());
        existingUser.setPhoneNumber(requestDTO.getPhoneNumber());

        if (requestDTO.getAddressDTO() != null) {
            existingUser.getAddress().setStreet(requestDTO.getAddressDTO().getStreet());
            existingUser.getAddress().setCity(requestDTO.getAddressDTO().getCity());
            existingUser.getAddress().setCountry(requestDTO.getAddressDTO().getCountry());
            existingUser.getAddress().setZipcode(requestDTO.getAddressDTO().getZipcode());
        }

        return mapToResponseDTO(userRepository.save(existingUser));
    }

    // ---------------- MAPPERS ----------------

    private User mapToEntity(UserRequestDTO dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());

        if (dto.getAddressDTO() != null) {
            Address address = new Address();
            address.setStreet(dto.getAddressDTO().getStreet());
            address.setCity(dto.getAddressDTO().getCity());
            address.setCountry(dto.getAddressDTO().getCountry());
            address.setZipcode(dto.getAddressDTO().getZipcode());
            user.setAddress(address);
        }

        return user;
    }

    private UserResponseDTO mapToResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId().toString());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setUserRole(user.getUserRole());
        dto.setPhoneNumber(user.getPhoneNumber());


        if (user.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            dto.setAddressDTO(addressDTO);
        }

        return dto;
    }
}

