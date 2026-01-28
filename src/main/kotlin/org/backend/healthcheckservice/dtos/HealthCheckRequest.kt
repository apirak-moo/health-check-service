package org.backend.healthcheckservice.dtos

import com.fasterxml.jackson.annotation.JsonProperty
import org.hibernate.validator.constraints.URL

data class HealthCheckRequest(
    @URL(message = "'host' format url invalid")
    @JsonProperty("host")
    val host: String,
)
