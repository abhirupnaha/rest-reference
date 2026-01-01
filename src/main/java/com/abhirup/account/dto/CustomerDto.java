package com.abhirup.account.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
@Schema(
    name = "Account",
    description = "dto to hold account description"
)
public class CustomerDto {

    @Schema(
        description = "customer name should be between 3 to 30 characters",
        example = "abhirup"
    )
    @NotBlank(message = "name cannot be null or empty")
    @Size(min = 3, max = 30, message = "length of name should be between 3 and 30")
    private String name;

    @NotBlank(message = "email cannot be null or empty")
    @Email(message = "invalid email")
    private String email;

    @Schema(
        description = "customer mobile no should of 10 charaters",
        example = "9876543210"
    )
    @Pattern(regexp = "$|[0-9]{10}", message = "mobileNo must be 10 digits")
    private String mobileNo;
}
