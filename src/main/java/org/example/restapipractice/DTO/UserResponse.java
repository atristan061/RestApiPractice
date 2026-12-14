package org.example.restapipractice.DTO;

import org.example.restapipractice.Controllers.AccountType;

public record UserResponse(Long id, String userName, String emailAddress, AccountType role) {
}
