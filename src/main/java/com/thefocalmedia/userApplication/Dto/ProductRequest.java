package com.thefocalmedia.userApplication.Dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record ProductRequest(
        // Required, 3 to 100 characters
        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 100, message = "Name must be 3 to 100 characters")
        String name,

        // Optional, but limited in length (add @NotBlank to require it)
        @Size(max = 255, message = "Description is too long")
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be above 0")
        @Digits(integer = 10, fraction = 2, message = "Price allows 2 decimals")
        BigDecimal price) {
}
