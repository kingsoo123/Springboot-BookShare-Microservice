package com.book_network.auth;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class RegistrationRequest {

    @NotBlank(message = "FistName is mandatory")
    @NotEmpty(message = "FistName is mandatory")
    private String firstname;
    @NotBlank(message = "LastName is mandatory")
    @NotEmpty(message = "LastName is mandatory")
    private String Lastname;
    @Email(message = "Email is not formatted")
    @NotBlank(message = "Email is mandatory")
    @NotEmpty(message = "Email is mandatory")
    private String email;
    @NotBlank(message = "Password is mandatory")
    @NotEmpty(message = "Password is mandatory")
    @Size(min=8, message = "Password should be 8 characters minimum")
    private String password;
}
