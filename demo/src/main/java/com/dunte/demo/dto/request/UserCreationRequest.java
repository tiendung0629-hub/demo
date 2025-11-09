package com.dunte.demo.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    @Size(min = 3, message =  "USERNAME_INVALID")
    String username;

    @Size(min = 8, message = "PASS_INVALID")
    String password;
    String fullname;
    LocalDate dob;

}
