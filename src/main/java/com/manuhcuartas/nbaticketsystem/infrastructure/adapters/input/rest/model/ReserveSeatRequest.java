package com.manuhcuartas.nbaticketsystem.infrastructure.adapters.input.rest.model;

import jakarta.validation.constraints.NotNull;

public record ReserveSeatRequest(
        @NotNull(message = "User ID is required")
        Long userId
) {
}
