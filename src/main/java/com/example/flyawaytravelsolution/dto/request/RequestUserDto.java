package com.example.flyawaytravelsolution.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RequestUserDto {

    @NotBlank(message = "First name is required")
    @Pattern(
            regexp = ".*[A-Z].*",
            message = "First name must contain at least one uppercase letter"
    )
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Pattern(
            regexp = ".*[A-Z].*",
            message = "Last name must contain at least one uppercase letter"
    )
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must have at least 8 characters")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$",
            message = "Password must contain at least one letter and one number"
    )
    private String password;
}