package com.kanha.coldtrack;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;

public record ReadingRequest(@NotNull Zone zone, @NotNull @DecimalMin("-40.0") @DecimalMax("40.0")Double temperatureC) {



}
