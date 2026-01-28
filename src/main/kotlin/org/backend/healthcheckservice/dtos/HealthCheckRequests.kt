package org.backend.healthcheckservice.dtos

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import org.hibernate.validator.constraints.URL

data class HealthCheckRequests(

    @Valid
    @NotEmpty(message = "hosts list cannot be empty")
    @JsonProperty("hosts")
    val hosts: List<@URL(message = "one of the hosts format is invalid") String>

)
