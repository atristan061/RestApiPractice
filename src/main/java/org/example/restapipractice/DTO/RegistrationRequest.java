package org.example.restapipractice.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class  RegistrationRequest {

    @NotBlank
    private String userName;

    @NotBlank
    @Email
    private String emailAddress;

    @NotBlank
    @Size(min=8, max=20)
    private String password;

    @NotBlank

    private String confirmPassword;
}

