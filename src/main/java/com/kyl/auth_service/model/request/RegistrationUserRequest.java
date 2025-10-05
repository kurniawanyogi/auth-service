package com.kyl.auth_service.model.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.kyl.auth_service.common.annotation.PasswordValidator;
import lombok.*;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationUserRequest {
    @Email
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @PasswordValidator
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name must be less than 100 characters")
    private String firstName;

    @Size(max = 100, message = "Last name must be less than 100 characters")
    private String lastName;

    @Size(max = 50, message = "Phone number must be less than 50 characters")
    private String phoneNumber;

    private String birthDate;

    @Size(max = 20, message = "Gender must be less than 20 characters")
    private String gender;
}
